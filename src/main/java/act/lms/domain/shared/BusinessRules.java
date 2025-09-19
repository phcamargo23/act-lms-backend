package act.lms.domain.shared;

/**
 * Centraliza todas as regras de negócio do sistema LMS
 */
public final class BusinessRules {

	private BusinessRules() {
	} // utility class

	/**
	 * Regras relacionadas ao registro e validação de usuários
	 */
	public enum Usuario {
		/**
		 * Idade mínima obrigatória para registro de estudante
		 */
		IDADE_MINIMA_ESTUDANTE("Idade mínima de 16 anos é obrigatória"),

		/**
		 * Email deve ser único no sistema
		 */
		EMAIL_UNICO("Email já está em uso"),

		/**
		 * Senha deve ter tamanho mínimo e máximo
		 */
		SENHA_TAMANHO_VALIDO("Senha deve ter entre 6 e 255 caracteres"),

		/**
		 * Usuário deve estar ativo para fazer login
		 */
		USUARIO_ATIVO_PARA_LOGIN("Usuário inativo"),

		/**
		 * Email ou senha inválidos no login
		 */
		CREDENCIAIS_INVALIDAS("Email ou senha inválidos");

		private final String descricao;

		Usuario(String descricao) {
			this.descricao = descricao;
		}

		public String getDescricao() {
			return descricao;
		}
	}

	/**
	 * Regras relacionadas aos cursos
	 */
	public enum Curso {
		/**
		 * Nome do curso deve ser único
		 */
		NOME_UNICO("Já existe um curso com este nome"),

		/**
		 * Curso deve ter nome válido
		 */
		NOME_VALIDO("Curso deve ter nome não vazio"),

		/**
		 * Curso não encontrado
		 */
		CURSO_NAO_ENCONTRADO("Curso não encontrado");

		private final String descricao;

		Curso(String descricao) {
			this.descricao = descricao;
		}

		public String getDescricao() {
			return descricao;
		}
	}

	/**
	 * Regras relacionadas às matrículas
	 */
	public enum Matricula {
		/**
		 * Usuário não pode se matricular duas vezes no mesmo curso
		 */
		USUARIO_CURSO_UNICO("Usuário já está matriculado neste curso"),

		/**
		 * Usuário deve existir para criar matrícula
		 */
		USUARIO_DEVE_EXISTIR("Usuário não encontrado"),

		/**
		 * Curso deve existir para criar matrícula
		 */
		CURSO_DEVE_EXISTIR("Curso não encontrado"),

		/**
		 * Matrícula não encontrada
		 */
		MATRICULA_NAO_ENCONTRADA("Matrícula não encontrada"),

		/**
		 * Estudante não pode estar matriculado em mais de 3 cursos ao mesmo tempo
		 */
		LIMITE_CURSOS_ESTUDANTE("Estudante não pode estar matriculado em mais de 3 cursos ao mesmo tempo");

		private final String descricao;

		Matricula(String descricao) {
			this.descricao = descricao;
		}

		public String getDescricao() {
			return descricao;
		}
	}

	// Futuras regras aqui:
	// public enum Relatorio { ... }
	// public enum Notificacao { ... }
	// public enum Backup { ... }
}