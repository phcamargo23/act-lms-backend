package act.lms.controller;

import act.lms.dto.EstudanteRequest;
import act.lms.dto.EstudanteResponse;
import act.lms.dto.LoginRequest;
import act.lms.dto.LoginResponse;
import act.lms.entity.TipoUsuario;
import act.lms.entity.Usuario;
import act.lms.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

	@Autowired
	private UsuarioRepository usuarioRepository;

	// Criar novo usuário
	@PostMapping
	public ResponseEntity<Usuario> criarUsuario(@RequestBody Usuario usuario) {
		Usuario usuarioSalvo = usuarioRepository.save(usuario);
		return ResponseEntity.ok(usuarioSalvo);
	}

	// Listar todos os usuários
	@GetMapping
	public ResponseEntity<List<Usuario>> listarUsuarios() {
		List<Usuario> usuarios = usuarioRepository.findAll();
		return ResponseEntity.ok(usuarios);
	}

	// Buscar usuário por ID
	@GetMapping("/{id}")
	public ResponseEntity<Usuario> buscarUsuario(@PathVariable Long id) {
		Optional<Usuario> usuario = usuarioRepository.findById(id);
		return usuario.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	// Listar apenas os nomes dos usuários ativos
	@GetMapping("/nomes-ativos")
	public ResponseEntity<List<String>> listarNomesAtivos() {
		List<String> nomes = usuarioRepository.findAllNomesAtivos();
		return ResponseEntity.ok(nomes);
	}

	// Teste de conexão com o banco
	@GetMapping("/teste-conexao")
	public ResponseEntity<String> testarConexao() {
		try {
			Long totalUsuarios = usuarioRepository.count();
			return ResponseEntity.ok("Conexão com MariaDB funcionando! Total de usuários: " + totalUsuarios);
		} catch (Exception e) {
			return ResponseEntity.status(500)
					.body("Erro na conexão: " + e.getMessage());
		}
	}

	// Buscar usuário por email
	@GetMapping("/email/{email}")
	public ResponseEntity<Usuario> buscarPorEmail(@PathVariable String email) {
		Optional<Usuario> usuario = usuarioRepository.findByEmail(email);
		return usuario.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	// Registrar novo estudante
	@PostMapping("/registro-estudante")
	public ResponseEntity<EstudanteResponse> registrarEstudante(@RequestBody EstudanteRequest request) {
		// Verificar se email já existe
		if (usuarioRepository.findByEmail(request.getEmail()).isPresent()) {
			return ResponseEntity.badRequest().build();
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
		EstudanteResponse response = new EstudanteResponse();
		response.setId(usuarioSalvo.getId());
		response.setPrimeiroNome(usuarioSalvo.getPrimeiroNome());
		response.setUltimoNome(usuarioSalvo.getUltimoNome());
		response.setDataNascimento(usuarioSalvo.getDataNascimento());
		response.setEmail(usuarioSalvo.getEmail());
		response.setTelefone(usuarioSalvo.getTelefone());
		response.setDataCriacao(usuarioSalvo.getDataCriacao());

		return ResponseEntity.ok(response);
	}

	// Login de usuário
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
		// Buscar usuário por email
		Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(request.getEmail());

		if (usuarioOpt.isEmpty()) {
			return ResponseEntity.badRequest().build();
		}

		Usuario usuario = usuarioOpt.get();

		// Verificar senha (comparação simples)
		if (!usuario.getSenha().equals(request.getSenha())) {
			return ResponseEntity.badRequest().build();
		}

		// Verificar se usuário está ativo
		if (!usuario.getAtivo()) {
			return ResponseEntity.badRequest().build();
		}

		// Converter para response
		LoginResponse response = new LoginResponse();
		response.setId(usuario.getId());
		response.setPrimeiroNome(usuario.getPrimeiroNome());
		response.setUltimoNome(usuario.getUltimoNome());
		response.setDataNascimento(usuario.getDataNascimento());
		response.setEmail(usuario.getEmail());
		response.setTelefone(usuario.getTelefone());
		response.setTipoUsuario(usuario.getTipoUsuario().toString());
		response.setDataCriacao(usuario.getDataCriacao());

		return ResponseEntity.ok(response);
	}
}
