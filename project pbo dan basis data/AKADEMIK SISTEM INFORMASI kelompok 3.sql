/*
SQLyog Community v13.3.0 (64 bit)
MySQL - 10.4.32-MariaDB : Database - project
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`project` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */;

USE `project`;

/*Table structure for table `absensi` */

DROP TABLE IF EXISTS `absensi`;

CREATE TABLE `absensi` (
  `ID` int(11) NOT NULL AUTO_INCREMENT,
  `id_dosen` int(11) NOT NULL,
  `id_mahasiswa` int(11) NOT NULL,
  `id_mk` int(11) NOT NULL,
  `status` varchar(50) NOT NULL,
  `tanggal_absensi` date NOT NULL,
  PRIMARY KEY (`ID`),
  UNIQUE KEY `id_dosen` (`id_dosen`,`id_mahasiswa`,`id_mk`,`tanggal_absensi`),
  KEY `id_mahasiswa` (`id_mahasiswa`),
  KEY `id_mk` (`id_mk`),
  CONSTRAINT `absensi_ibfk_1` FOREIGN KEY (`id_dosen`) REFERENCES `dosen` (`ID`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `absensi_ibfk_2` FOREIGN KEY (`id_mahasiswa`) REFERENCES `mahasiswa` (`ID`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `absensi_ibfk_3` FOREIGN KEY (`id_mk`) REFERENCES `mata_kuliah` (`ID`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `absensi` */

insert  into `absensi`(`ID`,`id_dosen`,`id_mahasiswa`,`id_mk`,`status`,`tanggal_absensi`) values 
(1,1,1,1,'Hadir','2024-05-20'),
(2,1,2,1,'Hadir','2024-05-20'),
(3,2,1,2,'Hadir','2024-05-21'),
(4,1,3,3,'Hadir','2024-05-22'),
(5,6,6,5,'Hadir','2025-07-10'),
(6,5,3,2,'Hadir','2025-07-10'),
(7,4,5,5,'Hadir','2025-07-10'),
(8,4,2,3,'Hadir','2025-07-10'),
(9,4,3,5,'Hadir','2025-07-10'),
(10,3,4,3,'Hadir','2025-07-10'),
(11,1,1,1,'hadir','2025-07-10'),
(12,2,3,1,'hadir','2025-07-11');

/*Table structure for table `dosen` */

DROP TABLE IF EXISTS `dosen`;

CREATE TABLE `dosen` (
  `ID` int(11) NOT NULL AUTO_INCREMENT,
  `nama` varchar(100) NOT NULL,
  `NIDN` varchar(20) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `no_HP` varchar(15) DEFAULT NULL,
  PRIMARY KEY (`ID`),
  UNIQUE KEY `NIDN` (`NIDN`),
  UNIQUE KEY `email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `dosen` */

insert  into `dosen`(`ID`,`nama`,`NIDN`,`email`,`no_HP`) values 
(1,'Dr. Budi Santoso','0011223344','budi.santoso@kampus.ac.id','081234567890'),
(2,'Prof. Siti Aminah','0055667788','siti.aminah@kampus.ac.id','0850987654321'),
(3,'Prof. Enola holmes','0077889900','holmes.enola@kampus.ac.id','0812345678646'),
(4,'Dr. Nicola Tesla','0099345678','listik.tesla@kampus.ac.id','0897965434553'),
(5,'Cleoparta M.T','0078754221','ratu.mesir@kampus.ac.id','08666999123911'),
(6,'Prof. Timoty Ronald','0088899961','crytop.suskes@kampus.ac.id','08776654354356'),
(7,'Prof. Doel','0056433321','Abang.doel@kampus.ac.id','08954331135762'),
(8,'Dr. Uni','0097543267','Padang.ori@kampus.ac.id','08965417663110'),
(9,'Prof. dzaki','0096571174','satria.kw@kampus.ac.id','08745221493103'),
(10,'Prof. Michiko','0098721522','Jepang.kw@kampis.ac.id','08912667211233');

/*Table structure for table `jadwal` */

DROP TABLE IF EXISTS `jadwal`;

CREATE TABLE `jadwal` (
  `ID` int(11) NOT NULL AUTO_INCREMENT,
  `id_mk` int(11) NOT NULL,
  `id_semester` int(11) NOT NULL,
  `id_dosen` int(11) NOT NULL,
  `hari` varchar(20) NOT NULL,
  `jam_mulai` time NOT NULL,
  `jam_selesai` time NOT NULL,
  PRIMARY KEY (`ID`),
  KEY `id_mk` (`id_mk`),
  KEY `id_semester` (`id_semester`),
  KEY `id_dosen` (`id_dosen`),
  CONSTRAINT `jadwal_ibfk_1` FOREIGN KEY (`id_mk`) REFERENCES `mata_kuliah` (`ID`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `jadwal_ibfk_2` FOREIGN KEY (`id_semester`) REFERENCES `semester` (`ID`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `jadwal_ibfk_3` FOREIGN KEY (`id_dosen`) REFERENCES `dosen` (`ID`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `jadwal` */

insert  into `jadwal`(`ID`,`id_mk`,`id_semester`,`id_dosen`,`hari`,`jam_mulai`,`jam_selesai`) values 
(1,1,1,1,'MONDAY','08:00:00','10:00:00'),
(2,2,1,2,'TUESDAY','10:00:00','13:00:00'),
(3,3,2,1,'WEDNESDAY','14:00:00','16:00:00'),
(4,3,4,8,'FRIDAY','08:00:00','10:00:00'),
(5,5,4,1,'MONDAY','10:00:00','12:00:00'),
(6,1,2,10,'TUESDAY','08:00:00','10:00:00'),
(7,2,3,5,'FRIDAY','10:00:00','12:00:00'),
(8,3,4,4,'WEDNESDAY','12:00:00','14:00:00'),
(9,4,4,5,'THURSDAY','08:00:00','10:00:00'),
(10,2,4,7,'THURSDAY','10:00:00','12:00:00');

/*Table structure for table `kelas` */

DROP TABLE IF EXISTS `kelas`;

CREATE TABLE `kelas` (
  `ID` int(11) NOT NULL AUTO_INCREMENT,
  `kelas` varchar(50) NOT NULL,
  PRIMARY KEY (`ID`),
  UNIQUE KEY `kelas` (`kelas`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `kelas` */

insert  into `kelas`(`ID`,`kelas`) values 
(4,'12.4A'),
(5,'12.4B'),
(7,'13.5A'),
(8,'13.5B'),
(1,'IF-A'),
(2,'IF-B'),
(3,'SI-A'),
(6,'SI-B'),
(9,'STI-A'),
(10,'STI-B');

/*Table structure for table `mahasiswa` */

DROP TABLE IF EXISTS `mahasiswa`;

CREATE TABLE `mahasiswa` (
  `ID` int(11) NOT NULL AUTO_INCREMENT,
  `id_kelas` int(11) DEFAULT NULL,
  `id_prodi` int(11) DEFAULT NULL,
  `id_semester` int(11) DEFAULT NULL,
  `nim` varchar(20) NOT NULL,
  `no_HP` varchar(15) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `nama` varchar(100) NOT NULL,
  PRIMARY KEY (`ID`),
  UNIQUE KEY `nim` (`nim`),
  UNIQUE KEY `email` (`email`),
  KEY `id_kelas` (`id_kelas`),
  KEY `id_prodi` (`id_prodi`),
  KEY `id_semester` (`id_semester`),
  CONSTRAINT `mahasiswa_ibfk_1` FOREIGN KEY (`id_kelas`) REFERENCES `kelas` (`ID`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `mahasiswa_ibfk_2` FOREIGN KEY (`id_prodi`) REFERENCES `prodi` (`ID`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `mahasiswa_ibfk_3` FOREIGN KEY (`id_semester`) REFERENCES `semester` (`ID`) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `mahasiswa` */

insert  into `mahasiswa`(`ID`,`id_kelas`,`id_prodi`,`id_semester`,`nim`,`no_HP`,`email`,`nama`) values 
(1,1,1,1,'2024001','081211223344','mahasiswa1@kampus.ac.id','Andi Nugroho'),
(2,1,1,1,'2024002','081255667788','mahasiswa2@kampus.ac.id','Budi Santoso'),
(3,4,1,2,'2024003','081377778888','mahasiswa3@kampus.ac.id','Citra Dewi'),
(4,1,1,2,'2024009','089654332324','mahasiswa4@kampus.ac.id','Cecep toto'),
(5,3,2,3,'2024004','087687554432','mahasiswa5@kampus.ac.id','yanto dules'),
(6,4,2,3,'2004005','086543395321','mahasiswa6@kampus.ac.id','mega wat'),
(7,2,2,3,'2004006','086895432211','mahasiswa&@kampus.ac.ic','joko wat'),
(8,9,3,4,'2007001','085461786387','mahasiswa7@kampus.ac.id','parut met'),
(9,9,3,4,'2007002','086492371622','mahasiswa8@kampus.ac.id','joko tingkir'),
(10,10,3,3,'2006001','089437475156','mahasiswa9@kampus.ac.id','menem acoy');

/*Table structure for table `mahasiswa_ambil_matkul` */

DROP TABLE IF EXISTS `mahasiswa_ambil_matkul`;

CREATE TABLE `mahasiswa_ambil_matkul` (
  `ID` int(11) NOT NULL AUTO_INCREMENT,
  `id_mahasiswa` int(11) NOT NULL,
  `id_mk` int(11) NOT NULL,
  `id_semester` int(11) NOT NULL,
  PRIMARY KEY (`ID`),
  UNIQUE KEY `id_mahasiswa` (`id_mahasiswa`,`id_mk`,`id_semester`),
  KEY `id_mk` (`id_mk`),
  KEY `id_semester` (`id_semester`),
  CONSTRAINT `mahasiswa_ambil_matkul_ibfk_1` FOREIGN KEY (`id_mahasiswa`) REFERENCES `mahasiswa` (`ID`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `mahasiswa_ambil_matkul_ibfk_2` FOREIGN KEY (`id_mk`) REFERENCES `mata_kuliah` (`ID`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `mahasiswa_ambil_matkul_ibfk_3` FOREIGN KEY (`id_semester`) REFERENCES `semester` (`ID`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `mahasiswa_ambil_matkul` */

insert  into `mahasiswa_ambil_matkul`(`ID`,`id_mahasiswa`,`id_mk`,`id_semester`) values 
(1,1,1,1),
(2,1,2,1),
(3,2,1,1),
(4,3,3,2),
(5,4,4,4),
(7,5,2,1),
(9,6,2,4),
(6,7,5,4),
(10,9,5,4),
(8,10,4,4);

/*Table structure for table `mata_kuliah` */

DROP TABLE IF EXISTS `mata_kuliah`;

CREATE TABLE `mata_kuliah` (
  `ID` int(11) NOT NULL AUTO_INCREMENT,
  `matkul` varchar(100) NOT NULL,
  `sks` int(11) NOT NULL,
  PRIMARY KEY (`ID`),
  UNIQUE KEY `matkul` (`matkul`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `mata_kuliah` */

insert  into `mata_kuliah`(`ID`,`matkul`,`sks`) values 
(1,'Basis Data',3),
(2,'Pemrograman Berorientasi Objek',4),
(3,'Algoritma dan Struktur Data',3),
(4,'Cyber Security',4),
(5,'Analisis dan Perancangan Sistem',3),
(6,'UI/UX',3),
(7,'Frontend DEV',4),
(8,'Backend DEV',3),
(9,'PSIKOLOGI SISTEM',3),
(10,'Sastra Sistem',2);

/*Table structure for table `nilai` */

DROP TABLE IF EXISTS `nilai`;

CREATE TABLE `nilai` (
  `ID` int(11) NOT NULL AUTO_INCREMENT,
  `id_mk` int(11) NOT NULL,
  `id_mahasiswa` int(11) NOT NULL,
  `id_semester` int(11) NOT NULL,
  `nilai_abjad` char(2) DEFAULT NULL,
  `nilai_angka` decimal(5,2) DEFAULT NULL,
  PRIMARY KEY (`ID`),
  UNIQUE KEY `id_mk` (`id_mk`,`id_mahasiswa`,`id_semester`),
  KEY `id_mahasiswa` (`id_mahasiswa`),
  KEY `id_semester` (`id_semester`),
  CONSTRAINT `nilai_ibfk_1` FOREIGN KEY (`id_mk`) REFERENCES `mata_kuliah` (`ID`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `nilai_ibfk_2` FOREIGN KEY (`id_mahasiswa`) REFERENCES `mahasiswa` (`ID`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `nilai_ibfk_3` FOREIGN KEY (`id_semester`) REFERENCES `semester` (`ID`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `nilai` */

insert  into `nilai`(`ID`,`id_mk`,`id_mahasiswa`,`id_semester`,`nilai_abjad`,`nilai_angka`) values 
(1,1,1,1,'A',4.00),
(2,2,1,1,'B+',3.50),
(3,1,2,1,'B',3.00),
(4,3,3,2,'A-',3.75),
(5,10,10,4,'A-',3.88),
(6,7,8,2,'A',4.00),
(7,9,6,2,'A-',3.88),
(8,8,8,4,'B',3.00),
(9,8,7,2,'A',4.00),
(10,8,8,3,'B+',3.50);

/*Table structure for table `prodi` */

DROP TABLE IF EXISTS `prodi`;

CREATE TABLE `prodi` (
  `ID` int(11) NOT NULL AUTO_INCREMENT,
  `nama_prodi` varchar(100) NOT NULL,
  PRIMARY KEY (`ID`),
  UNIQUE KEY `nama_prodi` (`nama_prodi`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `prodi` */

insert  into `prodi`(`ID`,`nama_prodi`) values 
(7,'Desain Komunikasi Visual'),
(8,'Desain Produksi'),
(5,'Ilmu Komputer'),
(6,'Sains Data'),
(3,'Sistem dan Teknologi Informasi'),
(2,'Sistem Informasi'),
(9,'Tata Artistik'),
(10,'Teknik Audio'),
(1,'Teknik Informatika'),
(4,'Teknik Komputer');

/*Table structure for table `semester` */

DROP TABLE IF EXISTS `semester`;

CREATE TABLE `semester` (
  `ID` int(11) NOT NULL AUTO_INCREMENT,
  `semester` varchar(50) NOT NULL,
  PRIMARY KEY (`ID`),
  UNIQUE KEY `semester` (`semester`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `semester` */

insert  into `semester`(`ID`,`semester`) values 
(6,'Ganji 2026/2027'),
(1,'Ganjil 2024/2025'),
(3,'Ganjil 2025/2026'),
(8,'Ganjil 2027/2028'),
(9,'Ganjil 2028/2029'),
(2,'Genap 2024/2025'),
(4,'Genap 2025/2026'),
(5,'Genap 2026/2027'),
(7,'Genap 2027/2028'),
(10,'Genap 2028/2029');

/*Table structure for table `semester_matkul` */

DROP TABLE IF EXISTS `semester_matkul`;

CREATE TABLE `semester_matkul` (
  `ID` int(11) NOT NULL AUTO_INCREMENT,
  `id_mk` int(11) NOT NULL,
  `id_semester` int(11) NOT NULL,
  PRIMARY KEY (`ID`),
  UNIQUE KEY `id_mk` (`id_mk`,`id_semester`),
  KEY `id_semester` (`id_semester`),
  CONSTRAINT `semester_matkul_ibfk_1` FOREIGN KEY (`id_mk`) REFERENCES `mata_kuliah` (`ID`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `semester_matkul_ibfk_2` FOREIGN KEY (`id_semester`) REFERENCES `semester` (`ID`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `semester_matkul` */

insert  into `semester_matkul`(`ID`,`id_mk`,`id_semester`) values 
(1,1,1),
(4,1,3),
(2,2,1),
(5,3,4),
(3,4,2),
(9,4,8),
(10,5,8),
(8,6,2),
(7,8,4),
(6,10,3);

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
