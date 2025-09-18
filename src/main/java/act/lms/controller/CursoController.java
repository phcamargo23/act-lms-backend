package act.lms.controller;

import act.lms.entity.Curso;
import act.lms.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cursos")
@CrossOrigin(origins = "*")
public class CursoController {

	@Autowired
	private CursoService cursoService;

	// Criar novo curso
	@PostMapping
	public ResponseEntity<Curso> criarCurso(@RequestBody Curso curso) {
		// Validação de entrada
		if (curso == null || curso.getNome() == null || curso.getNome().trim().isEmpty()) {
			return ResponseEntity.badRequest().build();
		}

		try {
			Curso cursoSalvo = cursoService.criarCurso(curso);
			return ResponseEntity.ok(cursoSalvo);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().build();
		} catch (Exception e) {
			return ResponseEntity.status(500).build();
		}
	}

	// Listar todos os cursos
	@GetMapping
	public ResponseEntity<List<Curso>> listarCursos() {
		List<Curso> cursos = cursoService.listarCursos();
		return ResponseEntity.ok(cursos);
	}


	// Buscar curso por ID
	@GetMapping("/{id}")
	public ResponseEntity<Curso> buscarCurso(@PathVariable Long id) {
		// Validação de entrada
		if (id == null || id <= 0) {
			return ResponseEntity.badRequest().build();
		}

		Optional<Curso> curso = cursoService.buscarCursoPorId(id);
		return curso.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	// Buscar curso por nome
	@GetMapping("/nome/{nome}")
	public ResponseEntity<Curso> buscarPorNome(@PathVariable String nome) {
		// Validação de entrada
		if (nome == null || nome.trim().isEmpty()) {
			return ResponseEntity.badRequest().build();
		}

		Optional<Curso> curso = cursoService.buscarPorNome(nome);
		return curso.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	// Atualizar curso
	@PutMapping("/{id}")
	public ResponseEntity<Curso> atualizarCurso(@PathVariable Long id, @RequestBody Curso cursoAtualizado) {
		// Validação de entrada
		if (id == null || id <= 0 || cursoAtualizado == null || cursoAtualizado.getNome() == null || cursoAtualizado.getNome().trim().isEmpty()) {
			return ResponseEntity.badRequest().build();
		}

		try {
			Curso cursoSalvo = cursoService.atualizarCurso(id, cursoAtualizado);
			return ResponseEntity.ok(cursoSalvo);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		} catch (Exception e) {
			return ResponseEntity.status(500).build();
		}
	}

	// Deletar curso
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletarCurso(@PathVariable Long id) {
		// Validação de entrada
		if (id == null || id <= 0) {
			return ResponseEntity.badRequest().build();
		}

		try {
			cursoService.deletarCurso(id);
			return ResponseEntity.ok().build();
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		} catch (Exception e) {
			return ResponseEntity.status(500).build();
		}
	}
}



