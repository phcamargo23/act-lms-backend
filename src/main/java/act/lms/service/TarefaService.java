package act.lms.service;

import act.lms.domain.shared.BusinessRules;
import act.lms.dto.TarefaRequest;
import act.lms.dto.TarefaResponse;
import act.lms.entity.Tarefa;
import act.lms.repository.CategoriaTarefaRepository;
import act.lms.repository.MatriculaRepository;
import act.lms.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TarefaService {

	@Autowired
	private TarefaRepository tarefaRepository;

	@Autowired
	private MatriculaRepository matriculaRepository;

	@Autowired
	private CategoriaTarefaRepository categoriaTarefaRepository;

	/**
	 * Cria uma nova tarefa
	 */
	public TarefaResponse criarTarefa(TarefaRequest request) {
		// Validação de domínio: verificar se matrícula existe
		if (!matriculaRepository.existsById(request.getMatriculaId())) {
			throw new IllegalArgumentException(BusinessRules.Tarefa.MATRICULA_DEVE_EXISTIR.getDescricao());
		}

		// Validação de domínio: verificar se categoria existe
		if (!categoriaTarefaRepository.existsById(request.getCategoriaId())) {
			throw new IllegalArgumentException(BusinessRules.Tarefa.CATEGORIA_DEVE_EXISTIR.getDescricao());
		}

		Tarefa tarefa = new Tarefa();
		tarefa.setMatricula(matriculaRepository.findById(request.getMatriculaId()).orElseThrow());
		tarefa.setCategoria(categoriaTarefaRepository.findById(request.getCategoriaId()).orElseThrow());
		tarefa.setDataTarefa(request.getDataTarefa());
		tarefa.setDescricao(request.getDescricao());
		tarefa.setTempoGastoMinutos(request.getTempoGastoMinutos());

		Tarefa saved = tarefaRepository.save(tarefa);
		return converterParaResponse(saved);
	}

	/**
	 * Busca tarefa por ID
	 */
	public Optional<TarefaResponse> buscarTarefaPorId(Long id) {
		return tarefaRepository.findById(id)
				.map(this::converterParaResponse);
	}

	/**
	 * Lista todas as tarefas
	 */
	public List<TarefaResponse> listarTodasTarefas() {
		List<Tarefa> tarefas = tarefaRepository.findAll();
		return tarefas.stream()
				.map(this::converterParaResponse)
				.collect(Collectors.toList());
	}

	/**
	 * Lista tarefas por matrícula
	 */
	public List<TarefaResponse> listarTarefasPorMatricula(Long matriculaId) {
		List<Tarefa> tarefas = tarefaRepository.findByMatriculaId(matriculaId);
		return tarefas.stream()
				.map(this::converterParaResponse)
				.collect(Collectors.toList());
	}

	/**
	 * Lista tarefas por categoria
	 */
	public List<TarefaResponse> listarTarefasPorCategoria(Long categoriaId) {
		List<Tarefa> tarefas = tarefaRepository.findByCategoriaId(categoriaId);
		return tarefas.stream()
				.map(this::converterParaResponse)
				.collect(Collectors.toList());
	}

	/**
	 * Lista tarefas por período
	 */
	public List<TarefaResponse> listarTarefasPorPeriodo(LocalDate dataInicio, LocalDate dataFim) {
		List<Tarefa> tarefas = tarefaRepository.findByDataTarefaBetween(dataInicio, dataFim);
		return tarefas.stream()
				.map(this::converterParaResponse)
				.collect(Collectors.toList());
	}

	/**
	 * Lista tarefas por matrícula e período
	 */
	public List<TarefaResponse> listarTarefasPorMatriculaEPeriodo(Long matriculaId, LocalDate dataInicio, LocalDate dataFim) {
		List<Tarefa> tarefas = tarefaRepository.findByMatriculaIdAndDataTarefaBetween(matriculaId, dataInicio, dataFim);
		return tarefas.stream()
				.map(this::converterParaResponse)
				.collect(Collectors.toList());
	}

	/**
	 * Lista tarefas por matrícula e data específica
	 */
	public List<TarefaResponse> listarTarefasPorMatriculaEData(Long matriculaId, LocalDate dataTarefa) {
		List<Tarefa> tarefas = tarefaRepository.findByMatriculaIdAndDataTarefa(matriculaId, dataTarefa);
		return tarefas.stream()
				.map(this::converterParaResponse)
				.collect(Collectors.toList());
	}

	/**
	 * Calcula tempo gasto por matrícula e período
	 */
	public Integer calcularTempoGastoPorMatriculaEPeriodo(Long matriculaId, LocalDate dataInicio, LocalDate dataFim) {
		Integer tempoTotal = tarefaRepository.sumTempoGastoByMatriculaIdAndDataTarefaBetween(matriculaId, dataInicio, dataFim);
		return tempoTotal != null ? tempoTotal : 0;
	}

	/**
	 * Atualiza uma tarefa existente
	 */
	public TarefaResponse atualizarTarefa(Long id, TarefaRequest request) {
		Optional<Tarefa> tarefaOpt = tarefaRepository.findById(id);

		if (tarefaOpt.isEmpty()) {
			throw new IllegalArgumentException(BusinessRules.Tarefa.TAREFA_NAO_ENCONTRADA.getDescricao());
		}

		// Validação de domínio: verificar se matrícula existe
		if (!matriculaRepository.existsById(request.getMatriculaId())) {
			throw new IllegalArgumentException(BusinessRules.Tarefa.MATRICULA_DEVE_EXISTIR.getDescricao());
		}

		// Validação de domínio: verificar se categoria existe
		if (!categoriaTarefaRepository.existsById(request.getCategoriaId())) {
			throw new IllegalArgumentException(BusinessRules.Tarefa.CATEGORIA_DEVE_EXISTIR.getDescricao());
		}

		Tarefa tarefa = tarefaOpt.get();
		tarefa.setMatricula(matriculaRepository.findById(request.getMatriculaId()).orElseThrow());
		tarefa.setCategoria(categoriaTarefaRepository.findById(request.getCategoriaId()).orElseThrow());
		tarefa.setDataTarefa(request.getDataTarefa());
		tarefa.setDescricao(request.getDescricao());
		tarefa.setTempoGastoMinutos(request.getTempoGastoMinutos());

		Tarefa saved = tarefaRepository.save(tarefa);
		return converterParaResponse(saved);
	}

	/**
	 * Deleta uma tarefa
	 */
	public void deletarTarefa(Long id) {
		Optional<Tarefa> tarefaOpt = tarefaRepository.findById(id);

		if (tarefaOpt.isEmpty()) {
			throw new IllegalArgumentException(BusinessRules.Tarefa.TAREFA_NAO_ENCONTRADA.getDescricao());
		}

		tarefaRepository.delete(tarefaOpt.get());
	}

	/**
	 * Converte Tarefa para TarefaResponse
	 */
	private TarefaResponse converterParaResponse(Tarefa tarefa) {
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
