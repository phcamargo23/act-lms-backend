package act.lms.controller;

import act.lms.dto.TarefaRequest;
import act.lms.dto.TarefaResponse;
import act.lms.entity.Tarefa;
import act.lms.repository.CategoriaTarefaRepository;
import act.lms.repository.MatriculaRepository;
import act.lms.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tarefas")
@CrossOrigin(origins = "http://localhost:4200")
public class TarefaController {

	@Autowired
	private TarefaRepository tarefaRepository;

	@Autowired
	private MatriculaRepository matriculaRepository;

	@Autowired
	private CategoriaTarefaRepository categoriaTarefaRepository;

	@PostMapping
	public ResponseEntity<TarefaResponse> criarTarefa(@RequestBody TarefaRequest request) {
		Tarefa tarefa = new Tarefa();
		tarefa.setMatricula(matriculaRepository.findById(request.getMatriculaId()).orElseThrow());
		tarefa.setCategoria(categoriaTarefaRepository.findById(request.getCategoriaId()).orElseThrow());
		tarefa.setDataTarefa(request.getDataTarefa());
		tarefa.setDescricao(request.getDescricao());
		tarefa.setTempoGastoMinutos(request.getTempoGastoMinutos());

		Tarefa saved = tarefaRepository.save(tarefa);
		return ResponseEntity.ok(convertToResponse(saved));
	}

	@GetMapping("/{id}")
	public ResponseEntity<TarefaResponse> buscarTarefaPorId(@PathVariable Long id) {
		return tarefaRepository.findById(id)
				.map(this::convertToResponse)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@GetMapping
	public ResponseEntity<List<TarefaResponse>> listarTodasTarefas() {
		List<Tarefa> tarefas = tarefaRepository.findAll();
		return ResponseEntity.ok(tarefas.stream().map(this::convertToResponse).collect(Collectors.toList()));
	}

	@GetMapping("/matricula/{matriculaId}")
	public ResponseEntity<List<TarefaResponse>> listarTarefasPorMatricula(@PathVariable Long matriculaId) {
		List<Tarefa> tarefas = tarefaRepository.findByMatriculaId(matriculaId);
		return ResponseEntity.ok(tarefas.stream().map(this::convertToResponse).collect(Collectors.toList()));
	}

	@GetMapping("/categoria/{categoriaId}")
	public ResponseEntity<List<TarefaResponse>> listarTarefasPorCategoria(@PathVariable Long categoriaId) {
		List<Tarefa> tarefas = tarefaRepository.findByCategoriaId(categoriaId);
		return ResponseEntity.ok(tarefas.stream().map(this::convertToResponse).collect(Collectors.toList()));
	}

	@GetMapping("/periodo")
	public ResponseEntity<List<TarefaResponse>> listarTarefasPorPeriodo(
			@RequestParam LocalDate dataInicio,
			@RequestParam LocalDate dataFim) {
		List<Tarefa> tarefas = tarefaRepository.findByDataTarefaBetween(dataInicio, dataFim);
		return ResponseEntity.ok(tarefas.stream().map(this::convertToResponse).collect(Collectors.toList()));
	}

	@GetMapping("/matricula/{matriculaId}/periodo")
	public ResponseEntity<List<TarefaResponse>> listarTarefasPorMatriculaEPeriodo(
			@PathVariable Long matriculaId,
			@RequestParam LocalDate dataInicio,
			@RequestParam LocalDate dataFim) {
		List<Tarefa> tarefas = tarefaRepository.findByMatriculaIdAndDataTarefaBetween(matriculaId, dataInicio, dataFim);
		return ResponseEntity.ok(tarefas.stream().map(this::convertToResponse).collect(Collectors.toList()));
	}

	@GetMapping("/matricula/{matriculaId}/data/{dataTarefa}")
	public ResponseEntity<List<TarefaResponse>> listarTarefasPorMatriculaEData(
			@PathVariable Long matriculaId,
			@PathVariable LocalDate dataTarefa) {
		List<Tarefa> tarefas = tarefaRepository.findByMatriculaIdAndDataTarefa(matriculaId, dataTarefa);
		return ResponseEntity.ok(tarefas.stream().map(this::convertToResponse).collect(Collectors.toList()));
	}

	@GetMapping("/tempo-gasto/matricula/{matriculaId}")
	public ResponseEntity<Integer> calcularTempoGastoPorMatriculaEPeriodo(
			@PathVariable Long matriculaId,
			@RequestParam LocalDate dataInicio,
			@RequestParam LocalDate dataFim) {
		Integer tempoTotal = tarefaRepository.sumTempoGastoByMatriculaIdAndDataTarefaBetween(matriculaId, dataInicio, dataFim);
		return ResponseEntity.ok(tempoTotal != null ? tempoTotal : 0);
	}

	@PutMapping("/{id}")
	public ResponseEntity<TarefaResponse> atualizarTarefa(@PathVariable Long id, @RequestBody TarefaRequest request) {
		return tarefaRepository.findById(id)
				.map(tarefa -> {
					tarefa.setMatricula(matriculaRepository.findById(request.getMatriculaId()).orElseThrow());
					tarefa.setCategoria(categoriaTarefaRepository.findById(request.getCategoriaId()).orElseThrow());
					tarefa.setDataTarefa(request.getDataTarefa());
					tarefa.setDescricao(request.getDescricao());
					tarefa.setTempoGastoMinutos(request.getTempoGastoMinutos());

					Tarefa saved = tarefaRepository.save(tarefa);
					return ResponseEntity.ok(convertToResponse(saved));
				})
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletarTarefa(@PathVariable Long id) {
		return tarefaRepository.findById(id)
				.map(tarefa -> {
					tarefaRepository.delete(tarefa);
					return ResponseEntity.ok().<Void>build();
				})
				.orElse(ResponseEntity.notFound().build());
	}

	private TarefaResponse convertToResponse(Tarefa tarefa) {
		TarefaResponse response = new TarefaResponse();
		response.setId(tarefa.getId());
		response.setMatriculaId(tarefa.getMatricula().getId());
		response.setMatriculaUsuarioNome(tarefa.getMatricula().getUsuario().getNome());
		response.setCategoriaId(tarefa.getCategoria().getId());
		response.setCategoriaNome(tarefa.getCategoria().getTipo());
		response.setDataTarefa(tarefa.getDataTarefa());
		response.setDescricao(tarefa.getDescricao());
		response.setTempoGastoMinutos(tarefa.getTempoGastoMinutos());
		return response;
	}
}