package act.lms.controller;

import act.lms.entity.Curso;
import act.lms.repository.CursoRepository;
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
    private CursoRepository cursoRepository;

    // Criar novo curso
    @PostMapping
    public ResponseEntity<Curso> criarCurso(@RequestBody Curso curso) {
        // Verificar se já existe curso com o mesmo nome
        if (cursoRepository.existsByNome(curso.getNome())) {
            return ResponseEntity.badRequest().build();
        }
        
        Curso cursoSalvo = cursoRepository.save(curso);
        return ResponseEntity.ok(cursoSalvo);
    }

    // Listar todos os cursos
    @GetMapping
    public ResponseEntity<List<Curso>> listarCursos() {
        List<Curso> cursos = cursoRepository.findAll();
        return ResponseEntity.ok(cursos);
    }

    // Listar apenas cursos ativos
    @GetMapping("/ativos")
    public ResponseEntity<List<Curso>> listarCursosAtivos() {
        List<Curso> cursos = cursoRepository.findAllCursosAtivos();
        return ResponseEntity.ok(cursos);
    }

    // Buscar curso por ID
    @GetMapping("/{id}")
    public ResponseEntity<Curso> buscarCurso(@PathVariable Long id) {
        Optional<Curso> curso = cursoRepository.findById(id);
        return curso.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }

    // Buscar curso por nome
    @GetMapping("/nome/{nome}")
    public ResponseEntity<Curso> buscarPorNome(@PathVariable String nome) {
        Optional<Curso> curso = cursoRepository.findByNome(nome);
        return curso.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }

    // Atualizar curso
    @PutMapping("/{id}")
    public ResponseEntity<Curso> atualizarCurso(@PathVariable Long id, @RequestBody Curso cursoAtualizado) {
        Optional<Curso> cursoExistente = cursoRepository.findById(id);
        
        if (cursoExistente.isPresent()) {
            Curso curso = cursoExistente.get();
            curso.setNome(cursoAtualizado.getNome());
            curso.setDescricao(cursoAtualizado.getDescricao());
            curso.setDataInicio(cursoAtualizado.getDataInicio());
            curso.setDataFim(cursoAtualizado.getDataFim());
            curso.setAtivo(cursoAtualizado.getAtivo());
            
            Curso cursoSalvo = cursoRepository.save(curso);
            return ResponseEntity.ok(cursoSalvo);
        }
        
        return ResponseEntity.notFound().build();
    }

    // Deletar curso (soft delete)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarCurso(@PathVariable Long id) {
        Optional<Curso> curso = cursoRepository.findById(id);
        
        if (curso.isPresent()) {
            Curso cursoParaDeletar = curso.get();
            cursoParaDeletar.setAtivo(false);
            cursoRepository.save(cursoParaDeletar);
            return ResponseEntity.ok().build();
        }
        
        return ResponseEntity.notFound().build();
    }
}

