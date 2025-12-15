/*
SQLyog Community v13.1.7 (64 bit)
MySQL - 10.4.32-MariaDB : Database - 08122025_2023_0538
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`08122025_2023_0538` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */;

USE `08122025_2023_0538`;

/*Table structure for table `knjiga` */

DROP TABLE IF EXISTS `knjiga`;

CREATE TABLE `knjiga` (
  `knjigaID` bigint(20) NOT NULL AUTO_INCREMENT,
  `naziv` varchar(255) NOT NULL,
  `datum` date NOT NULL,
  `tiraz` bigint(20) NOT NULL,
  `autor` bigint(20) NOT NULL,
  PRIMARY KEY (`knjigaID`),
  UNIQUE KEY `naziv` (`naziv`),
  KEY `autor` (`autor`),
  CONSTRAINT `knjiga_ibfk_1` FOREIGN KEY (`autor`) REFERENCES `pisac` (`pisacID`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `knjiga` */

insert  into `knjiga`(`knjigaID`,`naziv`,`datum`,`tiraz`,`autor`) values 
(1,'Vlajkologija','2025-12-14',3000,1),
(2,'Misli','2025-07-09',1000,1),
(3,'Vlajkologija2','2023-06-01',1000,1),
(7,'Vlajkologija3','1999-08-01',3000,1),
(8,'Neka nova knjiga','2004-01-01',4000,2),
(9,'Druga knjiga','2004-03-03',300,2),
(10,'Trip','2000-03-03',3000,1);

/*Table structure for table `pisac` */

DROP TABLE IF EXISTS `pisac`;

CREATE TABLE `pisac` (
  `pisacID` bigint(20) NOT NULL AUTO_INCREMENT,
  `email` varchar(255) NOT NULL,
  `korisnicka_sifra` varchar(50) NOT NULL,
  PRIMARY KEY (`pisacID`),
  UNIQUE KEY `email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `pisac` */

insert  into `pisac`(`pisacID`,`email`,`korisnicka_sifra`) values 
(1,'vc@fon.rs','Vlada123'),
(2,'t@t','t1');

/*Table structure for table `recenzija` */

DROP TABLE IF EXISTS `recenzija`;

CREATE TABLE `recenzija` (
  `recenzijaID` bigint(20) NOT NULL AUTO_INCREMENT,
  `ocena` tinyint(2) NOT NULL,
  `komentar` varchar(255) NOT NULL,
  `autor` bigint(20) NOT NULL,
  `knjiga` bigint(20) NOT NULL,
  PRIMARY KEY (`recenzijaID`),
  UNIQUE KEY `autor` (`autor`),
  KEY `knjiga` (`knjiga`),
  CONSTRAINT `recenzija_ibfk_1` FOREIGN KEY (`autor`) REFERENCES `pisac` (`pisacID`),
  CONSTRAINT `recenzija_ibfk_2` FOREIGN KEY (`knjiga`) REFERENCES `knjiga` (`knjigaID`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `recenzija` */

insert  into `recenzija`(`recenzijaID`,`ocena`,`komentar`,`autor`,`knjiga`) values 
(2,7,'Vrlo dobra.',2,1);

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
