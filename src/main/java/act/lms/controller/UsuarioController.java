package act.lms.controller;

import act.lms.dto.EstudanteRequest;
import act.lms.dto.EstudanteResponse;
import act.lms.dto.LoginRequest;
import act.lms.dto.LoginResponse;
import act.lms.entity.Usuario;
import act.lms.service.UsuarioService;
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
	private UsuarioService usuarioService;

	// Criar novo usuário
	@PostMapping
	public ResponseEntity<Usuario> criarUsuario(@RequestBody Usuario usuario) {
		// Validação de entrada
		if (usuario == null || usuario.getNome() == null || usuario.getEmail() == null) {
			return ResponseEntity.badRequest().build();
		}

		try {
			Usuario usuarioSalvo = usuarioService.criarUsuario(usuario);
			return ResponseEntity.ok(usuarioSalvo);
		} catch (Exception e) {
			return ResponseEntity.badRequest().build();
		}
	}

	// Listar todos os usuários
	@GetMapping
	public ResponseEntity<List<Usuario>> listarUsuarios() {
		List<Usuario> usuarios = usuarioService.listarUsuarios();
		return ResponseEntity.ok(usuarios);
	}

	// Buscar usuário por ID
	@GetMapping("/{id}")
	public ResponseEntity<Usuario> buscarUsuario(@PathVariable Long id) {
		// Validação de entrada
		if (id == null || id <= 0) {
			return ResponseEntity.badRequest().build();
		}

		Optional<Usuario> usuario = usuarioService.buscarUsuarioPorId(id);
		return usuario.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	// Listar apenas os nomes dos usuários ativos
	@GetMapping("/nomes-ativos")
	public ResponseEntity<List<String>> listarNomesAtivos() {
		List<String> nomes = usuarioService.listarNomesAtivos();
		return ResponseEntity.ok(nomes);
	}

	// Teste de conexão com o banco
	@GetMapping("/teste-conexao")
	public ResponseEntity<String> testarConexao() {
		try {
			String resultado = usuarioService.testarConexao();
			return ResponseEntity.ok(resultado);
		} catch (Exception e) {
			return ResponseEntity.status(500)
					.body("Erro na conexão: " + e.getMessage());
		}
	}

	// Buscar usuário por email
	@GetMapping("/email/{email}")
	public ResponseEntity<Usuario> buscarPorEmail(@PathVariable String email) {
		// Validação de entrada
		if (email == null || email.trim().isEmpty()) {
			return ResponseEntity.badRequest().build();
		}

		Optional<Usuario> usuario = usuarioService.buscarPorEmail(email);
		return usuario.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	// Registrar novo estudante
	@PostMapping("/registro-estudante")
	public ResponseEntity<EstudanteResponse> registrarEstudante(@RequestBody EstudanteRequest request) {
		// Validação de entrada
		if (request == null || request.getEmail() == null || request.getPrimeiroNome() == null ||
				request.getUltimoNome() == null || request.getSenha() == null) {
			return ResponseEntity.badRequest().build();
		}

		try {
			EstudanteResponse response = usuarioService.registrarEstudante(request);
			return ResponseEntity.ok(response);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().build();
		} catch (Exception e) {
			return ResponseEntity.status(500).build();
		}
	}

	// Login de usuário
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
		// Validação de entrada
		if (request == null || request.getEmail() == null || request.getSenha() == null) {
			return ResponseEntity.badRequest().build();
		}

		try {
			LoginResponse response = usuarioService.login(request);
			return ResponseEntity.ok(response);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().build();
		} catch (Exception e) {
			return ResponseEntity.status(500).build();
		}
	}
}
