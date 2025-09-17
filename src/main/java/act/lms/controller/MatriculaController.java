package act.lms.controller;

import act.lms.dto.MatriculaRequest;
import act.lms.dto.MatriculaResponse;
import act.lms.entity.Matricula;
import act.lms.repository.CursoRepository;
import act.lms.repository.MatriculaRepository;
import act.lms.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/matriculas")
@CrossOrigin(origins = "http://localhost:4200")
public class MatriculaController {

	@Autowired
	private MatriculaRepository matriculaRepository;

	@Autowired
	private UsuarioRepository usuarioRepository;

	@Autowired
	private CursoRepository cursoRepository;

	@PostMapping
	public ResponseEntity<MatriculaResponse> criarMatricula(@RequestBody MatriculaRequest request) {
		// Verificar se já existe matrícula ativa
		if (matriculaRepository.existsByUsuarioIdAndCursoIdAndAtivaTrue(request.getUsuarioId(), request.getCursoId())) {
			return ResponseEntity.badRequest().build();
		}

		Matricula matricula = new Matricula();
		matricula.setUsuario(usuarioRepository.findById(request.getUsuarioId()).orElseThrow());
		matricula.setCurso(cursoRepository.findById(request.getCursoId()).orElseThrow());

		Matricula saved = matriculaRepository.save(matricula);
		return ResponseEntity.ok(convertToResponse(saved));
	}

	@GetMapping("/usuario/{usuarioId}")
	public ResponseEntity<List<MatriculaResponse>> listarMatriculasPorUsuario(@PathVariable Long usuarioId) {
		List<Matricula> matriculas = matriculaRepository.findByUsuarioIdAndAtivaTrue(usuarioId);
		return ResponseEntity.ok(matriculas.stream().map(this::convertToResponse).collect(Collectors.toList()));
	}

	@GetMapping("/curso/{cursoId}")
	public ResponseEntity<List<MatriculaResponse>> listarMatriculasPorCurso(@PathVariable Long cursoId) {
		List<Matricula> matriculas = matriculaRepository.findByCursoIdAndAtivaTrue(cursoId);
		return ResponseEntity.ok(matriculas.stream().map(this::convertToResponse).collect(Collectors.toList()));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> cancelarMatricula(@PathVariable Long id) {
		return matriculaRepository.findById(id)
				.map(matricula -> {
					matricula.setAtiva(false);
					matriculaRepository.save(matricula);
					return ResponseEntity.ok().<Void>build();
				})
				.orElse(ResponseEntity.notFound().build());
	}

	@GetMapping
	public ResponseEntity<List<MatriculaResponse>> listarTodasMatriculas() {
		List<Matricula> matriculas = matriculaRepository.findAll();
		return ResponseEntity.ok(matriculas.stream().map(this::convertToResponse).collect(Collectors.toList()));
	}

	private MatriculaResponse convertToResponse(Matricula matricula) {
		MatriculaResponse response = new MatriculaResponse();
		response.setId(matricula.getId());
		response.setUsuarioId(matricula.getUsuario().getId());
		response.setUsuarioNome(matricula.getUsuario().getNome());
		response.setCursoId(matricula.getCurso().getId());
		response.setCursoNome(matricula.getCurso().getNome());
		response.setDataInscricao(matricula.getDataInscricao());
		response.setAtiva(matricula.getAtiva());
		response.setDataCriacao(matricula.getDataCriacao());
		response.setDataAtualizacao(matricula.getDataAtualizacao());
		return response;
	}
}

