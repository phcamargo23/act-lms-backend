package act.lms.repository;

import act.lms.entity.CategoriaTarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoriaTarefaRepository extends JpaRepository<CategoriaTarefa, Long> {

	List<CategoriaTarefa> findByTipoContainingIgnoreCase(String tipo);
}