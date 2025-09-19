package act.lms.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatriculaRequest {

	@NotNull(message = "ID do usuário é obrigatório")
	private Long usuarioId;

	@NotNull(message = "ID do curso é obrigatório")
	private Long cursoId;
}
