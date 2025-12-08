CREATE database academias;
use academias;

create table pessoa(
	id int primary key auto_increment,
    nome varchar(150) not null,
    cpf varchar(15) not null,
    rg varchar(45) not null UNIQUE,
    email varchar(150),
    telefone varchar(50) not null,
    dataDeNascimento varchar(150) not null,
    necessidadeEspecial varchar(150)
);

create table aluno(
    id int primary key auto_increment,
    id_pessoa int,
    objetivo varchar(500),
    foreign key(id_pessoa) references pessoa(id) ON DELETE CASCADE
);

create table advertencia(
	id int primary key auto_increment,
    motivo varchar(500) not null,
    penalidade varchar(500),
    data varchar(500) not null,
    id_aluno int not null,
    foreign key(id_aluno) references aluno(id) ON DELETE CASCADE
);

create table avaliacaoFisica(
	id int primary key auto_increment,
    id_aluno int,
    bracoEsquerdo varchar(20),
    bracoDireito varchar(20),
    pernaEsquerda varchar(20),
    pernaDireita varchar(20),
    cintura varchar(20),
    abdomen varchar(20),
    busto varchar(20),
	pescoco varchar(20),
    gorduraCorporal varchar(20),
    bancoDeWells varchar(20),
    altura varchar(20),
    peso varchar(20),
    foreign key (id_aluno) references aluno(id) ON DELETE CASCADE
);

create table funcionario(
	id int primary key auto_increment,
    id_pessoa int not null,
    areaAtuacao varchar(150),
    salario varchar(100),
    foreign key(id_pessoa) references pessoa(id) ON DELETE CASCADE
);

create table exercicio(
	id int primary key auto_increment,
    nome varchar(100),
    conjuntoMuscularAlvo varchar(100),
    nivelDeDificuldade varchar(100)
);

create table area(
	id int primary key auto_increment,
    nome varchar(100)
);

create table area_exercicio(
	id_exercicio int not null,
    id_area int not null,
    primary key(id_exercicio, id_area),
    foreign key (id_exercicio) references exercicio(id) ON DELETE CASCADE,
    foreign key (id_area) references area(id) ON DELETE CASCADE
);

create table academia(
	id int primary key auto_increment,
    nome varchar(100) not null,
    endereco varchar(200),
    horarioDeFuncionamento varchar(200)
);

create table academia_aluno(
	id_aluno int not null,
    id_academia int not null,
    primary key(id_aluno, id_academia),
    foreign key(id_aluno) references aluno(id) ON DELETE CASCADE,
    foreign key(id_academia) references academia(id) ON DELETE CASCADE
);

create table academia_funcionario(
	id_funcionario int not null,
    id_academia int not null,
    primary key(id_funcionario, id_academia),
    foreign key(id_funcionario) references funcionario(id) ON DELETE CASCADE,
    foreign key(id_academia) references academia(id) ON DELETE CASCADE
);

create table academia_area(
	id_area int not null,
    id_academia int not null,
    primary key(id_area, id_academia),
    foreign key(id_area) references area(id) ON DELETE CASCADE,
    foreign key(id_academia) references academia(id) ON DELETE CASCADE
);