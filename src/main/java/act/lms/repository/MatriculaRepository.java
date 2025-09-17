package act.lms.repository;

import act.lms.entity.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MatriculaRepository extends JpaRepository<Matricula, Long> {

	List<Matricula> findByUsuarioIdAndAtivaTrue(Long usuarioId);

	List<Matricula> findByCursoIdAndAtivaTrue(Long cursoId);

	Optional<Matricula> findByUsuarioIdAndCursoIdAndAtivaTrue(Long usuarioId, Long cursoId);

	boolean existsByUsuarioIdAndCursoIdAndAtivaTrue(Long usuarioId, Long cursoId);

	@Query("SELECT m FROM Matricula m WHERE m.usuario.id = :usuarioId AND m.ativa = true")
	List<Matricula> findMatriculasAtivasPorUsuario(@Param("usuarioId") Long usuarioId);
}

