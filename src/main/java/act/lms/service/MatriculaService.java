package act.lms.service;

import act.lms.domain.shared.BusinessRules;
import act.lms.dto.MatriculaRequest;
import act.lms.dto.MatriculaResponse;
import act.lms.entity.Matricula;
import act.lms.repository.CursoRepository;
import act.lms.repository.MatriculaRepository;
import act.lms.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MatriculaService {

	@Autowired
	private MatriculaRepository matriculaRepository;

	@Autowired
	private UsuarioRepository usuarioRepository;

	@Autowired
	private CursoRepository cursoRepository;

	/**
	 * Cria uma nova matrícula
	 */
	public MatriculaResponse criarMatricula(MatriculaRequest request) {
		// Validação de domínio: verificar se já existe matrícula
		if (matriculaRepository.existsByUsuarioIdAndCursoId(request.getUsuarioId(), request.getCursoId())) {
			throw new IllegalArgumentException(BusinessRules.Matricula.USUARIO_CURSO_UNICO.getDescricao());
		}

		// Validação de domínio: verificar se usuário existe
		if (!usuarioRepository.existsById(request.getUsuarioId())) {
			throw new IllegalArgumentException(BusinessRules.Matricula.USUARIO_DEVE_EXISTIR.getDescricao());
		}

		// Validação de domínio: verificar se curso existe
		if (!cursoRepository.existsById(request.getCursoId())) {
			throw new IllegalArgumentException(BusinessRules.Matricula.CURSO_DEVE_EXISTIR.getDescricao());
		}

		// Validação de domínio: verificar limite de 3 cursos por estudante
		long quantidadeMatriculas = matriculaRepository.countByUsuarioId(request.getUsuarioId());
		if (quantidadeMatriculas >= 3) {
			throw new IllegalArgumentException(BusinessRules.Matricula.LIMITE_CURSOS_ESTUDANTE.getDescricao());
		}

		Matricula matricula = new Matricula();
		matricula.setUsuario(usuarioRepository.findById(request.getUsuarioId()).orElseThrow());
		matricula.setCurso(cursoRepository.findById(request.getCursoId()).orElseThrow());

		Matricula saved = matriculaRepository.save(matricula);
		return converterParaResponse(saved);
	}

	/**
	 * Lista matrículas por usuário
	 */
	public List<MatriculaResponse> listarMatriculasPorUsuario(Long usuarioId) {
		List<Matricula> matriculas = matriculaRepository.findByUsuarioId(usuarioId);
		return matriculas.stream()
				.map(this::converterParaResponse)
				.collect(Collectors.toList());
	}

	/**
	 * Lista matrículas por curso
	 */
	public List<MatriculaResponse> listarMatriculasPorCurso(Long cursoId) {
		List<Matricula> matriculas = matriculaRepository.findByCursoId(cursoId);
		return matriculas.stream()
				.map(this::converterParaResponse)
				.collect(Collectors.toList());
	}

	/**
	 * Cancela uma matrícula
	 */
	public void cancelarMatricula(Long id) {
		Optional<Matricula> matriculaOpt = matriculaRepository.findById(id);

		if (matriculaOpt.isEmpty()) {
			throw new IllegalArgumentException(BusinessRules.Matricula.MATRICULA_NAO_ENCONTRADA.getDescricao());
		}

		matriculaRepository.delete(matriculaOpt.get());
	}

	/**
	 * Lista todas as matrículas
	 */
	public List<MatriculaResponse> listarTodasMatriculas() {
		List<Matricula> matriculas = matriculaRepository.findAll();
		return matriculas.stream()
				.map(this::converterParaResponse)
				.collect(Collectors.toList());
	}

	/**
	 * Busca matrícula por ID
	 */
	public Optional<MatriculaResponse> buscarMatriculaPorId(Long id) {
		return matriculaRepository.findById(id)
				.map(this::converterParaResponse);
	}

	/**
	 * Converte Matricula para MatriculaResponse
	 */
	private MatriculaResponse converterParaResponse(Matricula matricula) {
		MatriculaResponse response = new MatriculaResponse();
		response.setId(matricula.getId());
		response.setUsuarioId(matricula.getUsuario().getId());
		response.setUsuarioNome(matricula.getUsuario().getNome());
		response.setCursoId(matricula.getCurso().getId());
		response.setCursoNome(matricula.getCurso().getNome());
		response.setDataInscricao(matricula.getDataInscricao());
		return response;
	}
}
