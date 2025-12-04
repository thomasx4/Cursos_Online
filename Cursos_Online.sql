CREATE DATABASE CursosOnline;

USE CursosOnline;

CREATE TABLE categoria (
	ID INT PRIMARY KEY AUTO_INCREMENT,
    nom_categoria VARCHAR (12),
    email VARCHAR (30),
    estado VARCHAR (12)
);

CREATE TABLE cursos (
	ID_curso INT PRIMARY KEY AUTO_INCREMENT,
    nom_curso VARCHAR (12),
    categoria INT,
    foreign key (categoria) references Categoria (ID)
);

CREATE TABLE estudiantes (
	ID_estudiantes INT PRIMARY KEY AUTO_INCREMENT,
    nom_curso VARCHAR (12),
    email VARCHAR (12)
);

CREATE TABLE estudiantes_cursos (
	estudiante INT,
    curso INT,
    foreign key (estudiante) references estudiantes (ID_estudiantes),
    foreign key (curso) references cursos (ID_curso)
);