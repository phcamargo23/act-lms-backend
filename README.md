# ACT LMS Backend - Java Spring Boot API

Backend do Sistema de Gerenciamento de Aprendizado (LMS) desenvolvido para a ACT.

## 🚨 Informações Preliminares
- **Documentação geral**: Para informações detalhadas sobre requisitos, especificações e evolução do projeto, consulte a **[Documentação Geral do Projeto](https://evolker.notion.site/LMS-Act-2729966e643e8006aa1ed5edcc2ce275?source=copy_link)**.
- **Usuário Administrador padrão**: foi criado o usuário/senha `admin@exemplo.com` / `123` (já que apenas estudantes podem se inscrever nos cursos através do sistema)

## 📋 Informações do Projeto

- **Java**: 21
- **Spring Boot**: 3.4.0
- **Maven**: Gerenciador de dependências
- **Banco de Dados**: MariaDB

## 🚀 Configuração e Execução

### Pré-requisitos
- **Java 21** instalado
- **Maven** instalado
- **MariaDB** instalado e rodando

### Configuração do Banco de Dados

1. **Criar o banco de dados**:
```sql
CREATE DATABASE act_lms;
```

2. **Executar o script de inicialização**:
```bash
mysql -u root -p act_lms < db/database-starter.sql
```

Este script criará:
- Tabelas: `curso`, `usuario`, `matricula`
- Índices para otimização
- Usuário administrador padrão:
  - **Email**: `admin@exemplo.com`
  - **Senha**: `123`

### Configuração da Aplicação

1. **Configurar credenciais do banco** em `src/main/resources/application.properties`:
```properties
# Configuração do Banco de Dados MariaDB
spring.datasource.url=jdbc:mariadb://localhost:3306/act_lms
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
spring.datasource.driver-class-name=org.mariadb.jdbc.Driver

# Configurações de Localização (Português Brasileiro)
spring.web.locale=pt_BR
spring.web.locale-resolver=fixed
```

### Execução

1. **Instalar dependências e compilar**:
```bash
mvn clean install
```

2. **Executar a aplicação**:
```bash
mvn spring-boot:run
```

A API estará disponível em `http://localhost:8080`

## 🎨 Tecnologias e Dependências

### Core Framework
- **Spring Boot 3.4.0**: Framework principal
- **Java 21**: Linguagem de programação
- **Maven**: Gerenciador de dependências

### Persistência
- **Spring Data JPA**: Abstração de acesso a dados
- **MariaDB Driver**: Conector para MariaDB
- **Hibernate**: ORM (incluído no Spring Data JPA)

### Utilitários
- **Lombok**: Redução de boilerplate
- **Spring Validation**: Validação de dados
- **Spring Web**: API REST

## 📁 Estrutura do Projeto

```
act-lms-backend/
├── src/
│   └── main/
│       ├── java/
│       │   └── act/lms/           # Código fonte Java
│       │       ├── controller/    # Controladores REST
│       │       ├── service/       # Lógica de negócio
│       │       ├── repository/    # Acesso a dados
│       │       ├── model/         # Entidades JPA
│       │       └── dto/           # Data Transfer Objects
│       └── resources/
│           └── application.properties  # Configurações
├── db/
│   └── database-starter.sql      # Script de inicialização do BD
├── target/                       # Arquivos compilados
├── pom.xml                       # Configuração Maven
└── README.md                     # Este arquivo
```

## 🗄️ Modelo de Dados

### Entidades Principais

#### Usuario
- **Campos**: id, nome, primeiro_nome, ultimo_nome, data_nascimento, telefone, tipo_usuario, email, senha, ativo, data_criacao, data_atualizacao
- **Tipos**: ADMIN, ESTUDANTE

#### Curso
- **Campos**: id, nome
- **Constraint**: nome único

#### Matricula
- **Campos**: id, usuario_id, curso_id, data_inscricao
- **Relacionamentos**: Foreign keys para usuario e curso

## 🔗 Endpoints da API

### Usuários
- `GET /api/usuarios` - Listar usuários
- `POST /api/usuarios` - Criar usuário
- `GET /api/usuarios/{id}` - Buscar usuário por ID
- `PUT /api/usuarios/{id}` - Atualizar usuário
- `DELETE /api/usuarios/{id}` - Deletar usuário

### Cursos
- `GET /api/cursos` - Listar cursos
- `POST /api/cursos` - Criar curso
- `GET /api/cursos/{id}` - Buscar curso por ID
- `PUT /api/cursos/{id}` - Atualizar curso
- `DELETE /api/cursos/{id}` - Deletar curso

### Matrículas
- `GET /api/matriculas` - Listar matrículas
- `POST /api/matriculas` - Criar matrícula
- `GET /api/matriculas/{id}` - Buscar matrícula por ID
- `DELETE /api/matriculas/{id}` - Cancelar matrícula

## 🔗 Integração com Frontend

O backend fornece uma API REST que é consumida pelo frontend Angular:
- **URL Base**: `http://localhost:8080`
- **Formato**: JSON
- **CORS**: Configurado para aceitar requisições do frontend

## 🌿 DevOps
- Este projeto utiliza o **Git Flow** como estratégia de branching.[]()
