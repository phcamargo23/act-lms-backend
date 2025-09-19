package act.lms.service;

import act.lms.domain.shared.BusinessRules;
import act.lms.entity.CategoriaTarefa;
import act.lms.repository.CategoriaTarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaTarefaService {

	@Autowired
	private CategoriaTarefaRepository categoriaTarefaRepository;

	/**
	 * Cria uma nova categoria
	 */
	public CategoriaTarefa criarCategoria(CategoriaTarefa categoria) {
		return categoriaTarefaRepository.save(categoria);
	}

	/**
	 * Lista todas as categorias
	 */
	public List<CategoriaTarefa> listarTodasCategorias() {
		return categoriaTarefaRepository.findAll();
	}

	/**
	 * Busca categoria por ID
	 */
	public Optional<CategoriaTarefa> buscarCategoriaPorId(Long id) {
		return categoriaTarefaRepository.findById(id);
	}

	/**
	 * Busca categorias por tipo
	 */
	public List<CategoriaTarefa> buscarCategoriasPorTipo(String tipo) {
		return categoriaTarefaRepository.findByTipoContainingIgnoreCase(tipo);
	}

	/**
	 * Atualiza uma categoria existente
	 */
	public CategoriaTarefa atualizarCategoria(Long id, CategoriaTarefa categoria) {
		Optional<CategoriaTarefa> categoriaExistente = categoriaTarefaRepository.findById(id);

		if (categoriaExistente.isEmpty()) {
			throw new IllegalArgumentException(BusinessRules.CategoriaTarefa.CATEGORIA_NAO_ENCONTRADA.getDescricao());
		}

		CategoriaTarefa categoriaAtualizada = categoriaExistente.get();
		categoriaAtualizada.setTipo(categoria.getTipo());

		return categoriaTarefaRepository.save(categoriaAtualizada);
	}

	/**
	 * Deleta uma categoria
	 */
	public void deletarCategoria(Long id) {
		Optional<CategoriaTarefa> categoriaOpt = categoriaTarefaRepository.findById(id);

		if (categoriaOpt.isEmpty()) {
			throw new IllegalArgumentException(BusinessRules.CategoriaTarefa.CATEGORIA_NAO_ENCONTRADA.getDescricao());
		}

		categoriaTarefaRepository.delete(categoriaOpt.get());
	}

	/**
	 * Verifica se uma categoria existe pelo ID
	 */
	public boolean existeCategoria(Long id) {
		return categoriaTarefaRepository.existsById(id);
	}
}
