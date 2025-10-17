-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Oct 17, 2025 at 04:00 PM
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
-- Database: `db_product`
--

-- --------------------------------------------------------

--
-- Table structure for table `product`
--

CREATE TABLE `product` (
  `id` varchar(255) NOT NULL,
  `nama` varchar(255) NOT NULL,
  `harga` double NOT NULL,
  `kategori` varchar(255) NOT NULL,
  `stok` int(11) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `product`
--

INSERT INTO `product` (`id`, `nama`, `harga`, `kategori`, `stok`, `status`) VALUES
('asd', 'awdasdawd', 123123123, 'Makanan', 5, 'Tersedia'),
('PRD001', 'Laptop ASUS', 8500000, 'Elektronik', NULL, NULL),
('PRD002', 'Mouse Wireless', 150000, 'Elektronik', NULL, NULL),
('PRD003', 'Keyboard Gaming', 450000, 'Elektronik', NULL, NULL),
('PRD004', 'Monitor 24 inch', 2200000, 'Elektronik', NULL, NULL),
('PRD005', 'Headset Gaming', 350000, 'Elektronik', NULL, NULL),
('PRD006', 'Smartphone Samsung', 4500000, 'Elektronik', NULL, NULL),
('PRD007', 'Charger USB-C', 85000, 'Aksesoris', NULL, NULL),
('PRD008', 'Power Bank', 250000, 'Aksesoris', NULL, NULL),
('PRD009', 'Webcam HD', 180000, 'Elektronik', NULL, NULL),
('PRD010', 'Speaker Bluetooth', 320000, 'Elektronik', NULL, NULL),
('PRD011', 'Tablet Android', 2800000, 'Elektronik', NULL, NULL),
('PRD012', 'Smartwatch', 1200000, 'Aksesoris', NULL, NULL),
('PRD013', 'Flash Drive 32GB', 65000, 'Penyimpanan', NULL, NULL),
('PRD014', 'Hard Disk 1TB', 750000, 'Penyimpanan', NULL, NULL),
('PRD015', 'Router WiFi', 420000, 'Jaringan', NULL, NULL),
('PRD016', 'Kabel HDMI', 45000, 'Aksesoris', NULL, NULL),
('PRD017', 'Printer Inkjet', 850000, 'Perangkat Kantor', NULL, NULL),
('PRD018', 'Scanner Document', 650000, 'Perangkat Kantor', NULL, NULL),
('PRD019', 'Cooling Pad', 120000, 'Aksesoris', NULL, NULL),
('PRD020', 'Gaming Chair', 1800000, 'Furniture', NULL, NULL);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `product`
--
ALTER TABLE `product`
  ADD PRIMARY KEY (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
