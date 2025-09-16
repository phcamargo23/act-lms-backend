package act.lms.controller;

import act.lms.entity.Usuario;
import act.lms.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Criar novo usuário
    @PostMapping
    public ResponseEntity<Usuario> criarUsuario(@RequestBody Usuario usuario) {
        Usuario usuarioSalvo = usuarioRepository.save(usuario);
        return ResponseEntity.ok(usuarioSalvo);
    }

    // Listar todos os usuários
    @GetMapping
    public ResponseEntity<List<Usuario>> listarUsuarios() {
        List<Usuario> usuarios = usuarioRepository.findAll();
        return ResponseEntity.ok(usuarios);
    }

    // Buscar usuário por ID
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscarUsuario(@PathVariable Long id) {
        Optional<Usuario> usuario = usuarioRepository.findById(id);
        return usuario.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }

    // Listar apenas os nomes dos usuários ativos
    @GetMapping("/nomes-ativos")
    public ResponseEntity<List<String>> listarNomesAtivos() {
        List<String> nomes = usuarioRepository.findAllNomesAtivos();
        return ResponseEntity.ok(nomes);
    }

    // Teste de conexão com o banco
    @GetMapping("/teste-conexao")
    public ResponseEntity<String> testarConexao() {
        try {
            Long totalUsuarios = usuarioRepository.count();
            return ResponseEntity.ok("Conexão com MariaDB funcionando! Total de usuários: " + totalUsuarios);
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("Erro na conexão: " + e.getMessage());
        }
    }

    // Buscar usuário por email
    @GetMapping("/email/{email}")
    public ResponseEntity<Usuario> buscarPorEmail(@PathVariable String email) {
        Optional<Usuario> usuario = usuarioRepository.findByEmail(email);
        return usuario.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }
}
