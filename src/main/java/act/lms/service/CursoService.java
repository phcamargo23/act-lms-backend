package act.lms.service;

import act.lms.domain.shared.BusinessRules;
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
	public Curso criarCurso(Curso curso) {
		// Validação de domínio: verificar se já existe curso com o mesmo nome
		if (cursoRepository.existsByNome(curso.getNome())) {
			throw new IllegalArgumentException(BusinessRules.Curso.NOME_UNICO.getDescricao());
		}

		return cursoRepository.save(curso);
	}

	/**
	 * Lista todos os cursos
	 */
	public List<Curso> listarCursos() {
		return cursoRepository.findAll();
	}

	/**
	 * Busca curso por ID
	 */
	public Optional<Curso> buscarCursoPorId(Long id) {
		return cursoRepository.findById(id);
	}

	/**
	 * Busca curso por nome
	 */
	public Optional<Curso> buscarPorNome(String nome) {
		return cursoRepository.findByNome(nome);
	}

	/**
	 * Atualiza um curso existente
	 */
	public Curso atualizarCurso(Long id, Curso cursoAtualizado) {
		Optional<Curso> cursoExistente = cursoRepository.findById(id);

		if (cursoExistente.isEmpty()) {
			throw new IllegalArgumentException(BusinessRules.Curso.CURSO_NAO_ENCONTRADO.getDescricao());
		}

		Curso curso = cursoExistente.get();
		curso.setNome(cursoAtualizado.getNome());

		return cursoRepository.save(curso);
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
}
