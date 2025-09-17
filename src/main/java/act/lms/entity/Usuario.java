package act.lms.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "usuario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "nome", nullable = false, length = 100)
	private String nome;

	@Column(name = "primeiro_nome", length = 50)
	private String primeiroNome;

	@Column(name = "ultimo_nome", length = 50)
	private String ultimoNome;

	@Column(name = "data_nascimento")
	private LocalDate dataNascimento;

	@Column(name = "telefone", length = 20)
	private String telefone;

	@Enumerated(EnumType.STRING)
	@Column(name = "tipo_usuario", nullable = false)
	private TipoUsuario tipoUsuario = TipoUsuario.ESTUDANTE;

	@Column(name = "email", nullable = false, unique = true, length = 150)
	private String email;

	@Column(name = "senha", nullable = false, length = 255)
	private String senha;

	@Column(name = "ativo", nullable = false)
	private Boolean ativo = true;

	@Column(name = "data_criacao", nullable = false)
	private LocalDateTime dataCriacao = LocalDateTime.now();

	@Column(name = "data_atualizacao")
	private LocalDateTime dataAtualizacao;

	@PreUpdate
	public void preUpdate() {
		this.dataAtualizacao = LocalDateTime.now();
	}
}
