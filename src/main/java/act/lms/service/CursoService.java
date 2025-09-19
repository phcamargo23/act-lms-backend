package act.lms.service;

import act.lms.domain.shared.BusinessRules;
import act.lms.dto.CursoRequest;
import act.lms.dto.CursoResponse;
import act.lms.entity.Curso;
import act.lms.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

	@Autowired
	private CursoRepository cursoRepository;

	/**
	 * Cria um novo curso
	 */
	public CursoResponse criarCurso(CursoRequest request) {
		// Validação de domínio: verificar se já existe curso com o mesmo nome
		if (cursoRepository.existsByNome(request.getNome())) {
			throw new IllegalArgumentException(BusinessRules.Curso.NOME_UNICO.getDescricao());
		}

		Curso curso = new Curso();
		curso.setNome(request.getNome());

		Curso saved = cursoRepository.save(curso);
		return converterParaResponse(saved);
	}

	/**
	 * Lista todos os cursos
	 */
	public List<CursoResponse> listarCursos() {
		List<Curso> cursos = cursoRepository.findAll();
		return cursos.stream()
				.map(this::converterParaResponse)
				.toList();
	}

	/**
	 * Busca curso por ID
	 */
	public Optional<CursoResponse> buscarCursoPorId(Long id) {
		return cursoRepository.findById(id)
				.map(this::converterParaResponse);
	}

	/**
	 * Busca curso por nome
	 */
	public Optional<CursoResponse> buscarPorNome(String nome) {
		return cursoRepository.findByNome(nome)
				.map(this::converterParaResponse);
	}

	/**
	 * Atualiza um curso existente
	 */
	public CursoResponse atualizarCurso(Long id, CursoRequest request) {
		Optional<Curso> cursoExistente = cursoRepository.findById(id);

		if (cursoExistente.isEmpty()) {
			throw new IllegalArgumentException(BusinessRules.Curso.CURSO_NAO_ENCONTRADO.getDescricao());
		}

		// Validação de domínio: verificar se já existe curso com o mesmo nome
		if (cursoRepository.existsByNome(request.getNome())) {
			throw new IllegalArgumentException(BusinessRules.Curso.NOME_UNICO.getDescricao());
		}

		Curso curso = cursoExistente.get();
		curso.setNome(request.getNome());

		Curso saved = cursoRepository.save(curso);
		return converterParaResponse(saved);
	}

	/**
	 * Deleta um curso
	 */
	public void deletarCurso(Long id) {
		if (!cursoRepository.existsById(id)) {
			throw new IllegalArgumentException(BusinessRules.Curso.CURSO_NAO_ENCONTRADO.getDescricao());
		}

		cursoRepository.deleteById(id);
	}

	/**
	 * Verifica se um curso existe pelo ID
	 */
	public boolean existeCurso(Long id) {
		return cursoRepository.existsById(id);
	}

	/**
	 * Converte Curso para CursoResponse
	 */
	private CursoResponse converterParaResponse(Curso curso) {
		CursoResponse response = new CursoResponse();
		response.setId(curso.getId());
		response.setNome(curso.getNome());
		return response;
	}
}
