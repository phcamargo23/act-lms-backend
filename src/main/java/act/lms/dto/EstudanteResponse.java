package act.lms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstudanteResponse {
	private Long id;
	private String primeiroNome;
	private String ultimoNome;
	private LocalDate dataNascimento;
	private String email;
	private String telefone;
	private LocalDateTime dataCriacao;
}
