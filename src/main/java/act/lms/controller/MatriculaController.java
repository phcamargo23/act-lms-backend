package act.lms.controller;

import act.lms.dto.MatriculaRequest;
import act.lms.dto.MatriculaResponse;
import act.lms.service.MatriculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matriculas")
@CrossOrigin(origins = "http://localhost:4200")
public class MatriculaController {

	@Autowired
	private MatriculaService matriculaService;

	@PostMapping
	public ResponseEntity<MatriculaResponse> criarMatricula(@RequestBody MatriculaRequest request) {
		// Validação de entrada
		if (request == null || request.getUsuarioId() == null || request.getCursoId() == null) {
			return ResponseEntity.badRequest().build();
		}

		try {
			MatriculaResponse response = matriculaService.criarMatricula(request);
			return ResponseEntity.ok(response);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().build();
		} catch (Exception e) {
			return ResponseEntity.status(500).build();
		}
	}

	@GetMapping("/usuario/{usuarioId}")
	public ResponseEntity<List<MatriculaResponse>> listarMatriculasPorUsuario(@PathVariable Long usuarioId) {
		// Validação de entrada
		if (usuarioId == null || usuarioId <= 0) {
			return ResponseEntity.badRequest().build();
		}

		List<MatriculaResponse> matriculas = matriculaService.listarMatriculasPorUsuario(usuarioId);
		return ResponseEntity.ok(matriculas);
	}

	@GetMapping("/curso/{cursoId}")
	public ResponseEntity<List<MatriculaResponse>> listarMatriculasPorCurso(@PathVariable Long cursoId) {
		// Validação de entrada
		if (cursoId == null || cursoId <= 0) {
			return ResponseEntity.badRequest().build();
		}

		List<MatriculaResponse> matriculas = matriculaService.listarMatriculasPorCurso(cursoId);
		return ResponseEntity.ok(matriculas);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> cancelarMatricula(@PathVariable Long id) {
		// Validação de entrada
		if (id == null || id <= 0) {
			return ResponseEntity.badRequest().build();
		}

		try {
			matriculaService.cancelarMatricula(id);
			return ResponseEntity.ok().build();
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		} catch (Exception e) {
			return ResponseEntity.status(500).build();
		}
	}

	@GetMapping
	public ResponseEntity<List<MatriculaResponse>> listarTodasMatriculas() {
		List<MatriculaResponse> matriculas = matriculaService.listarTodasMatriculas();
		return ResponseEntity.ok(matriculas);
	}
}