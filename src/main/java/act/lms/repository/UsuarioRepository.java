package act.lms.repository;

import act.lms.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    // Buscar por email
    Optional<Usuario> findByEmail(String email);
    
    // Buscar usuários ativos
    List<Usuario> findByAtivoTrue();
    
    // Buscar por nome contendo texto
    List<Usuario> findByNomeContainingIgnoreCase(String nome);
    
    // Query customizada para buscar todos os nomes
    @Query("SELECT u.nome FROM Usuario u WHERE u.ativo = true")
    List<String> findAllNomesAtivos();
    
    // Query para contar usuários ativos
    @Query("SELECT COUNT(u) FROM Usuario u WHERE u.ativo = true")
    Long countUsuariosAtivos();
}

