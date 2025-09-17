package act.lms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatriculaResponse {
	private Long id;
	private Long usuarioId;
	private String usuarioNome;
	private Long cursoId;
	private String cursoNome;
	private LocalDateTime dataInscricao;
	private Boolean ativa;
	private LocalDateTime dataCriacao;
	private LocalDateTime dataAtualizacao;
}

