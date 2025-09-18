package act.lms.service;

import act.lms.dto.EstudanteRequest;
import act.lms.dto.EstudanteResponse;
import act.lms.dto.LoginRequest;
import act.lms.dto.LoginResponse;
import act.lms.entity.TipoUsuario;
import act.lms.entity.Usuario;
import act.lms.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
		// Validação de domínio: verificar se email já existe
		if (usuarioRepository.findByEmail(request.getEmail()).isPresent()) {
			throw new IllegalArgumentException("Email já está em uso");
		}

		// Criar novo usuário estudante
		Usuario usuario = new Usuario();
		usuario.setPrimeiroNome(request.getPrimeiroNome());
		usuario.setUltimoNome(request.getUltimoNome());
		usuario.setDataNascimento(request.getDataNascimento());
		usuario.setEmail(request.getEmail());
		usuario.setTelefone(request.getTelefone());
		usuario.setSenha(request.getSenha());
		usuario.setTipoUsuario(TipoUsuario.ESTUDANTE);
		usuario.setNome(request.getPrimeiroNome() + " " + request.getUltimoNome());

		Usuario usuarioSalvo = usuarioRepository.save(usuario);

		// Converter para response
		return converterParaEstudanteResponse(usuarioSalvo);
	}

	/**
	 * Realiza login de usuário
	 */
	public LoginResponse login(LoginRequest request) {
		// Buscar usuário por email
		Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(request.getEmail());

		if (usuarioOpt.isEmpty()) {
			throw new IllegalArgumentException("Email ou senha inválidos");
		}

		Usuario usuario = usuarioOpt.get();

		// Validação de domínio: verificar senha
		if (!usuario.getSenha().equals(request.getSenha())) {
			throw new IllegalArgumentException("Email ou senha inválidos");
		}

		// Validação de domínio: verificar se usuário está ativo
		if (!usuario.getAtivo()) {
			throw new IllegalArgumentException("Usuário inativo");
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
