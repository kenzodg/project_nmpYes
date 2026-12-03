-- Jalankan file ini langsung (tidak perlu membuat atau memilih database dulu).
-- Database tripyukdb dan semua tabelnya akan dibuat ulang dari awal.
CREATE DATABASE IF NOT EXISTS tripyukdb;
USE tripyukdb;

SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS rencana;
DROP TABLE IF EXISTS favorit;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS destinasi;
SET FOREIGN_KEY_CHECKS = 1;

-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Nov 30, 2026 at 03:26 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `tripyukdb`
--

-- --------------------------------------------------------

--
-- Table structure for table `destinasi`
--

CREATE TABLE `destinasi` (
  `id` int(11) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `lokasi` varchar(150) NOT NULL,
  `kategori` varchar(30) NOT NULL,
  `deskripsi` text NOT NULL,
  `image_url` varchar(255) NOT NULL,
  `harga_tiket` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `destinasi`
--

INSERT INTO `destinasi` (`id`, `nama`, `lokasi`, `kategori`, `deskripsi`, `image_url`, `harga_tiket`) VALUES
(1, 'Candi Borobudur', 'Magelang, Jawa Tengah', 'Budaya', 'Candi Buddha terbesar di dunia yang terkenal dengan arsitektur megah dan relief bersejarah. Dibangun pada abad ke-8 dan ke-9.', 'borobudur.jpg', 50000),
(2, 'Candi Prambanan', 'Sleman, DI Yogyakarta', 'Budaya', 'Kompleks candi Hindu terbesar di Indonesia dengan bangunan menjulang tinggi dan kisah legenda Roro Jonggrang.', 'prambanan.jpg', 50000),
(3, 'Gunung Bromo', 'Probolinggo, Jawa Timur', 'Alam', 'Gunung berapi aktif yang terkenal dengan pemandangan matahari terbit dan hamparan lautan pasir.', 'bromo.jpg', 35000),
(4, 'Kawah Ijen', 'Banyuwangi, Jawa Timur', 'Alam', 'Kawah gunung berapi yang terkenal dengan fenomena api biru dan danau kawah berwarna toska.', 'ijen.jpg', 30000),
(5, 'Taman Nasional Baluran', 'Situbondo, Jawa Timur', 'Alam', 'Kawasan konservasi dengan padang savana luas yang sering dijuluki Africa van Java.', 'baluran.jpg', 20000),
(6, 'Pantai Kelingking', 'Nusa Penida, Bali', 'Pantai', 'Pantai dengan tebing berbentuk menyerupai kepala dinosaurus dan pemandangan laut yang indah.', 'kelingking.jpg', 10000),
(7, 'Pura Tanah Lot', 'Tabanan, Bali', 'Religi', 'Pura yang berdiri di atas batu karang di tengah laut dan menjadi salah satu ikon wisata Bali.', 'tanahlot.jpg', 75000),
(8, 'Pantai Pandawa', 'Badung, Bali', 'Pantai', 'Pantai berpasir putih yang dikelilingi tebing kapur dan memiliki pemandangan laut yang menawan.', 'pandawa.jpg', 15000),
(9, 'Danau Toba', 'Sumatera Utara', 'Alam', 'Danau vulkanik terbesar di Indonesia yang memiliki panorama alam dan budaya Batak.', 'toba.jpg', 0),
(11, 'Jam Gadang', 'Bukittinggi, Sumatera Barat', 'Budaya', 'Menara jam ikonik yang menjadi landmark Kota Bukittinggi dengan arsitektur khas Minangkabau.', 'jam_gadang.jpg', 10000),
(13, 'Raja Ampat', 'Raja Ampat, Papua Barat Daya', 'Pantai', 'Kepulauan dengan gugusan pulau karst dan keindahan bawah laut yang menjadi surga penyelam.', 'rajaampat.jpg', 500000),
(14, 'Taman Nasional Komodo', 'Manggarai Barat, Nusa Tenggara Timur', 'Alam', 'Kawasan konservasi habitat asli komodo yang menawarkan pemandangan pulau dan perbukitan.', 'komodo.jpg', 150000),
(15, 'Pink Beach', 'Pulau Komodo, Nusa Tenggara Timur', 'Pantai', 'Pantai unik dengan pasir berwarna merah muda dan air laut yang jernih.', 'pink_beach.jpg', 50000),
(16, 'Pantai Kuta Mandalika', 'Lombok Tengah, Nusa Tenggara Barat', 'Pantai', 'Pantai dengan pasir putih dan panorama perbukitan yang menjadi bagian kawasan wisata Mandalika.', 'kuta_mandalika.jpg', 10000),
(17, 'Taman Laut Bunaken', 'Manado, Sulawesi Utara', 'Alam', 'Taman laut yang terkenal dengan keanekaragaman terumbu karang dan biota laut.', 'bunaken.jpg', 50000),
(18, 'Taman Nasional Wakatobi', 'Wakatobi, Sulawesi Tenggara', 'Alam', 'Kawasan taman nasional laut dengan ekosistem terumbu karang dan keindahan bawah laut.', 'wakatobi.jpg', 50000),
(19, 'Pantai Tanjung Tinggi', 'Belitung, Kepulauan Bangka Belitung', 'Pantai', 'Pantai dengan pasir putih, air jernih, dan batu granit besar yang menjadi ciri khasnya.', 'tanjung_tinggi.jpg', 10000),
(21, 'Taman Mini Indonesia Indah', 'Jakarta Timur, DKI Jakarta', 'Budaya', 'Destinasi wisata edukasi yang memperkenalkan keragaman budaya dan rumah adat Indonesia.', 'tmii.jpg', 35000),
(22, 'Kawah Putih', 'Ciwidey, Kabupaten Bandung, Jawa Barat', 'Alam', 'Danau kawah dengan air berwarna putih kehijauan yang dikelilingi pepohonan dan kabut.', 'kawah_putih.jpg', 30000),
(25, 'Lawang Sewu', 'Semarang, Jawa Tengah', 'Budaya', 'Bangunan bersejarah peninggalan kolonial Belanda yang terkenal dengan arsitektur dan banyak pintunya.', 'lawang_sewu.jpg', 20000),
(27, 'Tugu Pahlawan', 'Surabaya, Jawa Timur', 'Budaya', 'Monumen setinggi 41 meter untuk mengenang pertempuran 10 November 1945 di Surabaya.', 'tugupahlawan.jpg', 8000),
(28, 'Pantai Kuta', 'Badung, Bali', 'Pantai', 'Pantai terkenal di Bali dengan hamparan pasir putih, ombak yang cocok untuk belajar berselancar, serta pemandangan matahari terbenam yang indah. Kawasan sekitarnya juga memiliki banyak pilihan restoran, pusat perbelanjaan, dan hiburan.', 'kuta.jpg', 0);

-- --------------------------------------------------------

--
-- Table structure for table `favorit`
--

CREATE TABLE `favorit` (
  `user_id` int(11) NOT NULL,
  `destinasi_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `favorit`
--

INSERT INTO `favorit` (`user_id`, `destinasi_id`) VALUES
(2, 4),
(2, 5),
(2, 22);

-- --------------------------------------------------------

--
-- Table structure for table `rencana`
--

CREATE TABLE `rencana` (
  `id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `destinasi_id` int(11) NOT NULL,
  `nama_perjalanan` varchar(100) NOT NULL,
  `tanggal` date NOT NULL,
  `jenis` varchar(20) NOT NULL,
  `menginap` int(11) NOT NULL,
  `catatan` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `rencana`
--

INSERT INTO `rencana` (`id`, `user_id`, `destinasi_id`, `nama_perjalanan`, `tanggal`, `jenis`, `menginap`, `catatan`) VALUES
(4, 2, 1, 'libur natal', '2026-12-25', 'Keluarga', 1, 'Liburan 2026'),
(5, 2, 18, 'Libur tahun Baru', '2027-01-02', 'Keluarga', 1, 'Tahun baru 2027'),
(6, 2, 3, 'Liburan', '2026-12-02', 'Sendiri', 1, 'ke bromo');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `email` varchar(100) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `password` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `email`, `nama`, `password`) VALUES
(2, 'testing@gmail.com', 'testing', 'a123');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `destinasi`
--
ALTER TABLE `destinasi`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `favorit`
--
ALTER TABLE `favorit`
  ADD PRIMARY KEY (`user_id`,`destinasi_id`),
  ADD KEY `destinasi_id` (`destinasi_id`);

--
-- Indexes for table `rencana`
--
ALTER TABLE `rencana`
  ADD PRIMARY KEY (`id`),
  ADD KEY `user_id` (`user_id`),
  ADD KEY `destinasi_id` (`destinasi_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `destinasi`
--
ALTER TABLE `destinasi`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=30;

--
-- AUTO_INCREMENT for table `rencana`
--
ALTER TABLE `rencana`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `favorit`
--
ALTER TABLE `favorit`
  ADD CONSTRAINT `favorit_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `favorit_ibfk_2` FOREIGN KEY (`destinasi_id`) REFERENCES `destinasi` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `rencana`
--
ALTER TABLE `rencana`
  ADD CONSTRAINT `rencana_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `rencana_ibfk_2` FOREIGN KEY (`destinasi_id`) REFERENCES `destinasi` (`id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
