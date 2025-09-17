package act.lms.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "tarefa")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tarefa {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "matricula_id", nullable = false)
	private Matricula matricula;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "categoria_id", nullable = false)
	private CategoriaTarefa categoria;

	@Column(name = "data_tarefa", nullable = false)
	private LocalDate dataTarefa;

	@Column(name = "descricao", length = 500)
	private String descricao;

	@Column(name = "tempo_gasto_minutos")
	private Short tempoGastoMinutos;
}