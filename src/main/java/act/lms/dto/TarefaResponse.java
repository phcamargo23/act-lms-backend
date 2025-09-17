package act.lms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TarefaResponse {
	private Long id;
	private Long matriculaId;
	private String matriculaUsuarioNome;
	private Long categoriaId;
	private String categoriaNome;
	private LocalDate dataTarefa;
	private String descricao;
	private Short tempoGastoMinutos;
}