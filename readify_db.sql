-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: May 18, 2026 at 01:29 AM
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
-- Database: `readify_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `buku`
--

CREATE TABLE `buku` (
  `buku_id` int(11) NOT NULL,
  `judul` varchar(255) DEFAULT NULL,
  `pengarang` varchar(255) DEFAULT NULL,
  `penerbit` varchar(255) DEFAULT NULL,
  `tahun_terbit` int(11) DEFAULT NULL,
  `tipe_buku` enum('ebook','audio') DEFAULT NULL,
  `cover_path` varchar(255) DEFAULT NULL,
  `file_path` varchar(255) DEFAULT NULL,
  `durasi` varchar(20) DEFAULT NULL,
  `stok` int(11) DEFAULT 0,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `deskripsi` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `buku`
--

INSERT INTO `buku` (`buku_id`, `judul`, `pengarang`, `penerbit`, `tahun_terbit`, `tipe_buku`, `cover_path`, `file_path`, `durasi`, `stok`, `created_at`, `deskripsi`) VALUES
(1, 'Laut Bercerita', 'Leila S. Chudori', 'KPG', 2017, 'ebook', '/assets/covers/lautbercerita.jpeg', 'assets/books/lautbercerita.pdf', NULL, 12, '2026-05-14 19:10:57', '“Namaku Laut, aku berasal dari keluarga sederhana di Solo. Bersama teman-temanku, kami menyusun mimpi tentang Indonesia yang lebih baik. Kami percaya suara rakyat harus didengar. Namun, perjuangan itu membawa kami pada pengejaran, penyiksaan, dan kehilangan.”\n\nNovel ini berkisah tentang Biru Laut, seorang aktivis mahasiswa pada masa Orde Baru yang berjuang menentang ketidakadilan. Bersama rekan-rekannya, Laut terlibat dalam gerakan perlawanan hingga akhirnya menjadi korban penculikan. Di sisi lain, keluarganya terus hidup dalam penantian dan luka akibat kehilangan yang tak pernah mendapatkan jawaban.\n\nMelalui kisah perjuangan, persahabatan, cinta, dan kehilangan, novel ini menghadirkan potret kelam sejarah Indonesia yang tidak boleh dilupakan.'),
(2, 'Cantik Itu Luka', 'Eka Kurniawan', 'Gramedia', 2002, 'ebook', '/assets/covers/cantikituluka.jpeg', 'assets/books/cantikituluka.pdf', NULL, 10, '2026-05-14 19:10:57', 'Pada suatu sore di Halimunda, Dewi Ayu bangkit dari kuburnya setelah mati selama dua puluh satu tahun. Kebangkitan perempuan cantik yang pernah menjadi pelacur itu menggemparkan seluruh kota.\n\nDewi Ayu memiliki empat anak perempuan yang semuanya cantik, kecuali si bungsu yang justru diberi nama Cantik. Kehidupan mereka dipenuhi cinta, kutukan, kekerasan, dendam, dan tragedi yang terus diwariskan dari generasi ke generasi.\n\nMelalui kisah keluarga Dewi Ayu, novel ini menghadirkan potret kelam tentang perang, kolonialisme, kekuasaan, dan luka manusia dengan gaya magis dan satir yang khas.'),
(3, 'Negeri Para Bedebah', 'Tere Liye', 'Gramedia', 2012, 'ebook', '/assets/covers/negeriparabedebah.jpeg', 'assets/books/negeriparabedebah.pdf', NULL, 8, '2026-05-14 19:10:57', 'Di negeri para bedebah, pengkhianatan adalah bagian dari permainan kekuasaan.\n\nThomas, seorang konsultan keuangan muda yang cerdas, terseret dalam pusaran kasus besar penyelamatan sebuah bank yang terancam bangkrut. Dalam waktu singkat, ia harus menghadapi mafia politik, permainan media, aparat, hingga para pemilik kekuasaan yang saling menjatuhkan demi kepentingan pribadi.\n\nDi tengah kekacauan itu, Thomas berusaha bertahan sekaligus mengungkap siapa sebenarnya dalang di balik semua permainan kotor tersebut. Namun semakin jauh ia melangkah, semakin ia menyadari bahwa negeri ini dipenuhi para bedebah yang rela melakukan apa saja demi kekuasaan dan uang.'),
(4, 'Jakarta Sebelum Pagi', 'Ziggy Zezsyazeoviennazabrizkie', 'Gramedia', 2014, 'ebook', '/assets/covers/jakartasebelumpagi.jpeg', 'assets/books/jakartasebelumpagi.pdf', NULL, 7, '2026-05-14 19:10:57', 'Jakarta tidak pernah benar-benar tidur. Di antara lampu kota, hujan, dan jalanan yang masih ramai menjelang pagi, lahirlah kisah tentang kehilangan, kesepian, dan harapan.\n\nNovel ini mengisahkan pertemuan dua orang asing yang sama-sama sedang berusaha berdamai dengan hidup mereka. Dalam satu malam yang panjang di Jakarta, percakapan demi percakapan membawa mereka menyelami luka, kenangan, dan rahasia yang selama ini disembunyikan.\n\nSebelum pagi datang, mereka harus memutuskan: tetap bertahan pada masa lalu atau melangkah menuju hidup yang baru.'),
(5, 'Sisi Tergelap Surga', 'Brian Khrisna', 'Mediakita', 2020, 'ebook', '/assets/covers/sisitergelapsurga.jpeg', 'assets/books/sisitergelapsurga.pdf', NULL, 9, '2026-05-14 19:10:57', 'Bagi sebagian orang, keluarga adalah tempat pulang. Namun bagi yang lain, keluarga justru menjadi sumber luka paling dalam.\n\nNovel ini menceritakan tentang seseorang yang tumbuh di tengah hubungan keluarga yang rumit, penuh tekanan, amarah, dan trauma yang perlahan menghancurkan dirinya dari dalam. Di balik kehidupan yang tampak baik-baik saja, tersembunyi berbagai rahasia dan rasa sakit yang sulit diungkapkan.\n\nMelalui perjalanan batin tokohnya, cerita ini menggambarkan tentang depresi, kehilangan, pencarian makna hidup, dan usaha seseorang untuk bertahan meski berada di sisi tergelap hidupnya sendiri.'),
(6, 'Bumi', 'Tere Liye', 'Gramedia', 2014, 'ebook', '/assets/covers/bumi.jpg', 'assets/books/bumi.pdf', NULL, 14, '2026-05-14 19:10:57', 'Namaku Raib, usiaku lima belas tahun, kelas sepuluh. Aku anak perempuan seperti remaja kebanyakan, kecuali satu hal: aku bisa menghilang.\n\nKehidupan Raib berubah ketika ia bertemu dengan Seli dan Ali, dua sahabatnya yang ternyata memiliki kemampuan luar biasa. Pertemuan itu membawa mereka memasuki dunia paralel yang penuh misteri, petualangan, dan rahasia besar tentang kekuatan yang selama ini tersembunyi.\n\nPerjalanan mereka menyingkap bahwa dunia yang mereka kenal bukanlah satu-satunya dunia yang ada. Dan sejak saat itu, hidup mereka tidak akan pernah sama lagi.'),
(7, 'Hujan', 'Tere Liye', 'Gramedia', 2016, 'ebook', '/assets/covers/hujan.jpg', 'assets/books/hujan.pdf', NULL, 11, '2026-05-14 19:10:57', 'Tentang persahabatan. Tentang perasaan kehilangan. Tentang melupakan. Tentang hujan.\n\nNovel ini berkisah tentang Lail, seorang perempuan muda yang hidupnya berubah setelah bencana gempa dahsyat menghancurkan kotanya dan merenggut orang-orang yang ia cintai. Di tengah duka dan dunia yang perlahan berubah karena kemajuan teknologi, Lail bertemu Esok, laki-laki yang menjadi bagian penting dalam hidupnya.\n\nNamun waktu, jarak, dan berbagai peristiwa besar membuat hubungan mereka berjalan rumit. Ketika kenangan terasa terlalu menyakitkan, Lail dihadapkan pada pilihan: mempertahankan semua ingatan itu atau melepaskannya demi bisa melanjutkan hidup.'),
(8, 'Pulang', 'Tere Liye', 'Republika', 2015, 'ebook', '/assets/covers/pulang.jpg', 'assets/books/pulang.pdf', NULL, 6, '2026-05-14 19:10:57', 'Namaku Bujang.\n\nSejak kecil ia hidup di pedalaman Sumatra bersama keluarganya. Hidup Bujang berubah ketika ia dibawa pergi oleh seorang lelaki misterius dan memasuki dunia penuh rahasia, kekuasaan, serta pertarungan antarkelompok besar.\n\nBujang tumbuh menjadi sosok kuat dan disegani. Ia belajar tentang loyalitas, persahabatan, pengkhianatan, dan arti kehilangan. Dalam perjalanan panjangnya, Bujang menyadari bahwa sebesar apa pun kekuasaan yang dimiliki seseorang, selalu ada harga yang harus dibayar.\n\nTentang perjalanan pulang. Tentang menemukan tempat untuk kembali. Tentang memahami arti keluarga yang sebenarnya.'),
(9, 'Pergi', 'Tere Liye', 'Republika', 2018, 'ebook', '/assets/covers/pergi.jpg', 'assets/books/pergi.pdf', NULL, 6, '2026-05-14 19:10:57', 'Bujang kembali.\n\nSetelah berbagai peristiwa besar yang mengubah hidupnya, kini ia harus menghadapi ancaman baru yang jauh lebih berbahaya. Dunia shadow economy kembali berguncang ketika kekuatan-kekuatan besar saling berebut kekuasaan dan balas dendam.\n\nDalam perjalanannya melintasi berbagai negara, Bujang bertemu teman dan musuh baru, menghadapi pertarungan mematikan, serta semakin memahami rahasia besar dunia yang selama ini membesarkannya.\n\nTentang kehilangan. Tentang pengkhianatan. Tentang memilih jalan hidup. Dan tentang seseorang yang terus berjalan meski tidak lagi tahu ke mana harus pulang.'),
(10, 'Rindu', 'Tere Liye', 'Republika', 2014, 'ebook', '/assets/covers/rindu.jpg', 'assets/books/rindu.pdf', NULL, 9, '2026-05-14 19:10:57', 'Apakah arti rindu sebenarnya?\n\nNovel ini mengisahkan perjalanan panjang jamaah haji dari Indonesia menuju Tanah Suci pada tahun 1938 menggunakan kapal laut. Di atas kapal yang berlayar selama berbulan-bulan itu, bertemu berbagai orang dengan latar belakang, kisah hidup, dan luka masing-masing.\n\nAda kerinduan kepada keluarga, kepada masa lalu, kepada cinta, kepada pengampunan, bahkan kepada Tuhan. Dalam perjalanan itu, para tokohnya belajar memahami arti kehilangan, memaafkan, dan menerima hidup.\n\nTentang perjalanan hati. Tentang pencarian makna hidup. Tentang rindu yang diam-diam menyembuhkan.'),
(11, 'Dilan 1990', 'Pidi Baiq', 'Pastel Books', 2014, 'ebook', '/assets/covers/dilan1990.jpg', 'assets/books/dilan1990.pdf', NULL, 15, '2026-05-14 19:10:57', '“Milea, kamu cantik. Tapi aku belum mencintaimu. Enggak tahu kalau sore. Tunggu aja.”\n\nNovel ini menceritakan kisah Milea, siswi pindahan dari Jakarta, yang bertemu dengan Dilan, seorang remaja SMA yang unik, jenaka, dan penuh cara tak biasa untuk mendekati Milea.\n\nDengan tingkahnya yang nyeleneh namun romantis, Dilan perlahan membuat Milea jatuh hati. Di tengah kehidupan remaja SMA tahun 1990, hubungan mereka dipenuhi kisah manis, cemburu, persahabatan, dan berbagai konflik khas masa muda.\n\nTentang cinta pertama, kenangan sekolah, dan seseorang yang sulit dilupakan.'),
(12, 'Ancika', 'Pidi Baiq', 'Pastel Books', 2021, 'ebook', '/assets/covers/ancika.jpg', 'assets/books/ancika.pdf', NULL, 10, '2026-05-14 19:10:57', 'Setelah kisahnya bersama Milea berakhir, Dilan menjalani hidup yang berbeda. Hingga kemudian ia bertemu Ancika, seorang gadis sederhana yang tidak terlalu menyukai keributan dan memilih menjalani hidup dengan tenang.\n\nBerbeda dengan Milea, hubungan Dilan dan Ancika tumbuh lebih dewasa, hangat, dan penuh percakapan sederhana tentang kehidupan. Namun masa lalu Dilan, kehidupan geng motor, serta berbagai persoalan yang belum selesai tetap menjadi bagian dari perjalanan mereka.\n\nTentang cinta setelah kehilangan. Tentang menerima masa lalu. Dan tentang seseorang yang datang di waktu yang tidak pernah diduga.'),
(13, 'Senior', 'KataKokoh\r\n', 'Elex Media', 2019, 'ebook', '/assets/covers/senior.jpg', 'assets/books/senior.pdf', NULL, 8, '2026-05-14 19:10:57', 'Nakula Sadewa, siswa paling disegani sekaligus ditakuti di sekolah, dikenal dingin, keras kepala, dan sulit didekati. Tidak ada yang berani melawannya—hingga Aluna datang.\n\nAluna, siswi baru yang ceria dan keras kepala, tanpa sengaja terus terlibat dengan Nakula. Pertemuan demi pertemuan membuat hubungan mereka berubah dari penuh pertengkaran menjadi saling memahami.\n\nDi balik sikap dingin Nakula, tersimpan banyak luka dan rahasia yang perlahan terungkap. Sementara Aluna mencoba bertahan di tengah hubungan yang tidak selalu mudah.\n\nTentang cinta remaja, luka masa lalu, dan seseorang yang diam-diam menjadi tempat pulang.'),
(14, 'Galaksi', 'Poppi Pertiwi', 'Coconut Books', 2017, 'ebook', '/assets/covers/galaksi.jpg', 'assets/books/galaksi.pdf', NULL, 7, '2026-05-14 19:10:57', 'Galaksi Aldebaran, ketua geng Ravispa, dikenal sebagai siswa paling ditakuti di sekolah. Hidupnya penuh tawuran, aturan geng, dan masalah yang tidak pernah selesai.\n\nSegalanya berubah ketika ia bertemu dengan Kejora, anggota paskibra yang disiplin dan keras kepala. Kepribadian mereka yang sangat berbeda membuat hubungan keduanya dipenuhi pertengkaran, tantangan, sekaligus rasa penasaran.\n\nDi balik sikap kasar Galaksi, tersimpan luka dan tekanan hidup yang tidak diketahui banyak orang. Sementara Kejora perlahan mulai memahami sisi lain dari sosok yang selama ini dianggap buruk oleh semua orang.\n\nTentang cinta remaja, persahabatan, dan usaha seseorang untuk berubah menjadi lebih baik.'),
(15, 'Danur', 'Risa Saraswati', 'Bukune', 2011, 'ebook', '/assets/covers/danur.jpg', 'assets/books/danur.pdf', NULL, 9, '2026-05-14 19:10:57', 'Gerbang makhluk halus itu bernama Danur.\n\nSejak kecil, Risa mampu melihat makhluk tak kasatmata. Kemampuannya membuat ia sering merasa kesepian hingga akhirnya bertemu dengan lima anak Belanda yang ternyata bukan manusia biasa.\n\nPeter, William, Janshen, Hendrick, dan Hans menjadi sahabat masa kecil Risa. Bersama mereka, Risa mengalami berbagai kejadian misterius, menyeramkan, sekaligus mengharukan yang sulit dipercaya orang lain.\n\nNovel ini diangkat dari pengalaman nyata penulis dan menghadirkan kisah persahabatan antara manusia dan makhluk dari dunia lain, penuh nuansa horor, misteri, dan kesedihan.'),
(16, 'Ivanna', 'Risa Saraswati', 'Bukune', 2018, 'ebook', '/assets/covers/ivanna.jpg', 'assets/books/ivanna.pdf', NULL, 8, '2026-05-14 19:10:57', 'Ivanna adalah perempuan Belanda cantik yang hidup pada masa penjajahan. Di balik wajahnya yang anggun, tersimpan kebencian, luka, dan dendam mendalam akibat pengkhianatan serta kekejaman perang yang merenggut hidupnya.\n\nArwah Ivanna kemudian dikenal sebagai sosok yang penuh amarah dan teror. Kehadirannya membawa berbagai kejadian menyeramkan bagi siapa pun yang berhubungan dengannya.\n\nMelalui kisah kelam Ivanna, novel ini menghadirkan cerita tentang cinta, pengkhianatan, keluarga, dan dendam yang tidak pernah benar-benar selesai meski kematian telah datang.'),
(17, 'Asih', 'Risa Saraswati', 'Bukune', 2017, 'ebook', '/assets/covers/asih.jpg', 'assets/books/asih.pdf', NULL, 5, '2026-05-14 19:10:57', 'Asih hanyalah perempuan biasa yang menginginkan hidup bahagia bersama orang yang dicintainya. Namun nasib buruk, tekanan hidup, dan pengkhianatan membuat hidupnya berubah menjadi penuh penderitaan.\n\nKematian tragis yang dialaminya meninggalkan luka dan amarah mendalam. Sejak saat itu, nama Asih dikenal sebagai sosok arwah perempuan yang sering muncul dengan teror menyeramkan.\n\nDi balik kisah horornya, tersimpan cerita pilu tentang cinta seorang ibu, kehilangan, kesepian, dan rasa sakit yang tidak pernah sempat disembuhkan.'),
(18, 'Jurnal Risa', 'Risa Saraswati', 'Bukune', 2020, 'ebook', '/assets/covers/jurnalrisa.jpg', 'assets/books/jurnalrisa.pdf', NULL, 6, '2026-05-14 19:10:57', 'Tidak semua makhluk tak kasatmata datang untuk menakuti.\n\nMelalui pengalaman-pengalaman pribadinya, Risa Saraswati menceritakan berbagai pertemuan dengan makhluk dari dunia lain yang hidup berdampingan dengan manusia. Ada kisah yang menyeramkan, menyedihkan, hingga mengharukan.\n\nBersama tim Jurnalrisa, Risa mencoba memahami cerita di balik keberadaan mereka—tentang penyesalan, kematian, rasa kehilangan, dan hal-hal yang belum selesai semasa hidup.\n\nKumpulan kisah ini menghadirkan pengalaman horor yang tidak hanya menegangkan, tetapi juga penuh sisi kemanusiaan dan emosi.'),
(19, 'Kisah Tanah Jawa', 'Mada Zidan', 'Gagas Media', 2018, 'ebook', '/assets/covers/kisahtanahjawa.jpg', 'assets/books/kisahtanahjawa.pdf', NULL, 7, '2026-05-14 19:10:57', 'Tanah Jawa menyimpan banyak kisah yang tidak semuanya bisa dijelaskan dengan logika.\n\nMelalui penelusuran tempat-tempat angker, ritual kuno, dan cerita masyarakat yang diwariskan turun-temurun, Kisah Tanah Jawa menghadirkan berbagai pengalaman mistis yang berkaitan dengan makhluk tak kasatmata, sejarah kelam, dan rahasia dunia gaib di Pulau Jawa.\n\nSetiap kisah membawa pembaca menyelami sisi gelap kehidupan manusia—tentang dendam, pesugihan, kutukan, hingga makhluk-makhluk yang dipercaya masih hidup berdampingan dengan manusia sampai sekarang.\n\nSebuah kumpulan cerita horor dan budaya yang memperlihatkan bahwa masa lalu sering kali meninggalkan jejak yang tidak pernah benar-benar hilang.'),
(20, 'Harry Potter and The Sorcerer Stone', 'J.K Rowling', 'Bloomsbury', 1997, 'ebook', '/assets/covers/harrypotter1.jpg', 'assets/books/harrypotter1.pdf', NULL, 20, '2026-05-14 19:10:57', 'Harry Potter tidak pernah tahu bahwa ia adalah seorang penyihir—sampai pada ulang tahunnya yang ke sebelas, ketika sebuah surat misterius mengubah hidupnya selamanya.\n\nHarry kemudian mengetahui bahwa kedua orang tuanya adalah penyihir hebat dan bahwa ia diterima di Hogwarts School of Witchcraft and Wizardry. Di sana, Harry menemukan persahabatan, petualangan, dan dunia sihir yang menakjubkan.\n\nNamun di balik kehidupan barunya, tersimpan rahasia besar tentang masa lalunya dan ancaman gelap yang belum benar-benar hilang. Bersama teman-temannya, Harry mulai mengungkap misteri Batu Bertuah yang memiliki kekuatan luar biasa.'),
(21, 'Harry Potter and The Chamber Secrets', 'J.K Rowling', 'Bloomsbury', 1998, 'ebook', '/assets/covers/harrypotter2.jpg', 'assets/books/harrypotter2.pdf', NULL, 18, '2026-05-14 19:10:57', 'Tahun kedua Harry Potter di Hogwarts dimulai dengan berbagai kejadian aneh dan mengerikan.\n\nSebuah pesan misterius muncul di dinding sekolah: “The Chamber of Secrets has been opened.” Sejak saat itu, para murid mulai diserang dan membatu satu per satu. Ketakutan menyebar ke seluruh Hogwarts.\n\nHarry, Ron, dan Hermione berusaha mengungkap rahasia Kamar Rahasia yang konon dibangun oleh salah satu pendiri Hogwarts. Dalam penyelidikannya, Harry menemukan hubungan misterius antara dirinya, masa lalu sekolah, dan kekuatan gelap yang kembali bangkit.\n\nPetualangan penuh sihir, misteri, dan bahaya pun dimulai kembali.'),
(22, 'The Hobbit', 'J.R.R Tolkien', 'Allen & Unwin', 1937, 'ebook', '/assets/covers/hobbit.jpg', 'assets/books/hobbit.pdf', NULL, 10, '2026-05-14 19:10:57', 'Bilbo Baggins adalah hobbit yang menyukai hidup tenang dan nyaman—hingga suatu hari penyihir Gandalf datang bersama tiga belas kurcaci ke rumahnya.\n\nTanpa diduga, Bilbo ikut dalam sebuah petualangan besar untuk merebut kembali harta dan kerajaan para kurcaci yang telah dikuasai naga mengerikan bernama Smaug.\n\nDalam perjalanan melintasi hutan gelap, gunung berbahaya, dan makhluk-makhluk aneh, Bilbo menemukan keberanian yang tidak pernah ia sadari sebelumnya. Di tengah petualangan itu pula, ia menemukan sebuah cincin misterius yang kelak mengubah nasib dunia.'),
(23, 'Narnia', 'C.S Lewis', 'Geoffrey Bles', 1950, 'ebook', '/assets/covers/narnia.jpg', 'assets/books/narnia.pdf', NULL, 8, '2026-05-14 19:10:57', 'Di balik sebuah lemari tua, tersembunyi dunia ajaib bernama Narnia.\n\nKetika Lucy Pevensie tanpa sengaja memasuki dunia tersebut, ia menemukan negeri penuh makhluk ajaib, hutan bersalju, dan rahasia kuno. Bersama saudara-saudaranya, Lucy terlibat dalam petualangan besar untuk melawan kekuasaan White Witch yang telah membuat Narnia berada dalam musim dingin tanpa akhir.\n\nDipandu oleh Aslan, singa agung yang bijaksana dan penuh kekuatan, mereka belajar tentang keberanian, pengorbanan, persahabatan, dan harapan.\n\nSebuah kisah fantasi klasik tentang dunia magis yang penuh keajaiban dan pertempuran antara kebaikan melawan kejahatan.'),
(24, 'Harry Potter Audio', 'J.K Rowling', 'Bloomsbury', 1997, 'audio', 'assets/covers/harrypotter1.jpg', 'assets/audio/harrypotter1.mp3', '12:40:00', 99, '2026-05-14 19:10:57', NULL),
(25, 'Laut Bercerita Audio', 'Leila S. Chudori', 'KPG', 2017, 'audio', 'assets/covers/lautbercerita.jpg', 'assets/audio/lautbercerita.mp3', '09:15:00', 99, '2026-05-14 19:10:57', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `buku_genre`
--

CREATE TABLE `buku_genre` (
  `buku_genre_id` int(11) NOT NULL,
  `buku_id` int(11) DEFAULT NULL,
  `genre_id` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `buku_genre`
--

INSERT INTO `buku_genre` (`buku_genre_id`, `buku_id`, `genre_id`) VALUES
(1, 1, 1),
(2, 2, 1),
(3, 4, 1),
(4, 6, 1),
(5, 10, 1),
(6, 11, 1),
(7, 12, 1),
(8, 13, 1),
(9, 3, 2),
(10, 14, 2),
(11, 20, 3),
(12, 21, 3),
(13, 22, 3),
(14, 23, 3),
(15, 5, 4),
(16, 7, 4),
(17, 15, 4),
(18, 16, 4),
(19, 17, 4),
(20, 18, 4),
(21, 19, 4),
(22, 8, 5),
(23, 9, 5);

-- --------------------------------------------------------

--
-- Table structure for table `denda`
--

CREATE TABLE `denda` (
  `denda_id` int(11) NOT NULL,
  `peminjaman_id` int(11) DEFAULT NULL,
  `jumlah_denda` decimal(10,2) DEFAULT NULL,
  `status` enum('belum_bayar','sudah_bayar') DEFAULT 'belum_bayar'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `genre`
--

CREATE TABLE `genre` (
  `genre_id` int(11) NOT NULL,
  `nama_genre` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `genre`
--

INSERT INTO `genre` (`genre_id`, `nama_genre`) VALUES
(1, 'Drama'),
(2, 'Action'),
(3, 'Fantasi'),
(4, 'Misteri'),
(5, 'Adventure');

-- --------------------------------------------------------

--
-- Table structure for table `peminjaman`
--

CREATE TABLE `peminjaman` (
  `peminjaman_id` int(11) NOT NULL,
  `user_id` int(11) DEFAULT NULL,
  `buku_id` int(11) DEFAULT NULL,
  `tanggal_pinjam` date DEFAULT NULL,
  `tanggal_kembali` date DEFAULT NULL,
  `status` enum('dipinjam','dikembalikan') DEFAULT 'dipinjam'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `review`
--

CREATE TABLE `review` (
  `review_id` int(11) NOT NULL,
  `user_id` int(11) DEFAULT NULL,
  `buku_id` int(11) DEFAULT NULL,
  `rating` int(11) DEFAULT NULL,
  `komentar` text DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `riwayat_baca`
--

CREATE TABLE `riwayat_baca` (
  `riwayat_id` int(11) NOT NULL,
  `user_id` int(11) DEFAULT NULL,
  `buku_id` int(11) DEFAULT NULL,
  `progress` int(11) DEFAULT 0,
  `terakhir_dibaca` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `user_id` int(11) NOT NULL,
  `username` varchar(50) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  `nama` varchar(100) DEFAULT NULL,
  `role` enum('admin','user') DEFAULT 'user',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`user_id`, `username`, `password`, `nama`, `role`, `created_at`) VALUES
(1, 'admin', 'admin123', 'Administrator', 'admin', '2026-05-14 19:07:49');

-- --------------------------------------------------------

--
-- Table structure for table `wishlist`
--

CREATE TABLE `wishlist` (
  `wishlist_id` int(11) NOT NULL,
  `user_id` int(11) DEFAULT NULL,
  `buku_id` int(11) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Indexes for dumped tables
--

--
-- Indexes for table `buku`
--
ALTER TABLE `buku`
  ADD PRIMARY KEY (`buku_id`);

--
-- Indexes for table `buku_genre`
--
ALTER TABLE `buku_genre`
  ADD PRIMARY KEY (`buku_genre_id`),
  ADD KEY `buku_id` (`buku_id`),
  ADD KEY `genre_id` (`genre_id`);

--
-- Indexes for table `denda`
--
ALTER TABLE `denda`
  ADD PRIMARY KEY (`denda_id`),
  ADD KEY `peminjaman_id` (`peminjaman_id`);

--
-- Indexes for table `genre`
--
ALTER TABLE `genre`
  ADD PRIMARY KEY (`genre_id`);

--
-- Indexes for table `peminjaman`
--
ALTER TABLE `peminjaman`
  ADD PRIMARY KEY (`peminjaman_id`),
  ADD KEY `user_id` (`user_id`),
  ADD KEY `buku_id` (`buku_id`);

--
-- Indexes for table `review`
--
ALTER TABLE `review`
  ADD PRIMARY KEY (`review_id`),
  ADD KEY `user_id` (`user_id`),
  ADD KEY `buku_id` (`buku_id`);

--
-- Indexes for table `riwayat_baca`
--
ALTER TABLE `riwayat_baca`
  ADD PRIMARY KEY (`riwayat_id`),
  ADD KEY `user_id` (`user_id`),
  ADD KEY `buku_id` (`buku_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`user_id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- Indexes for table `wishlist`
--
ALTER TABLE `wishlist`
  ADD PRIMARY KEY (`wishlist_id`),
  ADD KEY `user_id` (`user_id`),
  ADD KEY `buku_id` (`buku_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `buku`
