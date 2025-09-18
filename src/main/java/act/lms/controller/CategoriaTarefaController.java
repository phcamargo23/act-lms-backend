package act.lms.controller;

import act.lms.entity.CategoriaTarefa;
import act.lms.service.CategoriaTarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias-tarefa")
@CrossOrigin(origins = "http://localhost:4200")
public class CategoriaTarefaController {

	@Autowired
	private CategoriaTarefaService categoriaTarefaService;

	@PostMapping
	public ResponseEntity<CategoriaTarefa> criarCategoria(@RequestBody CategoriaTarefa categoria) {
		// Validação de entrada
		if (categoria == null || categoria.getTipo() == null || categoria.getTipo().trim().isEmpty()) {
			return ResponseEntity.badRequest().build();
		}

		try {
			CategoriaTarefa saved = categoriaTarefaService.criarCategoria(categoria);
			return ResponseEntity.ok(saved);
		} catch (Exception e) {
			return ResponseEntity.status(500).build();
		}
	}

	@GetMapping
	public ResponseEntity<List<CategoriaTarefa>> listarTodasCategorias() {
		List<CategoriaTarefa> categorias = categoriaTarefaService.listarTodasCategorias();
		return ResponseEntity.ok(categorias);
	}

	@GetMapping("/{id}")
	public ResponseEntity<CategoriaTarefa> buscarCategoriaPorId(@PathVariable Long id) {
		// Validação de entrada
		if (id == null || id <= 0) {
			return ResponseEntity.badRequest().build();
		}

		return categoriaTarefaService.buscarCategoriaPorId(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@GetMapping("/buscar")
	public ResponseEntity<List<CategoriaTarefa>> buscarCategoriasPorTipo(@RequestParam String tipo) {
		// Validação de entrada
		if (tipo == null || tipo.trim().isEmpty()) {
			return ResponseEntity.badRequest().build();
		}

		List<CategoriaTarefa> categorias = categoriaTarefaService.buscarCategoriasPorTipo(tipo);
		return ResponseEntity.ok(categorias);
	}

	@PutMapping("/{id}")
	public ResponseEntity<CategoriaTarefa> atualizarCategoria(@PathVariable Long id, @RequestBody CategoriaTarefa categoria) {
		// Validação de entrada
		if (id == null || id <= 0 || categoria == null || categoria.getTipo() == null || categoria.getTipo().trim().isEmpty()) {
			return ResponseEntity.badRequest().build();
		}

		try {
			CategoriaTarefa saved = categoriaTarefaService.atualizarCategoria(id, categoria);
			return ResponseEntity.ok(saved);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		} catch (Exception e) {
			return ResponseEntity.status(500).build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletarCategoria(@PathVariable Long id) {
		// Validação de entrada
		if (id == null || id <= 0) {
			return ResponseEntity.badRequest().build();
		}

		try {
			categoriaTarefaService.deletarCategoria(id);
			return ResponseEntity.ok().build();
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		} catch (Exception e) {
			return ResponseEntity.status(500).build();
		}
	}
}