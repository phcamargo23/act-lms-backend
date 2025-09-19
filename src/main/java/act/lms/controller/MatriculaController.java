package act.lms.controller;

import act.lms.dto.MatriculaRequest;
import act.lms.dto.MatriculaResponse;
import act.lms.service.MatriculaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matriculas")
@CrossOrigin(origins = "*")
public class MatriculaController {

	@Autowired
	private MatriculaService matriculaService;

	@PostMapping
	public ResponseEntity<MatriculaResponse> criarMatricula(@Valid @RequestBody MatriculaRequest request) {
		MatriculaResponse response = matriculaService.criarMatricula(request);
		return ResponseEntity.ok(response);
	}

	@GetMapping("/usuario/{usuarioId}")
	public ResponseEntity<List<MatriculaResponse>> listarMatriculasPorUsuario(@PathVariable Long usuarioId) {
		List<MatriculaResponse> matriculas = matriculaService.listarMatriculasPorUsuario(usuarioId);
		return ResponseEntity.ok(matriculas);
	}

	@GetMapping("/curso/{cursoId}")
	public ResponseEntity<List<MatriculaResponse>> listarMatriculasPorCurso(@PathVariable Long cursoId) {
		List<MatriculaResponse> matriculas = matriculaService.listarMatriculasPorCurso(cursoId);
		return ResponseEntity.ok(matriculas);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> cancelarMatricula(@PathVariable Long id) {
		matriculaService.cancelarMatricula(id);
		return ResponseEntity.ok().build();
	}

	@GetMapping
	public ResponseEntity<List<MatriculaResponse>> listarTodasMatriculas() {
		List<MatriculaResponse> matriculas = matriculaService.listarTodasMatriculas();
		return ResponseEntity.ok(matriculas);
	}
}