drop database if exists BookWorld;

create database BookWorld;

use BookWorld;

create table genero(
id INT AUTO_INCREMENT PRIMARY KEY,
genero VARCHAR(100) NOT NULL
);

INSERT INTO genero (genero) VALUES
('Ciencia Ficcion'),
('Drama'),
('Romance'),
('Terror');

create table libro(
id INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(100) NOT NULL,
genero_id int NOT NULL,
FOREIGN KEY (genero_id) REFERENCES genero(id)
);

INSERT INTO libro (nombre,genero_id) VALUES
('Geronimo Stilton',1),
('Los Futbolisimos',2),
('La Tuneladora',3);

create table cliente(
id INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(100) NOT NULL
);

INSERT INTO cliente (nombre) VALUES
('Ian'),
('Mario'),
('Iris'),
('Cristian');


create table pedido(
id INT AUTO_INCREMENT PRIMARY KEY,
detalle VARCHAR(100) NOT NULL,
cliente_id INT not null,
FOREIGN KEY (cliente_id) REFERENCES cliente(id),
libro_id int not null,
FOREIGN KEY (libro_id) REFERENCES libro(id)
);

INSERT INTO pedido (detalle,cliente_id,libro_id) VALUES
('Detalle 1',1,1),
('Detalle 2',2,2),
('Detalle 3',3,3);

create table venta(
id INT AUTO_INCREMENT PRIMARY KEY,
detalle_id INT NOT NULL,
FOREIGN KEY (detalle_id) REFERENCES pedido(id)
);

INSERT INTO venta (detalle_id) VALUES
(1),
(2),
(3);




