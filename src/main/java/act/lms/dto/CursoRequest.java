package act.lms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CursoRequest {

	@NotBlank(message = "Nome do curso é obrigatório")
	@Size(min = 3, max = 200, message = "Nome do curso deve ter entre 3 e 200 caracteres")
	private String nome;
}