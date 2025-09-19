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

	List<Matricula> findByUsuarioId(Long usuarioId);

	List<Matricula> findByCursoId(Long cursoId);

	Optional<Matricula> findByUsuarioIdAndCursoId(Long usuarioId, Long cursoId);

	boolean existsByUsuarioIdAndCursoId(Long usuarioId, Long cursoId);

	@Query("SELECT m FROM Matricula m WHERE m.usuario.id = :usuarioId")
	List<Matricula> findMatriculasPorUsuario(@Param("usuarioId") Long usuarioId);

	/**
	 * Conta o número de matrículas ativas de um usuário
	 */
	long countByUsuarioId(Long usuarioId);
}