--
ALTER TABLE `buku`
  MODIFY `buku_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=30;

--
-- AUTO_INCREMENT for table `buku_genre`
--
ALTER TABLE `buku_genre`
  MODIFY `buku_genre_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=24;

--
-- AUTO_INCREMENT for table `denda`
--
ALTER TABLE `denda`
  MODIFY `denda_id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `genre`
--
ALTER TABLE `genre`
  MODIFY `genre_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `peminjaman`
--
ALTER TABLE `peminjaman`
  MODIFY `peminjaman_id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `review`
--
ALTER TABLE `review`
  MODIFY `review_id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `riwayat_baca`
--
ALTER TABLE `riwayat_baca`
  MODIFY `riwayat_id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `user_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `wishlist`
--
ALTER TABLE `wishlist`
  MODIFY `wishlist_id` int(11) NOT NULL AUTO_INCREMENT;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `buku_genre`
--
ALTER TABLE `buku_genre`
  ADD CONSTRAINT `buku_genre_ibfk_1` FOREIGN KEY (`buku_id`) REFERENCES `buku` (`buku_id`),
  ADD CONSTRAINT `buku_genre_ibfk_2` FOREIGN KEY (`genre_id`) REFERENCES `genre` (`genre_id`);

--
-- Constraints for table `denda`
--
ALTER TABLE `denda`
  ADD CONSTRAINT `denda_ibfk_1` FOREIGN KEY (`peminjaman_id`) REFERENCES `peminjaman` (`peminjaman_id`);

--
-- Constraints for table `peminjaman`
--
ALTER TABLE `peminjaman`
  ADD CONSTRAINT `peminjaman_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`),
  ADD CONSTRAINT `peminjaman_ibfk_2` FOREIGN KEY (`buku_id`) REFERENCES `buku` (`buku_id`);

--
-- Constraints for table `review`
--
ALTER TABLE `review`
  ADD CONSTRAINT `review_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`),
  ADD CONSTRAINT `review_ibfk_2` FOREIGN KEY (`buku_id`) REFERENCES `buku` (`buku_id`);

--
-- Constraints for table `riwayat_baca`
--
ALTER TABLE `riwayat_baca`
  ADD CONSTRAINT `riwayat_baca_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`),
  ADD CONSTRAINT `riwayat_baca_ibfk_2` FOREIGN KEY (`buku_id`) REFERENCES `buku` (`buku_id`);

--
-- Constraints for table `wishlist`
--
ALTER TABLE `wishlist`
  ADD CONSTRAINT `wishlist_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`),
  ADD CONSTRAINT `wishlist_ibfk_2` FOREIGN KEY (`buku_id`) REFERENCES `buku` (`buku_id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
