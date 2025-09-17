package act.lms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstudanteRequest {
	private String primeiroNome;
	private String ultimoNome;
	private LocalDate dataNascimento;
	private String email;
	private String telefone;
	private String senha;
}
