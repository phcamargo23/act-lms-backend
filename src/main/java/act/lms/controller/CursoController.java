package act.lms.controller;

import act.lms.dto.CursoRequest;
import act.lms.dto.CursoResponse;
import act.lms.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cursos")
@CrossOrigin(origins = "*")
public class CursoController {

	@Autowired
	private CursoService cursoService;

	// Criar novo curso
	@PostMapping
	public ResponseEntity<CursoResponse> criarCurso(@Valid @RequestBody CursoRequest request) {
		CursoResponse response = cursoService.criarCurso(request);
		return ResponseEntity.ok(response);
	}

	// Listar todos os cursos
	@GetMapping
	public ResponseEntity<List<CursoResponse>> listarCursos() {
		List<CursoResponse> cursos = cursoService.listarCursos();
		return ResponseEntity.ok(cursos);
	}


	// Buscar curso por ID
	@GetMapping("/{id}")
	public ResponseEntity<CursoResponse> buscarCurso(@PathVariable Long id) {
		// Validação de entrada
		if (id == null || id <= 0) {
			return ResponseEntity.badRequest().build();
		}

		Optional<CursoResponse> curso = cursoService.buscarCursoPorId(id);
		return curso.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	// Buscar curso por nome
	@GetMapping("/nome/{nome}")
	public ResponseEntity<CursoResponse> buscarPorNome(@PathVariable String nome) {
		// Validação de entrada
		if (nome == null || nome.trim().isEmpty()) {
			return ResponseEntity.badRequest().build();
		}

		Optional<CursoResponse> curso = cursoService.buscarPorNome(nome);
		return curso.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	// Atualizar curso
	@PutMapping("/{id}")
	public ResponseEntity<CursoResponse> atualizarCurso(@PathVariable Long id, @Valid @RequestBody CursoRequest request) {
		CursoResponse response = cursoService.atualizarCurso(id, request);
		return ResponseEntity.ok(response);
	}

	// Deletar curso
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletarCurso(@PathVariable Long id) {
		// Validação de entrada
		if (id == null || id <= 0) {
			return ResponseEntity.badRequest().build();
		}

		try {
			cursoService.deletarCurso(id);
			return ResponseEntity.ok().build();
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		} catch (Exception e) {
			return ResponseEntity.status(500).build();
		}
	}
}



