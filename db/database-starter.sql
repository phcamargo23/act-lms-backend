create table curso
(
    id   bigint auto_increment
        primary key,
    nome varchar(200) not null,
    constraint nome
        unique (nome)
);

create table usuario
(
    id               bigint auto_increment
        primary key,
    nome             varchar(100)                                          null,
    primeiro_nome    varchar(50)                                           null,
    ultimo_nome      varchar(50)                                           null,
    data_nascimento  date                                                  null,
    telefone         varchar(20)                                           null,
    tipo_usuario     enum ('ADMIN', 'ESTUDANTE') default 'ESTUDANTE'       not null,
    email            varchar(150)                                          null,
    senha            varchar(255)                                          not null,
    ativo            tinyint(1)                  default 1                 not null,
    data_criacao     datetime                    default CURRENT_TIMESTAMP not null,
    data_atualizacao datetime                                              null
);

create table matricula
(
    id             bigint auto_increment
        primary key,
    usuario_id     bigint                   not null,
    curso_id       bigint                   not null,
    data_inscricao date default (curdate()) not null,
    constraint fk_matricula_curso
        foreign key (curso_id) references curso (id)
            on update cascade,
    constraint fk_matricula_usuario
        foreign key (usuario_id) references usuario (id)
            on update cascade
);

create index idx_matricula_curso
    on matricula (curso_id);

create index idx_matricula_usuario
    on matricula (usuario_id);

create index idx_usuario_ativo
    on usuario (ativo);

create index idx_usuario_email
    on usuario (email);

create index idx_usuario_tipo
    on usuario (tipo_usuario);


-- Insert para criar usuário administrador
INSERT INTO usuario (
    nome,
    primeiro_nome,
    ultimo_nome,
    data_nascimento,
    telefone,
    tipo_usuario,
    email,
    senha,
    ativo,
    data_atualizacao
) VALUES (
             'Admin Exemplo',
             'Admin',
             'Exemplo',
             '1990-01-01',
             '(11) 99999-9999',
             'ADMIN',
             'admin@exemplo.com',
             '123', -- senha: 'password123'
             1,
             NOW()
         );
