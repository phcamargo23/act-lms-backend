package act.lms.repository;

import act.lms.entity.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

	List<Tarefa> findByMatriculaId(Long matriculaId);

	List<Tarefa> findByCategoriaId(Long categoriaId);

	List<Tarefa> findByDataTarefaBetween(LocalDate dataInicio, LocalDate dataFim);

	List<Tarefa> findByMatriculaIdAndDataTarefaBetween(Long matriculaId, LocalDate dataInicio, LocalDate dataFim);

	@Query("SELECT t FROM Tarefa t WHERE t.matricula.id = :matriculaId AND t.dataTarefa = :dataTarefa")
	List<Tarefa> findByMatriculaIdAndDataTarefa(@Param("matriculaId") Long matriculaId, @Param("dataTarefa") LocalDate dataTarefa);

	@Query("SELECT SUM(t.tempoGastoMinutos) FROM Tarefa t WHERE t.matricula.id = :matriculaId AND t.dataTarefa BETWEEN :dataInicio AND :dataFim")
	Integer sumTempoGastoByMatriculaIdAndDataTarefaBetween(@Param("matriculaId") Long matriculaId,
														   @Param("dataInicio") LocalDate dataInicio,
														   @Param("dataFim") LocalDate dataFim);
}
