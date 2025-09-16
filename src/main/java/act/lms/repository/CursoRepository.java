package act.lms.repository;

import act.lms.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
    
    // Buscar por nome
    Optional<Curso> findByNome(String nome);
    
    // Buscar cursos ativos
    List<Curso> findByAtivoTrue();
    
    // Buscar por nome contendo texto
    List<Curso> findByNomeContainingIgnoreCase(String nome);
    
    // Verificar se existe curso com nome específico
    boolean existsByNome(String nome);
    
    // Query customizada para buscar cursos ativos
    @Query("SELECT c FROM Curso c WHERE c.ativo = true ORDER BY c.nome")
    List<Curso> findAllCursosAtivos();
}

