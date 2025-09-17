package act.lms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TarefaRequest {
	private Long matriculaId;
	private Long categoriaId;
	private LocalDate dataTarefa;
	private String descricao;
	private Short tempoGastoMinutos;
}