package act.lms.controller;

import act.lms.entity.CategoriaTarefa;
import act.lms.repository.CategoriaTarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias-tarefa")
@CrossOrigin(origins = "http://localhost:4200")
public class CategoriaTarefaController {

	@Autowired
	private CategoriaTarefaRepository categoriaTarefaRepository;

	@PostMapping
	public ResponseEntity<CategoriaTarefa> criarCategoria(@RequestBody CategoriaTarefa categoria) {
		CategoriaTarefa saved = categoriaTarefaRepository.save(categoria);
		return ResponseEntity.ok(saved);
	}

	@GetMapping
	public ResponseEntity<List<CategoriaTarefa>> listarTodasCategorias() {
		List<CategoriaTarefa> categorias = categoriaTarefaRepository.findAll();
		return ResponseEntity.ok(categorias);
	}

	@GetMapping("/{id}")
	public ResponseEntity<CategoriaTarefa> buscarCategoriaPorId(@PathVariable Long id) {
		return categoriaTarefaRepository.findById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@GetMapping("/buscar")
	public ResponseEntity<List<CategoriaTarefa>> buscarCategoriasPorTipo(@RequestParam String tipo) {
		List<CategoriaTarefa> categorias = categoriaTarefaRepository.findByTipoContainingIgnoreCase(tipo);
		return ResponseEntity.ok(categorias);
	}

	@PutMapping("/{id}")
	public ResponseEntity<CategoriaTarefa> atualizarCategoria(@PathVariable Long id, @RequestBody CategoriaTarefa categoria) {
		return categoriaTarefaRepository.findById(id)
				.map(categoriaExistente -> {
					categoriaExistente.setTipo(categoria.getTipo());
					CategoriaTarefa saved = categoriaTarefaRepository.save(categoriaExistente);
					return ResponseEntity.ok(saved);
				})
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletarCategoria(@PathVariable Long id) {
		return categoriaTarefaRepository.findById(id)
				.map(categoria -> {
					categoriaTarefaRepository.delete(categoria);
					return ResponseEntity.ok().<Void>build();
				})
				.orElse(ResponseEntity.notFound().build());
	}
}