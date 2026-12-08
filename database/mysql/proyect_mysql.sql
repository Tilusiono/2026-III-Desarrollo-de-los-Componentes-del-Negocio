CREATE DATABASE  IF NOT EXISTS `proyecto_mysql` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `proyecto_mysql`;
-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: proyecto_mysql
-- ------------------------------------------------------
-- Server version	8.0.46

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `alumno_grupo`
--

DROP TABLE IF EXISTS `alumno_grupo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `alumno_grupo` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `alumno_id` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `grupo_id` bigint NOT NULL,
  `fecha_inscripcion` date NOT NULL,
  `estado` tinyint(1) NOT NULL DEFAULT '1',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uq_alumno_grupo` (`alumno_id`,`grupo_id`),
  KEY `ix_ag_grupo` (`grupo_id`),
  CONSTRAINT `fk_ag_grupo` FOREIGN KEY (`grupo_id`) REFERENCES `grupo` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=35 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `alumno_grupo`
--

LOCK TABLES `alumno_grupo` WRITE;
/*!40000 ALTER TABLE `alumno_grupo` DISABLE KEYS */;
INSERT INTO `alumno_grupo` VALUES (1,'65b3c2d4f1a0e91111111111',1,'2026-03-01',1),(2,'65b3c2d4f1a0e92222222222',1,'2026-03-01',1),(3,'65b3c2d4f1a0e93333333333',2,'2026-03-02',1),(4,'65b3c2d4f1a0e94444444444',3,'2026-03-02',1),(5,'65b3c2d4f1a0e91111111111',2,'2026-03-01',1),(6,'65b3c2d4f1a0e91111111111',3,'2026-03-01',1),(7,'65b3c2d4f1a0e92222222222',2,'2026-03-01',1),(8,'65b3c2d4f1a0e93333333333',1,'2026-03-02',1),(9,'65b3c2d4f1a0e94444444444',1,'2026-03-02',1),(10,'65b3c2d4f1a0e95555555555',16,'2026-03-03',1),(11,'65b3c2d4f1a0e95555555555',18,'2026-03-03',1),(12,'65b3c2d4f1a0e96666666666',16,'2026-03-03',1),(13,'65b3c2d4f1a0e96666666666',19,'2026-03-03',1),(14,'65b3c2d4f1a0e97777777777',17,'2026-03-04',1),(15,'65b3c2d4f1a0e97777777777',21,'2026-03-04',1),(16,'65b3c2d4f1a0e98888888888',22,'2026-03-04',1),(17,'65b3c2d4f1a0e98888888888',29,'2026-03-04',1),(18,'65b3c2d4f1a0e99999999999',23,'2026-03-05',1),(19,'65b3c2d4f1a0e99999999999',24,'2026-03-05',1),(20,'65b3c2d4f1a0e9aaaaaaaaaa',25,'2026-03-05',1),(21,'65b3c2d4f1a0e9aaaaaaaaaa',26,'2026-03-05',1),(22,'65b3c2d4f1a0e9bbbbbbbbbb',27,'2026-03-06',1),(23,'65b3c2d4f1a0e9bbbbbbbbbb',30,'2026-03-06',0),(24,'65b3c2d4f1a0e9cccccccccc',28,'2026-03-06',1),(25,'65b3c2d4f1a0e9cccccccccc',31,'2026-03-06',1),(26,'65b3c2d4f1a0e9dddddddddd',32,'2026-03-07',1),(27,'65b3c2d4f1a0e9dddddddddd',33,'2026-03-07',1),(28,'65b3c2d4f1a0e9eeeeeeeeee',34,'2026-03-07',1),(29,'65b3c2d4f1a0e9eeeeeeeeee',35,'2026-03-07',1),(30,'65b3c2d4f1a0e9ffffffffff',36,'2026-03-08',1),(31,'65b3c2d4f1a0e9ffffffffff',37,'2026-03-08',1),(32,'65b3c2d4f1a0e91212121212',39,'2026-03-08',1),(33,'65b3c2d4f1a0e93434343434',41,'2026-03-09',1),(34,'65b3c2d4f1a0e95656565656',42,'2026-03-09',1);
/*!40000 ALTER TABLE `alumno_grupo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `curso`
--

DROP TABLE IF EXISTS `curso`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `curso` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `creditos` int DEFAULT NULL,
  `nombre` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `precio` decimal(38,2) DEFAULT NULL,
  `moneda` enum('EUR','PEN','USD') COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=38 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `curso`
--

LOCK TABLES `curso` WRITE;
/*!40000 ALTER TABLE `curso` DISABLE KEYS */;
INSERT INTO `curso` VALUES (8,4,'Algoritmos y Estructuras de Datos',104.31,'PEN'),(9,3,'Arquitectura de Computadoras',208.63,'USD'),(10,4,'Sistemas Operativos',325.05,'PEN'),(11,3,'Redes de Computadoras I',248.38,'PEN'),(12,4,'Ingeniería de Software I',443.69,'PEN'),(13,4,'Ingeniería de Software II',344.77,'USD'),(14,3,'Seguridad Informática',307.31,'USD'),(15,4,'Inteligencia Artificial',486.02,'EUR'),(16,3,'Computación en la Nube',168.55,'EUR'),(17,4,'Desarrollo de Aplicaciones Móviles',178.23,'EUR'),(18,3,'Matemática Discreta',69.54,'PEN'),(19,4,'Estadística y Probabilidades',167.12,'USD'),(20,3,'Álgebra Lineal',299.34,'USD'),(21,4,'Cálculo Vectorial',133.49,'EUR'),(22,3,'Física para Informática',292.18,'PEN'),(23,3,'Gestión de Proyectos TI',300.05,'PEN'),(24,4,'Minería de Datos',371.37,'USD'),(25,3,'Interacción Humano-Computador',305.59,'EUR'),(26,4,'Programación Concurrente y Distribuida',213.86,'USD'),(27,3,'Auditoria de Sistemas',412.95,'EUR'),(28,4,'Arquitectura de Microservicios',71.37,'USD'),(29,3,'Calidad y Pruebas de Software',339.40,'USD'),(30,4,'Aprendizaje Automático',406.37,'PEN'),(31,3,'Ética Profesional y Legislación TI',166.36,'PEN'),(32,4,'Compiladores y Lenguajes Formales',403.58,'EUR'),(33,3,'Sistemas de Información Empresarial',320.67,'PEN'),(34,4,'Base de Datos Avanzadas',210.59,'EUR'),(35,3,'Metodologías Ágiles',215.19,'EUR'),(36,4,'Internet de las Cosas (IoT)',393.25,'USD'),(37,3,'Taller de Tesis I',135.06,'USD');
/*!40000 ALTER TABLE `curso` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `detalle_grupo`
--

DROP TABLE IF EXISTS `detalle_grupo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detalle_grupo` (
  `grupo_id` bigint NOT NULL,
  `periodo` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `vacantes` int NOT NULL,
  `observaciones` varchar(500) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`grupo_id`),
  CONSTRAINT `fk_detalle_grupo` FOREIGN KEY (`grupo_id`) REFERENCES `grupo` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `chk_detalle_vacantes` CHECK ((`vacantes` > 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `detalle_grupo`
--

LOCK TABLES `detalle_grupo` WRITE;
/*!40000 ALTER TABLE `detalle_grupo` DISABLE KEYS */;
INSERT INTO `detalle_grupo` VALUES (4,'2026-III',30,'Grupo del turno noche'),(5,'2027-III',50,'Grupo VIRTUAL'),(15,'tests',50,'Grupo VIRTUAL'),(16,'2026-I',30,'Grupo presencial turno mañana'),(17,'2026-I',30,'Grupo presencial turno tarde'),(18,'2026-I',25,'Incluye prácticas en laboratorio de hardware'),(19,'2026-I',30,'Se requiere laptop con Linux o máquina virtual'),(20,'2026-I',28,'Grupo turno noche'),(21,'2026-I',25,'Prácticas con simulador Packet Tracer y equipos físicos'),(22,'2026-I',40,'Grupo teórico-práctico'),(23,'2026-II',35,'Continuación de Ingeniería de Software I'),(24,'2026-II',28,'Laboratorio de ciberseguridad asignado'),(25,'2026-II',32,'Enfoque práctico en Python'),(26,'2026-II',30,'Modalidad híbrida'),(27,'2026-II',30,'Laboratorio equipado con Android Studio'),(28,'2026-II',30,'Modalidad virtual síncrona'),(29,'2026-I',45,'Curso base de primer ciclo'),(30,'2026-I',40,'Uso de R y Python para análisis'),(31,'2026-I',45,'Tutorías incluidas los sábados'),(32,'2026-II',40,'Prerrequisito: Cálculo Diferencial e Integral'),(33,'2026-I',35,'Incluye sesiones de laboratorio'),(34,'2026-II',38,'Trabajo grupal basado en casos reales'),(35,'2026-II',30,'Laboratorio de Ciencia de Datos'),(36,'2026-I',25,'Taller de prototipado en Figma'),(37,'2026-II',30,'Desarrollo en Java y Go'),(38,'2026-II',35,'Modalidad semipresencial'),(39,'2026-III',30,'Nivel avanzado - Proyecto final integrador'),(40,'2026-II',28,'Prácticas con JUnit, Selenium y Postman'),(41,'2026-III',30,'Uso de Scikit-Learn y TensorFlow'),(42,'2026-II',32,'Administración en MySQL y MongoDB'),(43,'2026-I',35,'Simulación de Sprints en clase'),(44,'2026-III',22,'Kit de sensores proporcionado en laboratorio'),(45,'2026-III',20,'Pendiente de asignación de docente asesor'),(46,'string',1,'string');
/*!40000 ALTER TABLE `detalle_grupo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `grupo`
--

DROP TABLE IF EXISTS `grupo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `grupo` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `nombre` varchar(120) COLLATE utf8mb4_unicode_ci NOT NULL,
  `descripcion` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `docente_id` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `estado` tinyint(1) NOT NULL DEFAULT '1',
  `fecha_registro` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=47 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `grupo`
--

LOCK TABLES `grupo` WRITE;
/*!40000 ALTER TABLE `grupo` DISABLE KEYS */;
INSERT INTO `grupo` VALUES (1,'Matemáticas Avanzadas A','Grupo enfocado en cálculo integral y diferencial','64a2f1b2e4b0c8a123456789',1,'2026-11-12 08:09:33'),(2,'Programación Web I','Introducción a HTML, CSS, JavaScript y PHP','64a2f1b2e4b0c8a123456790',1,'2026-11-12 08:09:33'),(3,'Bases de Datos Relacionales','Diseño y normalización de bases de datos SQL','64a2f1b2e4b0c8a123456791',1,'2026-11-12 08:09:33'),(4,'Desarrollo de Interfaces','Grupo para probar transacciones con Spring Boot y MySQL',NULL,1,'2026-11-28 12:30:25'),(5,'Desarrollo de Interfaces 2','Grupo para I2','64a2f1b2e4b0c8a123456789',1,'2026-11-28 12:32:52'),(15,'Desarrollo de Interfaces 2','Grupo para I2','64a2f1b2e4b0c8a123456789',1,'2026-11-28 12:47:39'),(16,'Algoritmos y Estructuras - G1','Turno mañana - Sección A','64a2f1b2e4b0c8a123456789',1,'2026-12-01 09:00:00'),(17,'Algoritmos y Estructuras - G2','Turno tarde - Sección B','64a2f1b2e4b0c8a123456790',1,'2026-12-01 09:05:00'),(18,'Arquitectura de Computadoras - G1','Fundamentos de hardware y ensamblador','64a2f1b2e4b0c8a123456791',1,'2026-12-01 09:10:00'),(19,'Sistemas Operativos - G1','Administración de procesos y memoria en Linux','64a2f1b2e4b0c8a123456792',1,'2026-12-01 09:15:00'),(20,'Sistemas Operativos - G2','Sistemas operativos y virtualización','64a2f1b2e4b0c8a123456792',1,'2026-12-01 09:20:00'),(21,'Redes de Computadoras I - G1','Modelo OSI, TCP/IP y enrutamiento básico','64a2f1b2e4b0c8a123456793',1,'2026-12-01 09:25:00'),(22,'Ingeniería de Software I - G1','Levantamiento de requisitos y UML','64a2f1b2e4b0c8a123456794',1,'2026-12-01 09:30:00'),(23,'Ingeniería de Software II - G1','Arquitectura, patrones y despliegue continuo','64a2f1b2e4b0c8a123456794',1,'2026-12-01 09:35:00'),(24,'Seguridad Informática - G1','Criptografía y seguridad en aplicaciones web','64a2f1b2e4b0c8a123456795',1,'2026-12-01 09:40:00'),(25,'Inteligencia Artificial - G1','Búsqueda heurística y sistemas expertos','64a2f1b2e4b0c8a123456796',1,'2026-12-01 09:45:00'),(26,'Computación en la Nube - G1','Despliegue en AWS, Docker y Kubernetes','64a2f1b2e4b0c8a123456797',1,'2026-12-01 09:50:00'),(27,'Desarrollo Móvil - G1','Desarrollo nativo Android con Kotlin','64a2f1b2e4b0c8a123456798',1,'2026-12-01 09:55:00'),(28,'Desarrollo Móvil - G2','Desarrollo multiplataforma con Flutter','64a2f1b2e4b0c8a123456798',1,'2026-12-01 10:00:00'),(29,'Matemática Discreta - G1','Lógica proposicional, grafos y combinatoria','64a2f1b2e4b0c8a123456789',1,'2026-12-01 10:05:00'),(30,'Estadística y Probabilidades - G1','Inferencia estadística aplicada a datos','64a2f1b2e4b0c8a123456799',1,'2026-12-01 10:10:00'),(31,'Álgebra Lineal - G1','Matrices, espacios vectoriales y transformaciones','64a2f1b2e4b0c8a123456789',1,'2026-12-01 10:15:00'),(32,'Cálculo Vectorial - G1','Derivadas parciales e integrales múltiples','64a2f1b2e4b0c8a123456799',1,'2026-12-01 10:20:00'),(33,'Física para Informática - G1','Electromagnetismo y circuitos básicos','64a2f1b2e4b0c8a123456800',1,'2026-12-01 10:25:00'),(34,'Gestión de Proyectos TI - G1','PMBOK y planificación de proyectos tecnológicos','64a2f1b2e4b0c8a123456801',1,'2026-12-01 10:30:00'),(35,'Minería de Datos - G1','Extracción de patrones y ETL','64a2f1b2e4b0c8a123456796',1,'2026-12-01 10:35:00'),(36,'Interacción Humano-Computador - G1','Diseño UX/UI y accesibilidad web','64a2f1b2e4b0c8a123456802',1,'2026-12-01 10:40:00'),(37,'Programación Concurrente - G1','Hilos, sincronización y programación paralela','64a2f1b2e4b0c8a123456790',1,'2026-12-01 10:45:00'),(38,'Auditoría de Sistemas - G1','Control interno y normativas ISO 27001','64a2f1b2e4b0c8a123456795',1,'2026-12-01 10:50:00'),(39,'Arquitectura de Microservicios - G1','Spring Cloud, API Gateway y mensajería','64a2f1b2e4b0c8a123456797',1,'2026-12-01 10:55:00'),(40,'Calidad y Pruebas de Software - G1','Pruebas unitarias, integración y automatización','64a2f1b2e4b0c8a123456802',1,'2026-12-01 11:00:00'),(41,'Aprendizaje Automático - G1','Modelos supervisados y redes neuronales','64a2f1b2e4b0c8a123456796',1,'2026-12-01 11:05:00'),(42,'Base de Datos Avanzadas - G1','Optimización de consultas, índices y NoSQL','64a2f1b2e4b0c8a123456791',1,'2026-12-01 11:10:00'),(43,'Metodologías Ágiles - G1','Scrum, Kanban y gestión iterativa','64a2f1b2e4b0c8a123456801',1,'2026-12-01 11:15:00'),(44,'Internet de las Cosas - G1','Sensores, microcontroladores y protocolo MQTT','64a2f1b2e4b0c8a123456800',1,'2026-12-01 11:20:00'),(45,'Taller de Tesis I - G1','Elaboración del plan de investigación',NULL,0,'2026-12-01 11:25:00'),(46,'string','string','string',1,'2026-12-07 10:33:45');
/*!40000 ALTER TABLE `grupo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `grupo_salon`
--

DROP TABLE IF EXISTS `grupo_salon`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `grupo_salon` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `grupo_id` bigint NOT NULL,
  `salon_id` bigint NOT NULL,
  `fecha_inicio` date NOT NULL,
  `fecha_fin` date DEFAULT NULL,
  `estado` tinyint(1) NOT NULL DEFAULT '1',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uq_grupo_salon_periodo` (`grupo_id`,`salon_id`,`fecha_inicio`),
  KEY `ix_gs_salon` (`salon_id`),
  CONSTRAINT `fk_gs_grupo` FOREIGN KEY (`grupo_id`) REFERENCES `grupo` (`id`),
  CONSTRAINT `fk_gs_salon` FOREIGN KEY (`salon_id`) REFERENCES `salon` (`id`),
  CONSTRAINT `chk_gs_fechas` CHECK (((`fecha_fin` is null) or (`fecha_fin` >= `fecha_inicio`)))
) ENGINE=InnoDB AUTO_INCREMENT=34 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `grupo_salon`
--

LOCK TABLES `grupo_salon` WRITE;
/*!40000 ALTER TABLE `grupo_salon` DISABLE KEYS */;
INSERT INTO `grupo_salon` VALUES (1,1,2,'2026-03-01','2026-07-15',1),(2,2,1,'2026-03-01','2026-07-15',1),(3,3,3,'2026-03-01','2026-07-15',1),(4,16,4,'2026-03-01','2026-07-15',1),(5,17,5,'2026-03-01','2026-07-15',1),(6,18,10,'2026-03-01','2026-07-15',1),(7,19,4,'2026-03-01','2026-07-15',1),(8,20,5,'2026-03-01','2026-07-15',1),(9,21,11,'2026-03-01','2026-07-15',1),(10,22,6,'2026-03-01','2026-07-15',1),(11,23,7,'2026-08-01','2026-12-15',1),(12,24,17,'2026-08-01','2026-12-15',1),(13,25,15,'2026-08-01','2026-12-15',1),(14,26,23,'2026-08-01','2026-12-15',1),(15,27,16,'2026-08-01','2026-12-15',1),(16,28,28,'2026-08-01','2026-12-15',1),(17,29,13,'2026-03-01','2026-07-15',1),(18,30,30,'2026-03-01','2026-07-15',1),(19,31,14,'2026-03-01','2026-07-15',1),(20,32,8,'2026-08-01','2026-12-15',1),(21,33,18,'2026-03-01','2026-07-15',1),(22,34,19,'2026-08-01','2026-12-15',1),(23,35,30,'2026-08-01','2026-12-15',1),(24,36,27,'2026-03-01','2026-07-15',1),(25,37,29,'2026-08-01','2026-12-15',1),(26,38,24,'2026-08-01','2026-12-15',1),(27,39,23,'2027-01-10','2027-02-28',1),(28,40,25,'2026-08-01','2026-12-15',1),(29,41,15,'2027-01-10','2027-02-28',1),(30,42,33,'2026-08-01','2026-12-15',1),(31,43,20,'2026-03-01','2026-07-15',1),(32,44,22,'2027-01-10','2027-02-28',1),(33,45,31,'2027-01-10',NULL,0);
/*!40000 ALTER TABLE `grupo_salon` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `horario_grupo`
--

DROP TABLE IF EXISTS `horario_grupo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `horario_grupo` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `grupo_id` bigint NOT NULL,
  `dia_semana` varchar(15) COLLATE utf8mb4_unicode_ci NOT NULL,
  `hora_inicio` time NOT NULL,
  `hora_fin` time NOT NULL,
  PRIMARY KEY (`id`),
  KEY `ix_horario_grupo` (`grupo_id`),
  CONSTRAINT `fk_horario_grupo` FOREIGN KEY (`grupo_id`) REFERENCES `grupo` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `chk_horario_horas` CHECK ((`hora_fin` > `hora_inicio`))
) ENGINE=InnoDB AUTO_INCREMENT=31 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `horario_grupo`
--

LOCK TABLES `horario_grupo` WRITE;
/*!40000 ALTER TABLE `horario_grupo` DISABLE KEYS */;
INSERT INTO `horario_grupo` VALUES (1,1,'Lunes','08:00:00','10:00:00'),(2,1,'Miércoles','08:00:00','10:00:00'),(3,2,'Martes','10:00:00','12:00:00'),(4,2,'Jueves','10:00:00','12:00:00'),(5,3,'Viernes','14:00:00','17:00:00'),(6,16,'Lunes','08:00:00','10:30:00'),(7,17,'Lunes','14:00:00','16:30:00'),(8,18,'Martes','08:00:00','10:00:00'),(9,19,'Miércoles','10:00:00','13:00:00'),(10,20,'Jueves','18:00:00','21:00:00'),(11,21,'Viernes','08:00:00','11:00:00'),(12,22,'Lunes','10:30:00','12:30:00'),(13,23,'Martes','14:00:00','16:00:00'),(14,24,'Miércoles','15:00:00','18:00:00'),(15,25,'Jueves','09:00:00','12:00:00'),(16,26,'Viernes','16:00:00','19:00:00'),(17,27,'Sábado','08:00:00','12:00:00'),(18,28,'Sábado','14:00:00','18:00:00'),(19,29,'Lunes','11:00:00','13:00:00'),(20,30,'Martes','08:00:00','10:30:00'),(21,31,'Miércoles','08:00:00','10:00:00'),(22,32,'Jueves','10:00:00','12:30:00'),(23,33,'Viernes','11:00:00','13:00:00'),(24,34,'Lunes','18:00:00','20:30:00'),(25,35,'Martes','17:00:00','20:00:00'),(26,36,'Miércoles','14:00:00','16:30:00'),(27,37,'Jueves','14:00:00','17:00:00'),(28,38,'Viernes','18:30:00','21:00:00'),(29,39,'Sábado','09:00:00','13:00:00'),(30,41,'Sábado','14:00:00','18:00:00');
/*!40000 ALTER TABLE `horario_grupo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `salon`
--

DROP TABLE IF EXISTS `salon`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `salon` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `codigo` varchar(30) COLLATE utf8mb4_unicode_ci NOT NULL,
  `nombre` varchar(120) COLLATE utf8mb4_unicode_ci NOT NULL,
  `capacidad` int NOT NULL,
  `campus_id` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `estado` tinyint(1) NOT NULL DEFAULT '1',
  PRIMARY KEY (`id`),
  UNIQUE KEY `codigo` (`codigo`),
  CONSTRAINT `chk_salon_capacidad` CHECK ((`capacidad` > 0))
) ENGINE=InnoDB AUTO_INCREMENT=34 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `salon`
--

LOCK TABLES `salon` WRITE;
/*!40000 ALTER TABLE `salon` DISABLE KEYS */;
INSERT INTO `salon` VALUES (1,'SALON-101','Laboratorio de Cómputo 1',30,'64a2f1b2e4b0c8a987654321',1),(2,'SALON-102','Aula Magna A',50,'64a2f1b2e4b0c8a987654321',1),(3,'SALON-203','Laboratorio de Redes',25,'64a2f1b2e4b0c8a987654322',1),(4,'SALON-103','Laboratorio de Cómputo 2',30,'64a2f1b2e4b0c8a987654321',1),(5,'SALON-104','Laboratorio de Cómputo 3',28,'64a2f1b2e4b0c8a987654321',1),(6,'SALON-105','Aula Teórica 105',40,'64a2f1b2e4b0c8a987654321',1),(7,'SALON-106','Aula Teórica 106',40,'64a2f1b2e4b0c8a987654321',1),(8,'SALON-107','Aula Teórica 107',35,'64a2f1b2e4b0c8a987654321',1),(9,'SALON-108','Sala de Seminarios 1',20,'64a2f1b2e4b0c8a987654321',1),(10,'SALON-201','Laboratorio de Hardware',25,'64a2f1b2e4b0c8a987654322',1),(11,'SALON-202','Laboratorio de Telecomunicaciones',25,'64a2f1b2e4b0c8a987654322',1),(12,'SALON-204','Aula Magna B',60,'64a2f1b2e4b0c8a987654322',1),(13,'SALON-205','Aula Teórica 205',45,'64a2f1b2e4b0c8a987654322',1),(14,'SALON-206','Aula Teórica 206',45,'64a2f1b2e4b0c8a987654322',1),(15,'SALON-207','Laboratorio de Inteligencia Artificial',32,'64a2f1b2e4b0c8a987654322',1),(16,'SALON-301','Laboratorio de Desarrollo Móvil',30,'64a2f1b2e4b0c8a987654323',1),(17,'SALON-302','Laboratorio de Ciberseguridad',28,'64a2f1b2e4b0c8a987654323',1),(18,'SALON-303','Aula Teórica 303',38,'64a2f1b2e4b0c8a987654323',1),(19,'SALON-304','Aula Teórica 304',38,'64a2f1b2e4b0c8a987654323',1),(20,'SALON-305','Sala de Innovación',24,'64a2f1b2e4b0c8a987654323',1),(21,'SALON-306','Auditorio Principal',100,'64a2f1b2e4b0c8a987654323',1),(22,'SALON-401','Laboratorio de IoT y Robótica',22,'64a2f1b2e4b0c8a987654324',1),(23,'SALON-402','Laboratorio de Cloud Computing',30,'64a2f1b2e4b0c8a987654324',1),(24,'SALON-403','Aula Teórica 403',42,'64a2f1b2e4b0c8a987654324',1),(25,'SALON-404','Aula Teórica 404',42,'64a2f1b2e4b0c8a987654324',1),(26,'SALON-405','Sala de Conferencias Norte',55,'64a2f1b2e4b0c8a987654324',1),(27,'SALON-406','Laboratorio Multimedia',26,'64a2f1b2e4b0c8a987654324',1),(28,'SALON-501','Aula Híbrida 501',35,'64a2f1b2e4b0c8a987654325',1),(29,'SALON-502','Aula Híbrida 502',35,'64a2f1b2e4b0c8a987654325',1),(30,'SALON-503','Laboratorio de Ciencia de Datos',30,'64a2f1b2e4b0c8a987654325',1),(31,'SALON-504','Sala de Tutorías A',15,'64a2f1b2e4b0c8a987654325',1),(32,'SALON-505','Sala de Tutorías B',15,'64a2f1b2e4b0c8a987654325',0),(33,'SALON-506','Aula Teórica 506',40,'64a2f1b2e4b0c8a987654325',1);
/*!40000 ALTER TABLE `salon` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-07 22:27:27
