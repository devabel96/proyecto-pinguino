-- MySQL dump 10.13  Distrib 8.0.45, for Win64 (x86_64)
--
-- Host: localhost    Database: gastos_personales
-- ------------------------------------------------------
-- Server version	8.4.8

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
-- Table structure for table `categoria`
--

DROP TABLE IF EXISTS `categoria`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `categoria` (
  `id_categoria` bigint NOT NULL AUTO_INCREMENT,
  `es_personalizada` tinyint(1) NOT NULL DEFAULT '0',
  `nombre` varchar(255) DEFAULT NULL,
  `id_usuario` bigint DEFAULT NULL,
  PRIMARY KEY (`id_categoria`),
  KEY `FKq08txtkyvu0fj9mcrltim01oy` (`id_usuario`),
  CONSTRAINT `FKq08txtkyvu0fj9mcrltim01oy` FOREIGN KEY (`id_usuario`) REFERENCES `usuario` (`id_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=20 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `categoria`
--

LOCK TABLES `categoria` WRITE;
/*!40000 ALTER TABLE `categoria` DISABLE KEYS */;
INSERT INTO `categoria` VALUES (5,0,'Vivienda',NULL),(6,0,'Transporte',NULL),(7,0,'Alimentación',NULL),(8,0,'Ocio',NULL),(9,0,'Suscripciones',NULL),(10,1,'Salud',8),(11,1,'Universidad',8),(12,1,'Lectura',8),(13,1,'Video Juegos',8),(14,1,'Burako',10),(15,1,'Futbol',8),(16,1,'Video Juegos',21),(17,1,'Juegos',20),(18,1,'Cocina',14),(19,1,'Salud',8);
/*!40000 ALTER TABLE `categoria` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `gasto`
--

DROP TABLE IF EXISTS `gasto`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `gasto` (
  `id_gasto` bigint NOT NULL AUTO_INCREMENT,
  `descripcion` varchar(255) DEFAULT NULL,
  `fecha` datetime(6) DEFAULT NULL,
  `monto` double DEFAULT NULL,
  `id_categoria` bigint DEFAULT NULL,
  `id_usuario` bigint DEFAULT NULL,
  PRIMARY KEY (`id_gasto`),
  KEY `FKlxqxttxtelqep3htknhtj6wm0` (`id_categoria`),
  KEY `FKak9e83ejjwpfwh70x0dy9tuve` (`id_usuario`),
  CONSTRAINT `FKak9e83ejjwpfwh70x0dy9tuve` FOREIGN KEY (`id_usuario`) REFERENCES `usuario` (`id_usuario`),
  CONSTRAINT `FKlxqxttxtelqep3htknhtj6wm0` FOREIGN KEY (`id_categoria`) REFERENCES `categoria` (`id_categoria`)
) ENGINE=InnoDB AUTO_INCREMENT=75 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `gasto`
--

LOCK TABLES `gasto` WRITE;
/*!40000 ALTER TABLE `gasto` DISABLE KEYS */;
INSERT INTO `gasto` VALUES (18,'netflix','2026-04-05 19:28:10.000000',12,9,8),(29,'HBO','2026-04-06 09:04:11.000000',9.99,9,8),(30,'PSN essential','2026-04-06 09:08:09.000000',9.99,9,8),(31,'cinesa','2026-04-06 09:09:37.000000',12,8,8),(32,'bono','2026-04-06 09:13:15.000000',32.99,6,8),(34,'papa jons','2026-04-06 09:17:12.000000',5,7,8),(35,'Disney+','2026-04-06 09:18:54.000000',15,9,8),(38,'mercadona','2026-04-06 09:53:22.000000',22,7,8),(41,'Mercadona','2026-04-06 12:56:27.000000',22,7,8),(47,'mercadona','2026-04-06 12:57:53.000000',51,7,8),(50,'renfe','2026-04-06 11:56:41.000000',20,6,8),(57,'Dildo','2022-12-20 14:34:57.000000',20,14,10),(58,'HBO','2026-11-08 14:35:29.000000',22,9,10),(60,'Frutas','2026-04-11 13:38:03.000000',19.52,7,10),(61,'Abono','2026-04-11 13:38:41.000000',43.6,6,10),(62,'Vaselina','2026-04-11 13:39:31.000000',5,14,10),(63,'Alquileeer2º','2026-04-11 13:40:57.000000',300,5,10),(64,'Alquiler','2026-04-11 14:15:00.000000',500,5,8),(65,'Uber One','2026-04-10 14:17:12.000000',5,6,8),(66,'Alquiler','2026-04-04 14:25:32.000000',100,5,21),(70,'fc 27','2026-04-10 14:36:15.000000',80,17,20),(72,'Mercadona','2026-04-10 14:50:56.000000',15,7,14),(74,'Xmadrid','2026-04-11 14:53:43.000000',20,5,10);
/*!40000 ALTER TABLE `gasto` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuario`
--

DROP TABLE IF EXISTS `usuario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuario` (
  `id_usuario` bigint NOT NULL AUTO_INCREMENT,
  `email` varchar(255) DEFAULT NULL,
  `fecha_registro` datetime(6) DEFAULT NULL,
  `nombre` varchar(255) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario`
--

LOCK TABLES `usuario` WRITE;
/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` VALUES (8,'abel@test.com',NULL,'Abel','$2a$10$VUJa05iPlb4BHGBlG9i5V.COo1rRSCtHAPqVgDy2NYYUfums4RyES'),(9,'inomarvasquez18@.com',NULL,'Inomar','$2a$10$YhhxP6O1aPHrZibNBjhiauyU5Q1Y3vmgNtb3xR.oMVN33SJLOySBi'),(10,'vasquezinomar@gmail.com',NULL,'Inono','$2a$10$S4ZD7XeODRRKKQLYBKR2.OkKqS2dy4UspJ7bzMSWPgGmuMf4AXDX.'),(11,'erick@test.com',NULL,'erick','$2a$10$/4FcaPXSw.Ew/7fKflw3ZeoMOZ1E813qIC2bwPG1jW/Hy4ErdgCq.'),(12,'123',NULL,'pablo@test.com','$2a$10$isQF3bNDENb9f7tQ82dtr.HOId2R64hXdN/hB2SvZq0nTYevcS.6.'),(13,'pablo@test.com',NULL,'pablo','$2a$10$p0ffUx.DiOSc8cgwxP9GGuy9MQdte80AvMJ9rYfypEQABApB6kI0y'),(14,'guillermo@test.com',NULL,'guillermo','$2a$10$jHyZnplqeS20viNC2zLO7.pIZ84Q1K2ybpbcsZ0oYxAyTr44/Tz5G'),(15,'cris@test.com',NULL,'cristina','$2a$10$.84SHPIigKCUZCZaO8/RleGfMAnoQg4gfh0gtAofDNHJg5tJ9l662'),(16,'sam@test.com',NULL,'Samuel','$2a$10$JIz5aSdLa2ZM/kYjscXNAOaRxZe5crAiXjXAskhJVQUqBcoZV6Jmy'),(17,'alber@test.com',NULL,'Alberto','$2a$10$VhTaCSIg93SNwDhb54iR0.J5xx/G85GCdvqrwrZBAwNwuqlkzU1za'),(18,'jean@test.com',NULL,'jean','$2a$10$pgHfG1v2tF4A/9hVnBG8GuBbpgw76EnUBH.YKN8TssPjqSHrWhw2W'),(19,'henar@test.com',NULL,'Henar','$2a$10$vgMCE5hQIQAP7vphM8Z6OuSYxw/c1rfrXM/EShk7Cb17w7yMBaKLe'),(20,'manu@test.com',NULL,'Manuel','$2a$10$APd/qa.oAA8k9gpQmkRI4u/XGa57BOkXrFdfAqRyDlUBgTZAwWG7a'),(21,'dani@test.com',NULL,'Daniel','$2a$10$VbqTXW3ytWlVmydSvRAY..8KeIMnZc6tcyzWHK3bZeX6lXh4hpqjm'),(22,'andre@test.com',NULL,'Andrea','$2a$10$WOsW/qUPeDpr3TDaaThoiOhcfxk5fjwilf92Dmn3iMtJAUdtQpZVm'),(23,'vasquezinomar.com',NULL,'Caleo','$2a$10$H6g.7Uhvv.5eocDhkwTB9e/.zJcMN4C.Sowc6ILnhtuyMtp8yzO4W');
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-04-14  9:40:54
