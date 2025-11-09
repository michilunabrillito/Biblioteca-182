-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1:3306
-- Tiempo de generación: 20-09-2025 a las 01:10:14
-- Versión del servidor: 8.2.0
-- Versión de PHP: 8.3.0

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `biblioteca182`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `libros`
--
USE biblioteca182;
CREATE TABLE libros
 (
  idLibro INT PRIMARY KEY AUTO_INCREMENT,
  nombre VARCHAR(100) NOT NULL,
  autor VARCHAR(120) NOT NULL,
  editorial VARCHAR(50) NOT NULL,
  isbn INT NOT NULL,
  genero VARCHAR(100) NOT NULL,
  discontinuo tinyint(1) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Volcado de datos para la tabla `libros`
--

INSERT INTO libros (nombre, autor, editorial, isbn, genero, discontinuo) VALUES
(1, 'El Principito', 'Saint Exupery', 'Atlantida', 123456, 'Ensayo', 0),
(2, 'Harry Potter', 'J.K. Rowling', 'Atlantida', 123466, 'Novela Fantastica', 1),
(3, 'El laberinto', 'Jorge Luis Borges', 'Galerna', 987654, 'Novela', 0),
(4, 'Buenos Aires de Primavera', 'Jorge Luis Borges', 'Atlantida', 987654, 'Novela de Ficcion', 0),
(5, 'Casa tomada', 'Julio Cortazar', 'Atlantida', 9875558, 'Novela', 1),
(7, 'El viento infinito', 'Julio Cortazar', 'Atlantida', 9888777, 'Ensayo', 1),
(8, 'La casa solitaria', 'Julio Cortazar', 'Galerna', 9888633, 'Poema', 0),
(9, 'La playa', 'Mabel Arteaga', 'Galerna', 98833, 'Poema', 0),
(11, 'Las aventuras de Chatran', 'Emilse Murillo', 'Atlantida', 7897987, 'Super Poema', 1),
(12, 'Cuando la lluvia pasa', 'Helena Fuentes', 'Galerna', 123456, 'Poes
 ía', 0),
(14, 'El caminante', 'Pedro Suarez', 'Sur', 777888, 'Novela', 0),
(15, 'Habia una vez', 'Anonimo', 'Galerna', 888444, 'Cuento Infantil', 1);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `libros`
--
ALTER TABLE `libros`
  ADD PRIMARY KEY (`idLibro`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `libros`
--
ALTER TABLE `libros`
  MODIFY `idLibro` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=17;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;

CREATE TABLE alumno
(
idAlumno INT PRIMARY KEY AUTO_INCREMENT,
idPersona INT NOT NULL,
nombre VARCHAR (100),
apellido VARCHAR(100),
dni INT NOT NULL,
email VARCHAR(100)
);

CREATE TABLE bibliotecario
(
idBibliotecario INT PRIMARY KEY AUTO_INCREMENT,
idPersona INT NOT NULL,
nroEmpleado INT NOT NULL,
turno CHAR (1)
);




