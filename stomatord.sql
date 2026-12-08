/*
SQLyog Community v13.3.0 (64 bit)
MySQL - 10.4.32-MariaDB : Database - stomatoloska_ord
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`stomatoloska_ord` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */;

USE `stomatoloska_ord`;

/*Table structure for table `pacijent` */

DROP TABLE IF EXISTS `pacijent`;

CREATE TABLE `pacijent` (
  `idPacijent` int(10) NOT NULL AUTO_INCREMENT,
  `ime` varchar(20) NOT NULL,
  `prezime` varchar(20) NOT NULL,
  `brTel` varchar(20) NOT NULL,
  `idTipPacijenta` int(10) DEFAULT NULL,
  PRIMARY KEY (`idPacijent`),
  KEY `idTipPacijenta` (`idTipPacijenta`),
  CONSTRAINT `pacijent_ibfk_1` FOREIGN KEY (`idTipPacijenta`) REFERENCES `tippacijenta` (`idTipPacijenta`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `pacijent` */

insert  into `pacijent`(`idPacijent`,`ime`,`prezime`,`brTel`,`idTipPacijenta`) values 
(1,'Marko','Jevtic','0659623091',1),
(2,'Mitar','Bjelic','0667825162',3),
(3,'Jelena','Rogan','06544261762',5),
(4,'Milica','Rajic','06652719372',6),
(6,'Lela','Kojic','0657162524',1);

/*Table structure for table `racun` */

DROP TABLE IF EXISTS `racun`;

CREATE TABLE `racun` (
  `idRacun` int(10) NOT NULL AUTO_INCREMENT,
  `datumIzdavanja` date NOT NULL,
  `ukupnaCijena` double NOT NULL,
  `idStomatolog` int(10) DEFAULT NULL,
  `idPacijent` int(10) DEFAULT NULL,
  PRIMARY KEY (`idRacun`),
  KEY `idStomatolog` (`idStomatolog`),
  KEY `idPacijent` (`idPacijent`),
  CONSTRAINT `racun_ibfk_1` FOREIGN KEY (`idStomatolog`) REFERENCES `stomatolog` (`idStomatolog`),
  CONSTRAINT `racun_ibfk_2` FOREIGN KEY (`idPacijent`) REFERENCES `pacijent` (`idPacijent`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `racun` */

insert  into `racun`(`idRacun`,`datumIzdavanja`,`ukupnaCijena`,`idStomatolog`,`idPacijent`) values 
(1,'2025-10-07',8000,1,1),
(2,'2025-10-07',15000,1,3),
(3,'2025-10-07',10500,4,2),
(4,'2025-10-07',20000,4,6),
(5,'2025-10-07',23000,2,4),
(6,'2025-10-08',3500,1,4),
(7,'2025-10-09',32000,1,2),
(8,'2025-10-09',4000,5,3);

/*Table structure for table `specijalizacija` */

DROP TABLE IF EXISTS `specijalizacija`;

CREATE TABLE `specijalizacija` (
  `idSpecijalizacija` int(10) NOT NULL AUTO_INCREMENT,
  `naziv` varchar(40) NOT NULL,
  PRIMARY KEY (`idSpecijalizacija`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `specijalizacija` */

insert  into `specijalizacija`(`idSpecijalizacija`,`naziv`) values 
(2,'oralna hirurgija'),
(3,'protetika'),
(4,'endodoncija'),
(5,'implantologija'),
(6,'maksilofacijalna hirurgija'),
(8,'estetska stomatologija');

/*Table structure for table `stavkaracuna` */

DROP TABLE IF EXISTS `stavkaracuna`;

CREATE TABLE `stavkaracuna` (
  `idRacun` int(10) NOT NULL,
  `rb` int(10) NOT NULL,
  `idVrstaUsluge` int(10) DEFAULT NULL,
  `kolicina` int(5) DEFAULT NULL,
  `iznos` double NOT NULL,
  `cijena` double DEFAULT NULL,
  `napomena` varchar(200) DEFAULT NULL,
  PRIMARY KEY (`idRacun`,`rb`),
  KEY `idVrstaUsluge` (`idVrstaUsluge`),
  CONSTRAINT `stavkaracuna_ibfk_1` FOREIGN KEY (`idRacun`) REFERENCES `racun` (`idRacun`),
  CONSTRAINT `stavkaracuna_ibfk_2` FOREIGN KEY (`idVrstaUsluge`) REFERENCES `vrstausluge` (`idVrstaUsluge`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `stavkaracuna` */

insert  into `stavkaracuna`(`idRacun`,`rb`,`idVrstaUsluge`,`kolicina`,`iznos`,`cijena`,`napomena`) values 
(1,1,3,1,8000,8000,''),
(2,1,7,1,7000,7000,''),
(2,2,4,2,8000,4000,'gornja vilica, petica i sestica'),
(3,1,5,1,3500,3500,''),
(3,2,7,1,7000,7000,''),
(4,1,6,1,16000,16000,''),
(4,2,4,1,4000,4000,'donja vilica, petica'),
(5,1,6,1,16000,16000,''),
(5,2,7,1,7000,7000,''),
(6,1,5,1,3500,3500,''),
(7,1,6,2,32000,16000,''),
(8,1,4,1,4000,4000,'');

/*Table structure for table `stomatolog` */

DROP TABLE IF EXISTS `stomatolog`;

CREATE TABLE `stomatolog` (
  `idStomatolog` int(10) NOT NULL AUTO_INCREMENT,
  `ime` varchar(20) NOT NULL,
  `prezime` varchar(20) NOT NULL,
  `brTel` varchar(20) NOT NULL,
  `username` varchar(20) NOT NULL,
  `password` varchar(20) NOT NULL,
  PRIMARY KEY (`idStomatolog`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `stomatolog` */

insert  into `stomatolog`(`idStomatolog`,`ime`,`prezime`,`brTel`,`username`,`password`) values 
(1,'Marija','Stanic','0654179300','marijas','marija123'),
(2,'zoran','kukic','0651975552','zorank','zoran123'),
(4,'sonja','petrovic','0668759264','sonjap','sonja123'),
(5,'vladimir','tosic','0661885297','vladimirt','vladimir123');

/*Table structure for table `tippacijenta` */

DROP TABLE IF EXISTS `tippacijenta`;

CREATE TABLE `tippacijenta` (
  `idTipPacijenta` int(10) NOT NULL AUTO_INCREMENT,
  `nazivKategorije` varchar(40) NOT NULL,
  PRIMARY KEY (`idTipPacijenta`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `tippacijenta` */

insert  into `tippacijenta`(`idTipPacijenta`,`nazivKategorije`) values 
(1,'student'),
(2,'dijete'),
(3,'penzioner'),
(4,'porodični pacijent'),
(5,'odrasla osoba'),
(6,'terapijski pacijent');

/*Table structure for table `veza` */

DROP TABLE IF EXISTS `veza`;

CREATE TABLE `veza` (
  `idStomatolog` int(10) NOT NULL,
  `idSpecijalizacija` int(10) NOT NULL,
  `datumSticanja` date NOT NULL,
  `nadlijeznoTijelo` varchar(20) NOT NULL,
  PRIMARY KEY (`idStomatolog`,`idSpecijalizacija`),
  KEY `idSpecijalizacija` (`idSpecijalizacija`),
  CONSTRAINT `veza_ibfk_1` FOREIGN KEY (`idStomatolog`) REFERENCES `stomatolog` (`idStomatolog`),
  CONSTRAINT `veza_ibfk_2` FOREIGN KEY (`idSpecijalizacija`) REFERENCES `specijalizacija` (`idSpecijalizacija`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `veza` */

/*Table structure for table `vrstausluge` */

DROP TABLE IF EXISTS `vrstausluge`;

CREATE TABLE `vrstausluge` (
  `idVrstaUsluge` int(10) NOT NULL AUTO_INCREMENT,
  `naziv` varchar(40) NOT NULL,
  `opis` varchar(200) NOT NULL,
  `cijena` double NOT NULL,
  PRIMARY KEY (`idVrstaUsluge`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `vrstausluge` */

insert  into `vrstausluge`(`idVrstaUsluge`,`naziv`,`opis`,`cijena`) values 
(3,'vađenje umnjaka','hirurško vađenje umnjaka; operacija u lokal. anesteziji',8000),
(4,'plombiranje zuba','uklanjanje karijesa i popravka zuba estetskom kompozitnom plombom',4000),
(5,'čišćenje kamenca','uklanjanje zubnog kamenca i poliranje zuba ultrazvučnim talasima',3500),
(6,'izrada keramičke krunice','rekonstrukcija oštećenog zuba pomoću keramičke krunice',16000),
(7,'izbjeljivanje zuba','izbjeljivanje zuba hemijskim gelom uz upotrebu lampe',7000);

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
