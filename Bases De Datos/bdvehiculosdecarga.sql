-- phpMyAdmin SQL Dump
-- version 5.1.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 25-06-2022 a las 02:15:19
-- Versión del servidor: 10.4.22-MariaDB
-- Versión de PHP: 8.1.1

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `bdvehiculosdecarga`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `comisionistasprueba`
--

CREATE TABLE `comisionistasprueba` (
  `IdComisionista` int(11) NOT NULL,
  `Apellidos` varchar(60) COLLATE utf32_spanish2_ci NOT NULL,
  `Nombre` varchar(60) COLLATE utf32_spanish2_ci NOT NULL,
  `Direccion` varchar(60) COLLATE utf32_spanish2_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf32 COLLATE=utf32_spanish2_ci;

--
-- Volcado de datos para la tabla `comisionistasprueba`
--

INSERT INTO `comisionistasprueba` (`IdComisionista`, `Apellidos`, `Nombre`, `Direccion`) VALUES
(1, 'Paz', 'Ana', 'Cali'),
(2, 'Corrales', 'Juan', 'Cali'),
(3, 'Valencia', 'Maria', 'Manizales'),
(4, 'Pérez', 'Pepito', 'Cali'),
(5, 'Cortes', 'Diana Marcela', 'Manizales'),
(6, 'Perez', 'Rosa', 'Cali'),
(7, 'Solorsano', 'Diego', 'Cali'),
(8, 'Gómez', 'Claudia', 'Cali'),
(9, 'Rosales', 'Claudia', 'Cali');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `comisionistasventaprueba`
--

CREATE TABLE `comisionistasventaprueba` (
  `IdComisionistaVenta` int(11) NOT NULL,
  `IdComisionista` int(11) NOT NULL,
  `IdInmueble` int(11) NOT NULL,
  `Valor` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf32 COLLATE=utf32_spanish2_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `gastos`
--

CREATE TABLE `gastos` (
  `Idgasto` int(11) NOT NULL,
  `Idviaje` int(11) NOT NULL,
  `Fecha` date NOT NULL,
  `Nombregasto` varchar(12) COLLATE utf32_spanish2_ci NOT NULL,
  `Observaciongasto` text COLLATE utf32_spanish2_ci NOT NULL,
  `Valorgasto` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf32 COLLATE=utf32_spanish2_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `inmueblesprueba`
--

CREATE TABLE `inmueblesprueba` (
  `IdInmueble` int(11) NOT NULL,
  `Direccion` varchar(60) COLLATE utf32_spanish2_ci NOT NULL,
  `Descripcion` varchar(60) COLLATE utf32_spanish2_ci NOT NULL,
  `Sector` varchar(60) COLLATE utf32_spanish2_ci NOT NULL,
  `Valor` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf32 COLLATE=utf32_spanish2_ci;

--
-- Volcado de datos para la tabla `inmueblesprueba`
--

INSERT INTO `inmueblesprueba` (`IdInmueble`, `Direccion`, `Descripcion`, `Sector`, `Valor`) VALUES
(1, 'Cali', 'Apartamento', 'Sur', 320000000),
(2, 'Cali', 'Casa', 'Norte', 350000000),
(3, 'Cali calle 18A No 55-105A', 'Apartaestudio', 'Oriente', 90000000),
(4, 'Cali, calle 50 # 53-58', 'Apartamento', 'Sur', 245000000),
(5, 'Cali', 'Carrera 105 # 89-91', 'Sur', 145500000),
(6, 'Cali, Cra 25-47', 'Apartaestudio', 'Oriente', 145000000),
(7, 'Cali', 'Carrera 90 # 100-99', 'Sur', 450000000),
(8, 'Jamundi', 'Casa', 'Carrera 109 # 2985', 350000000),
(9, 'Jamundi', 'Casa', 'Sur - Ciudad Country', 320000000),
(10, 'Jamundi, Calle 89 # 25-34', 'Casa', 'Sur', 285000000);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `login`
--

CREATE TABLE `login` (
  `Idusuario` int(11) NOT NULL,
  `Nombre` varchar(30) COLLATE utf32_spanish2_ci NOT NULL,
  `Usuario` varchar(30) COLLATE utf32_spanish2_ci NOT NULL,
  `Contraseña` varchar(30) COLLATE utf32_spanish2_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf32 COLLATE=utf32_spanish2_ci;

--
-- Volcado de datos para la tabla `login`
--

INSERT INTO `login` (`Idusuario`, `Nombre`, `Usuario`, `Contraseña`) VALUES
(3, 'Juliana Henao', '987462', 'soyjuliana'),
(4, 'Daniel Ricauerte', '987423', 'Hola'),
(5, 'Sebastian Sayust', '456789', 'Soysayust'),
(6, '', '', ''),
(7, 'Daniel Esteven', 'Ricaurter Rodriguez', 'patitofeo22'),
(8, 'PRUEBA', 'JAJAJ', '1234'),
(9, '1231', 'asdas', 'dasda'),
(10, 'Martha Liliana', 'Mv0291', 'HAHAHA');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `mantenimientos`
--

CREATE TABLE `mantenimientos` (
  `Idmantenimiento` int(11) NOT NULL,
  `Placa` varchar(6) COLLATE utf32_spanish2_ci NOT NULL,
  `Fecha` varchar(15) COLLATE utf32_spanish2_ci NOT NULL,
  `Nombremantenimiento` varchar(50) COLLATE utf32_spanish2_ci NOT NULL,
  `Observacionmantenimiento` text COLLATE utf32_spanish2_ci NOT NULL,
  `Valormantenimiento` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf32 COLLATE=utf32_spanish2_ci;

--
-- Volcado de datos para la tabla `mantenimientos`
--

INSERT INTO `mantenimientos` (`Idmantenimiento`, `Placa`, `Fecha`, `Nombremantenimiento`, `Observacionmantenimiento`, `Valormantenimiento`) VALUES
(16, 'TJW953', '15/4/2022', 'Cambio De Llantas', 'Cambio De 3 Llantas', 1800000),
(18, 'TJW953', '3/4/2022', 'Cambio De Llantas', 'Compra de dos llantas', 1500000),
(20, 'WHW133', '19/5/2022', 'Cambio De Aceite', 'Cambio realizado a los 5000km Proximo cambio 10000 km', 350000),
(21, 'WHW133', '13/5/2022', 'Cambio De Aceite', 'Proximo cambio a los 25000km', 400000),
(22, 'TJW953', '3/5/2022', 'Cambio Filtros', 'Flitro de aire de marca helo', 300000),
(23, 'WHW133', '6/5/2022', 'Calibracion De Llantas', 'Calibracion De Rodamientos', 45000),
(24, 'JAC321', '6/5/2022', 'Calibracion De Llantas', 'Calibracion a llanta delantera derecha', 30000);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `nomina`
--

CREATE TABLE `nomina` (
  `Idnomina` int(11) NOT NULL,
  `Cedulatrabajador` int(11) NOT NULL,
  `Fecha` varchar(15) COLLATE utf32_spanish2_ci NOT NULL,
  `Nombregastotrabajador` varchar(30) COLLATE utf32_spanish2_ci NOT NULL,
  `Observaciongastotrabajador` text COLLATE utf32_spanish2_ci NOT NULL,
  `Valorgastotrabajador` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf32 COLLATE=utf32_spanish2_ci;

--
-- Volcado de datos para la tabla `nomina`
--

INSERT INTO `nomina` (`Idnomina`, `Cedulatrabajador`, `Fecha`, `Nombregastotrabajador`, `Observaciongastotrabajador`, `Valorgastotrabajador`) VALUES
(1, 1109541236, '5/4/2022', 'Pago Enero', 'Pago primera quincena de enero', 360000),
(2, 1109541236, '31/1/2022', 'Pago Salario Enero', 'Pago segunda quincena de enero', 450000),
(4, 31964028, '14/4/2022', 'Pago abril', 'Pago primera quincena de abril por 350.000 de quincena mas recargue extra por 30.000', 380000),
(5, 31964028, '17/5/2022', '1 pago mayo', 'Ninguna', 540000),
(6, 31964028, '5/5/2022', 'Primer pago junio', 'extra recargo por 30000', 350000),
(7, 31964028, '3/5/2022', 'Pago nomina Enero', 'Pago primera quincena ', 380000);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `pruebapersonas`
--

CREATE TABLE `pruebapersonas` (
  `IdPersona` int(11) NOT NULL,
  `Apellidos` varchar(20) COLLATE utf32_spanish2_ci NOT NULL,
  `Nombres` varchar(90) COLLATE utf32_spanish2_ci NOT NULL,
  `Salario` double NOT NULL,
  `Genero` varchar(1) COLLATE utf32_spanish2_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf32 COLLATE=utf32_spanish2_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `trabajadores`
--

CREATE TABLE `trabajadores` (
  `Cedulatrabajador` int(11) NOT NULL,
  `Nombre` varchar(30) COLLATE utf32_spanish2_ci NOT NULL,
  `Apellido` varchar(30) COLLATE utf32_spanish2_ci NOT NULL,
  `Direccion` varchar(20) COLLATE utf32_spanish2_ci NOT NULL,
  `Telefono` varchar(30) COLLATE utf32_spanish2_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf32 COLLATE=utf32_spanish2_ci;

--
-- Volcado de datos para la tabla `trabajadores`
--

INSERT INTO `trabajadores` (`Cedulatrabajador`, `Nombre`, `Apellido`, `Direccion`, `Telefono`) VALUES
(31964028, 'JOSE ALFREDO', 'GARCIA', 'CARRERA 34 28-07', '3214569874'),
(1109541236, 'JUAN SEBASTIAN', 'RIOS ALTAMIRANO', 'CALLE 14 36-48', '3137632211');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `vehiculos`
--

CREATE TABLE `vehiculos` (
  `Placa` varchar(6) COLLATE utf32_spanish2_ci NOT NULL,
  `CapacidadCarga` varchar(10) COLLATE utf32_spanish2_ci NOT NULL,
  `TipoVehiculo` varchar(15) COLLATE utf32_spanish2_ci NOT NULL,
  `Modelo` varchar(4) COLLATE utf32_spanish2_ci NOT NULL,
  `Marca` varchar(20) COLLATE utf32_spanish2_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf32 COLLATE=utf32_spanish2_ci;

--
-- Volcado de datos para la tabla `vehiculos`
--

INSERT INTO `vehiculos` (`Placa`, `CapacidadCarga`, `TipoVehiculo`, `Modelo`, `Marca`) VALUES
('JAC321', '3080KG', 'CAMION', '2020', 'JAC'),
('TJW953', '5048KG', 'TURBO', '2014', 'CHEVROLETH'),
('WHW133', '3065KG', 'CAMION', '2016', 'JAC'),
('WNX328', '32000KG', 'TRACTOMULA', '2034', 'FAW');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `viajes`
--

CREATE TABLE `viajes` (
  `Idviaje` int(11) NOT NULL,
  `Placa` varchar(6) COLLATE utf32_spanish2_ci NOT NULL,
  `Cedulatrabajador` int(11) NOT NULL,
  `Departamento` varchar(150) COLLATE utf32_spanish2_ci NOT NULL,
  `Municipio` varchar(150) COLLATE utf32_spanish2_ci NOT NULL,
  `Fecha` varchar(20) COLLATE utf32_spanish2_ci NOT NULL,
  `Nummanifiesto` varchar(12) COLLATE utf32_spanish2_ci NOT NULL,
  `Valorflete` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf32 COLLATE=utf32_spanish2_ci;

--
-- Volcado de datos para la tabla `viajes`
--

INSERT INTO `viajes` (`Idviaje`, `Placa`, `Cedulatrabajador`, `Departamento`, `Municipio`, `Fecha`, `Nummanifiesto`, `Valorflete`) VALUES
(7, 'TJW953', 1109541236, '5-ANTIOQUIA', '177-Caucasia', '10/4/2022', '9844984', 698400),
(8, 'TJW953', 1109541236, '13-BOLÍVAR', '814-San Jacinto', '17/4/2022', '56465498', 987321),
(13, 'TJW953', 1109541236, '5-ANTIOQUIA', '31-Amalfi', '10/04/2021', '2112412', 2),
(14, 'TJW953', 1109541236, '91-AMAZONAS', '503-Leticia', '04/10/2022', '68964', 6561651),
(15, 'TJW953', 1109541236, '81-ARAUCA', '712-Puerto Rondón', '9/4/2022', '70150', 450000),
(17, 'WHW133', 31964028, '19-CAUCA', '679-Popayán', '13/4/2022', '7634252', 350700),
(18, 'WHW133', 1109541236, '5-ANTIOQUIA', '547-Medellín', '19/4/2022', '5646545', 150000),
(19, 'WHW133', 31964028, '76-VALLE DEL CAUCA', '150-Calí', '18/5/2022', 'A54225B23', 200000),
(20, 'WHW133', 1109541236, '5-ANTIOQUIA', '457-La Ceja', '18/5/2022', '4142424', 450000),
(21, 'TJW953', 31964028, '11-BOGOTÁ, D.C.', '107-Bogotá D.C.', '17/4/2022', '13123', 12312),
(24, 'JAC321', 1109541236, '76-VALLE DEL CAUCA', '127-Buga', '11/5/2022', 'a4314141', 430000);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `comisionistasprueba`
--
ALTER TABLE `comisionistasprueba`
  ADD PRIMARY KEY (`IdComisionista`);

--
-- Indices de la tabla `comisionistasventaprueba`
--
ALTER TABLE `comisionistasventaprueba`
  ADD PRIMARY KEY (`IdComisionistaVenta`),
  ADD KEY `IdComisionista` (`IdComisionista`),
  ADD KEY `IdInmueble` (`IdInmueble`);

--
-- Indices de la tabla `gastos`
--
ALTER TABLE `gastos`
  ADD PRIMARY KEY (`Idgasto`),
  ADD KEY `Idviaje` (`Idviaje`);

--
-- Indices de la tabla `inmueblesprueba`
--
ALTER TABLE `inmueblesprueba`
  ADD PRIMARY KEY (`IdInmueble`);

--
-- Indices de la tabla `login`
--
ALTER TABLE `login`
  ADD PRIMARY KEY (`Idusuario`);

--
-- Indices de la tabla `mantenimientos`
--
ALTER TABLE `mantenimientos`
  ADD PRIMARY KEY (`Idmantenimiento`),
  ADD KEY `Placa` (`Placa`);

--
-- Indices de la tabla `nomina`
--
ALTER TABLE `nomina`
  ADD PRIMARY KEY (`Idnomina`),
  ADD KEY `Cedulatrabajador` (`Cedulatrabajador`);

--
-- Indices de la tabla `pruebapersonas`
--
ALTER TABLE `pruebapersonas`
  ADD PRIMARY KEY (`IdPersona`);

--
-- Indices de la tabla `trabajadores`
--
ALTER TABLE `trabajadores`
  ADD PRIMARY KEY (`Cedulatrabajador`);

--
-- Indices de la tabla `vehiculos`
--
ALTER TABLE `vehiculos`
  ADD PRIMARY KEY (`Placa`);

--
-- Indices de la tabla `viajes`
--
ALTER TABLE `viajes`
  ADD PRIMARY KEY (`Idviaje`),
  ADD KEY `Placa` (`Placa`),
  ADD KEY `Cedulatrabajador` (`Cedulatrabajador`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `gastos`
--
ALTER TABLE `gastos`
  MODIFY `Idgasto` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `login`
--
ALTER TABLE `login`
  MODIFY `Idusuario` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT de la tabla `mantenimientos`
--
ALTER TABLE `mantenimientos`
  MODIFY `Idmantenimiento` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=25;

--
-- AUTO_INCREMENT de la tabla `nomina`
--
ALTER TABLE `nomina`
  MODIFY `Idnomina` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT de la tabla `pruebapersonas`
--
ALTER TABLE `pruebapersonas`
  MODIFY `IdPersona` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT de la tabla `viajes`
--
ALTER TABLE `viajes`
  MODIFY `Idviaje` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=25;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `gastos`
--
ALTER TABLE `gastos`
  ADD CONSTRAINT `gastos_ibfk_1` FOREIGN KEY (`Idviaje`) REFERENCES `viajes` (`Idviaje`);

--
-- Filtros para la tabla `mantenimientos`
--
ALTER TABLE `mantenimientos`
  ADD CONSTRAINT `mantenimientos_ibfk_1` FOREIGN KEY (`Placa`) REFERENCES `vehiculos` (`Placa`);

--
-- Filtros para la tabla `nomina`
--
ALTER TABLE `nomina`
  ADD CONSTRAINT `nomina_ibfk_1` FOREIGN KEY (`Cedulatrabajador`) REFERENCES `trabajadores` (`Cedulatrabajador`);

--
-- Filtros para la tabla `viajes`
--
ALTER TABLE `viajes`
  ADD CONSTRAINT `viajes_ibfk_1` FOREIGN KEY (`Placa`) REFERENCES `vehiculos` (`Placa`),
  ADD CONSTRAINT `viajes_ibfk_2` FOREIGN KEY (`Cedulatrabajador`) REFERENCES `trabajadores` (`Cedulatrabajador`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
