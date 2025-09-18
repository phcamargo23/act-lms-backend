package act.lms.controller;

import act.lms.dto.TarefaRequest;
import act.lms.dto.TarefaResponse;
import act.lms.service.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/tarefas")
@CrossOrigin(origins = "http://localhost:4200")
public class TarefaController {

	@Autowired
	private TarefaService tarefaService;

	@PostMapping
	public ResponseEntity<TarefaResponse> criarTarefa(@RequestBody TarefaRequest request) {
		// Validação de entrada
		if (request == null || request.getMatriculaId() == null || request.getCategoriaId() == null ||
				request.getDataTarefa() == null || request.getDescricao() == null || request.getTempoGastoMinutos() == null) {
			return ResponseEntity.badRequest().build();
		}

		try {
			TarefaResponse response = tarefaService.criarTarefa(request);
			return ResponseEntity.ok(response);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().build();
		} catch (Exception e) {
			return ResponseEntity.status(500).build();
		}
	}

	@GetMapping("/{id}")
	public ResponseEntity<TarefaResponse> buscarTarefaPorId(@PathVariable Long id) {
		// Validação de entrada
		if (id == null || id <= 0) {
			return ResponseEntity.badRequest().build();
		}

		return tarefaService.buscarTarefaPorId(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@GetMapping
	public ResponseEntity<List<TarefaResponse>> listarTodasTarefas() {
		List<TarefaResponse> tarefas = tarefaService.listarTodasTarefas();
		return ResponseEntity.ok(tarefas);
	}

	@GetMapping("/matricula/{matriculaId}")
	public ResponseEntity<List<TarefaResponse>> listarTarefasPorMatricula(@PathVariable Long matriculaId) {
		// Validação de entrada
		if (matriculaId == null || matriculaId <= 0) {
			return ResponseEntity.badRequest().build();
		}

		List<TarefaResponse> tarefas = tarefaService.listarTarefasPorMatricula(matriculaId);
		return ResponseEntity.ok(tarefas);
	}

	@GetMapping("/categoria/{categoriaId}")
	public ResponseEntity<List<TarefaResponse>> listarTarefasPorCategoria(@PathVariable Long categoriaId) {
		// Validação de entrada
		if (categoriaId == null || categoriaId <= 0) {
			return ResponseEntity.badRequest().build();
		}

		List<TarefaResponse> tarefas = tarefaService.listarTarefasPorCategoria(categoriaId);
		return ResponseEntity.ok(tarefas);
	}

	@GetMapping("/periodo")
	public ResponseEntity<List<TarefaResponse>> listarTarefasPorPeriodo(
			@RequestParam LocalDate dataInicio,
			@RequestParam LocalDate dataFim) {
		// Validação de entrada
		if (dataInicio == null || dataFim == null || dataInicio.isAfter(dataFim)) {
			return ResponseEntity.badRequest().build();
		}

		List<TarefaResponse> tarefas = tarefaService.listarTarefasPorPeriodo(dataInicio, dataFim);
		return ResponseEntity.ok(tarefas);
	}

	@GetMapping("/matricula/{matriculaId}/periodo")
	public ResponseEntity<List<TarefaResponse>> listarTarefasPorMatriculaEPeriodo(
			@PathVariable Long matriculaId,
			@RequestParam LocalDate dataInicio,
			@RequestParam LocalDate dataFim) {
		// Validação de entrada
		if (matriculaId == null || matriculaId <= 0 || dataInicio == null || dataFim == null || dataInicio.isAfter(dataFim)) {
			return ResponseEntity.badRequest().build();
		}

		List<TarefaResponse> tarefas = tarefaService.listarTarefasPorMatriculaEPeriodo(matriculaId, dataInicio, dataFim);
		return ResponseEntity.ok(tarefas);
	}

	@GetMapping("/matricula/{matriculaId}/data/{dataTarefa}")
	public ResponseEntity<List<TarefaResponse>> listarTarefasPorMatriculaEData(
			@PathVariable Long matriculaId,
			@PathVariable LocalDate dataTarefa) {
		// Validação de entrada
		if (matriculaId == null || matriculaId <= 0 || dataTarefa == null) {
			return ResponseEntity.badRequest().build();
		}

		List<TarefaResponse> tarefas = tarefaService.listarTarefasPorMatriculaEData(matriculaId, dataTarefa);
		return ResponseEntity.ok(tarefas);
	}

	@GetMapping("/tempo-gasto/matricula/{matriculaId}")
	public ResponseEntity<Integer> calcularTempoGastoPorMatriculaEPeriodo(
			@PathVariable Long matriculaId,
			@RequestParam LocalDate dataInicio,
			@RequestParam LocalDate dataFim) {
		// Validação de entrada
		if (matriculaId == null || matriculaId <= 0 || dataInicio == null || dataFim == null || dataInicio.isAfter(dataFim)) {
			return ResponseEntity.badRequest().build();
		}

		Integer tempoTotal = tarefaService.calcularTempoGastoPorMatriculaEPeriodo(matriculaId, dataInicio, dataFim);
		return ResponseEntity.ok(tempoTotal);
	}

	@PutMapping("/{id}")
	public ResponseEntity<TarefaResponse> atualizarTarefa(@PathVariable Long id, @RequestBody TarefaRequest request) {
		// Validação de entrada
		if (id == null || id <= 0 || request == null || request.getMatriculaId() == null || request.getCategoriaId() == null ||
				request.getDataTarefa() == null || request.getDescricao() == null || request.getTempoGastoMinutos() == null) {
			return ResponseEntity.badRequest().build();
		}

		try {
			TarefaResponse response = tarefaService.atualizarTarefa(id, request);
			return ResponseEntity.ok(response);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		} catch (Exception e) {
			return ResponseEntity.status(500).build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletarTarefa(@PathVariable Long id) {
		// Validação de entrada
		if (id == null || id <= 0) {
			return ResponseEntity.badRequest().build();
		}

		try {
			tarefaService.deletarTarefa(id);
			return ResponseEntity.ok().build();
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		} catch (Exception e) {
			return ResponseEntity.status(500).build();
		}
	}

}
