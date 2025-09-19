package act.lms.service;

import act.lms.domain.shared.BusinessRules;
import act.lms.dto.EstudanteRequest;
import act.lms.dto.EstudanteResponse;
import act.lms.dto.LoginRequest;
import act.lms.dto.LoginResponse;
import act.lms.entity.TipoUsuario;
import act.lms.entity.Usuario;
import act.lms.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

	@Autowired
	private UsuarioRepository usuarioRepository;

	/**
	 * Cria um novo usuário
	 */
	public Usuario criarUsuario(Usuario usuario) {
		return usuarioRepository.save(usuario);
	}

	/**
	 * Lista todos os usuários
	 */
	public List<Usuario> listarUsuarios() {
		return usuarioRepository.findAll();
	}

	/**
	 * Busca usuário por ID
	 */
	public Optional<Usuario> buscarUsuarioPorId(Long id) {
		return usuarioRepository.findById(id);
	}

	/**
	 * Lista apenas os nomes dos usuários ativos
	 */
	public List<String> listarNomesAtivos() {
		return usuarioRepository.findAllNomesAtivos();
	}

	/**
	 * Testa conexão com o banco
	 */
	public String testarConexao() {
		try {
			Long totalUsuarios = usuarioRepository.count();
			return "Conexão com MariaDB funcionando! Total de usuários: " + totalUsuarios;
		} catch (Exception e) {
			throw new RuntimeException("Erro na conexão: " + e.getMessage());
		}
	}

	/**
	 * Busca usuário por email
	 */
	public Optional<Usuario> buscarPorEmail(String email) {
		return usuarioRepository.findByEmail(email);
	}

	/**
	 * Registra um novo estudante
	 */
	public EstudanteResponse registrarEstudante(EstudanteRequest request) {
		// Validações de domínio
		validarEmailUnico(request.getEmail());
		validarIdadeMinima(request.getDataNascimento());
		sanitizarDadosEstudante(request);

		// Criar novo usuário estudante
		Usuario usuario = criarUsuarioEstudante(request);
		Usuario usuarioSalvo = usuarioRepository.save(usuario);

		// Converter para response
		return converterParaEstudanteResponse(usuarioSalvo);
	}

	/**
	 * Valida se o email é único
	 */
	private void validarEmailUnico(String email) {
		if (usuarioRepository.findByEmail(email).isPresent()) {
			throw new IllegalArgumentException(BusinessRules.Usuario.EMAIL_UNICO.getDescricao());
		}
	}

	/**
	 * Valida idade mínima (16 anos)
	 */
	private void validarIdadeMinima(LocalDate dataNascimento) {
		LocalDate hoje = LocalDate.now();
		int idade = hoje.getYear() - dataNascimento.getYear();
		
		// Ajustar se ainda não fez aniversário este ano
		if (hoje.getDayOfYear() < dataNascimento.getDayOfYear()) {
			idade--;
		}
		
		if (idade < 16) {
			throw new IllegalArgumentException(BusinessRules.Usuario.IDADE_MINIMA_ESTUDANTE.getDescricao());
		}
	}

	/**
	 * Sanitiza os dados do estudante
	 */
	private void sanitizarDadosEstudante(EstudanteRequest request) {
		// Trim e capitalize nomes
		request.setPrimeiroNome(capitalizeNome(request.getPrimeiroNome().trim()));
		request.setUltimoNome(capitalizeNome(request.getUltimoNome().trim()));

		// Trim email e telefone
		request.setEmail(request.getEmail().trim().toLowerCase());
		request.setTelefone(request.getTelefone().trim());
	}

	/**
	 * Capitaliza o primeiro caractere de cada palavra do nome
	 */
	private String capitalizeNome(String nome) {
		if (nome == null || nome.isEmpty()) {
			return nome;
		}

		String[] palavras = nome.split("\\s+");
		StringBuilder resultado = new StringBuilder();

		for (int i = 0; i < palavras.length; i++) {
			if (i > 0) resultado.append(" ");
			if (!palavras[i].isEmpty()) {
				resultado.append(palavras[i].substring(0, 1).toUpperCase())
						.append(palavras[i].substring(1).toLowerCase());
			}
		}

		return resultado.toString();
	}

	/**
	 * Cria um novo usuário estudante
	 */
	private Usuario criarUsuarioEstudante(EstudanteRequest request) {
		Usuario usuario = new Usuario();
		usuario.setPrimeiroNome(request.getPrimeiroNome());
		usuario.setUltimoNome(request.getUltimoNome());
		usuario.setDataNascimento(request.getDataNascimento());
		usuario.setEmail(request.getEmail());
		usuario.setTelefone(request.getTelefone());
		usuario.setSenha(request.getSenha());
		usuario.setTipoUsuario(TipoUsuario.ESTUDANTE);
		usuario.setNome(request.getPrimeiroNome() + " " + request.getUltimoNome());
		return usuario;
	}

	/**
	 * Realiza login de usuário
	 */
	public LoginResponse login(LoginRequest request) {
		// Buscar usuário por email
		Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(request.getEmail());

		if (usuarioOpt.isEmpty()) {
			throw new IllegalArgumentException(BusinessRules.Usuario.CREDENCIAIS_INVALIDAS.getDescricao());
		}

		Usuario usuario = usuarioOpt.get();

		// Validação de domínio: verificar senha
		if (!usuario.getSenha().equals(request.getSenha())) {
			throw new IllegalArgumentException(BusinessRules.Usuario.CREDENCIAIS_INVALIDAS.getDescricao());
		}

		// Validação de domínio: verificar se usuário está ativo
		if (!usuario.getAtivo()) {
			throw new IllegalArgumentException(BusinessRules.Usuario.USUARIO_ATIVO_PARA_LOGIN.getDescricao());
		}

		// Converter para response
		return converterParaLoginResponse(usuario);
	}

	/**
	 * Converte Usuario para EstudanteResponse
	 */
	private EstudanteResponse converterParaEstudanteResponse(Usuario usuario) {
		EstudanteResponse response = new EstudanteResponse();
		response.setId(usuario.getId());
		response.setPrimeiroNome(usuario.getPrimeiroNome());
		response.setUltimoNome(usuario.getUltimoNome());
		response.setDataNascimento(usuario.getDataNascimento());
		response.setEmail(usuario.getEmail());
		response.setTelefone(usuario.getTelefone());
		response.setDataCriacao(usuario.getDataCriacao());
		return response;
	}

	/**
	 * Converte Usuario para LoginResponse
	 */
	private LoginResponse converterParaLoginResponse(Usuario usuario) {
		LoginResponse response = new LoginResponse();
		response.setId(usuario.getId());
		response.setPrimeiroNome(usuario.getPrimeiroNome());
		response.setUltimoNome(usuario.getUltimoNome());
		response.setDataNascimento(usuario.getDataNascimento());
		response.setEmail(usuario.getEmail());
		response.setTelefone(usuario.getTelefone());
		response.setTipoUsuario(usuario.getTipoUsuario().toString());
		response.setDataCriacao(usuario.getDataCriacao());
		return response;
	}
}
