package act.lms.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstudanteRequest {

	@NotBlank(message = "Primeiro nome é obrigatório")
	@Size(max = 50, message = "Primeiro nome deve ter no máximo 50 caracteres")
	private String primeiroNome;

	@NotBlank(message = "Último nome é obrigatório")
	@Size(max = 50, message = "Último nome deve ter no máximo 50 caracteres")
	private String ultimoNome;

	@NotNull(message = "Data de nascimento é obrigatória")
	@Past(message = "Data de nascimento deve ser no passado")
	private LocalDate dataNascimento;

	@NotBlank(message = "Email é obrigatório")
	@Email(message = "Email deve ter formato válido")
	@Size(max = 150, message = "Email deve ter no máximo 150 caracteres")
	private String email;

	@NotBlank(message = "Telefone é obrigatório")
	@Size(max = 20, message = "Telefone deve ter no máximo 20 caracteres")
	private String telefone;

	@NotBlank(message = "Senha é obrigatória")
	@Size(min = 6, max = 255, message = "Senha deve ter entre 6 e 255 caracteres")
	private String senha;
}
