package act.lms.repository;

import act.lms.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {

	// Buscar por nome
	Optional<Curso> findByNome(String nome);

	// Buscar por nome contendo texto
	List<Curso> findByNomeContainingIgnoreCase(String nome);

	// Verificar se existe curso com nome específico
	boolean existsByNome(String nome);
}



