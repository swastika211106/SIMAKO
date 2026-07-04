CREATE DATABASE IF NOT EXISTS simako;
USE simako;

-- 1. Tabel Jabatan
CREATE TABLE IF NOT EXISTS jabatan (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama_jabatan VARCHAR(100) NOT NULL
);

-- 2. Tabel Divisi
CREATE TABLE IF NOT EXISTS divisi (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama_divisi VARCHAR(100) NOT NULL
);

-- 3. Tabel Kategori Kegiatan
CREATE TABLE IF NOT EXISTS kategori_kegiatan (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama_kategori VARCHAR(100) NOT NULL
);

-- 4. Tabel Lokasi
CREATE TABLE IF NOT EXISTS lokasi (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama_lokasi VARCHAR(100) NOT NULL,
    kapasitas INT NOT NULL
);

-- 5. Tabel Anggota
CREATE TABLE IF NOT EXISTS anggota (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(150) NOT NULL,
    nim VARCHAR(20) UNIQUE NOT NULL,
    program_studi VARCHAR(100),
    angkatan VARCHAR(4),
    divisi_id INT,
    jabatan_id INT,
    jenis_kelamin ENUM('L', 'P'),
    no_hp VARCHAR(20),
    email VARCHAR(100),
    alamat TEXT,
    status_keanggotaan ENUM('Aktif', 'Tidak Aktif', 'Alumni') DEFAULT 'Aktif',
    foto VARCHAR(255),
    FOREIGN KEY (divisi_id) REFERENCES divisi(id) ON DELETE SET NULL,
    FOREIGN KEY (jabatan_id) REFERENCES jabatan(id) ON DELETE SET NULL
);

-- 6. Tabel Users (Untuk Login)
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('Super Admin', 'Pengurus', 'Anggota') NOT NULL,
    anggota_id INT,
    FOREIGN KEY (anggota_id) REFERENCES anggota(id) ON DELETE CASCADE
);

-- 7. Tabel Kegiatan
CREATE TABLE IF NOT EXISTS kegiatan (
    id VARCHAR(20) PRIMARY KEY, -- Generate otomatis misal KGT-202610-001
    nama_kegiatan VARCHAR(150) NOT NULL,
    kategori_id INT,
    deskripsi TEXT,
    pic_id INT, -- Penanggung jawab
    divisi_penyelenggara_id INT,
    lokasi_id INT,
    tanggal DATE NOT NULL,
    jam_mulai TIME NOT NULL,
    jam_selesai TIME NOT NULL,
    target_peserta INT,
    kuota INT,
    status ENUM('Perencanaan', 'Persiapan', 'Berlangsung', 'Selesai', 'Ditunda', 'Dibatalkan') DEFAULT 'Perencanaan',
    FOREIGN KEY (kategori_id) REFERENCES kategori_kegiatan(id) ON DELETE SET NULL,
    FOREIGN KEY (pic_id) REFERENCES anggota(id) ON DELETE SET NULL,
    FOREIGN KEY (divisi_penyelenggara_id) REFERENCES divisi(id) ON DELETE SET NULL,
    FOREIGN KEY (lokasi_id) REFERENCES lokasi(id) ON DELETE SET NULL
);

-- 8. Tabel Panitia
CREATE TABLE IF NOT EXISTS panitia (
    id INT AUTO_INCREMENT PRIMARY KEY,
    kegiatan_id VARCHAR(20),
    anggota_id INT,
    peran VARCHAR(100), -- Ketua, Sekretaris, dll
    FOREIGN KEY (kegiatan_id) REFERENCES kegiatan(id) ON DELETE CASCADE,
    FOREIGN KEY (anggota_id) REFERENCES anggota(id) ON DELETE CASCADE
);

-- 9. Tabel Peserta Kegiatan
CREATE TABLE IF NOT EXISTS peserta_kegiatan (
    id INT AUTO_INCREMENT PRIMARY KEY,
    kegiatan_id VARCHAR(20),
    nama VARCHAR(150),
    anggota_id INT NULL, -- Bisa null jika peserta bukan anggota internal (opsional)
    tanggal_daftar DATE,
    status_kehadiran ENUM('Hadir', 'Izin', 'Sakit', 'Alpha', 'Belum Hadir') DEFAULT 'Belum Hadir',
    FOREIGN KEY (kegiatan_id) REFERENCES kegiatan(id) ON DELETE CASCADE,
    FOREIGN KEY (anggota_id) REFERENCES anggota(id) ON DELETE SET NULL
);

-- 10. Tabel Dokumentasi
CREATE TABLE IF NOT EXISTS dokumentasi (
    id INT AUTO_INCREMENT PRIMARY KEY,
    kegiatan_id VARCHAR(20),
    file_path VARCHAR(255),
    link_drive VARCHAR(255),
    catatan TEXT,
    FOREIGN KEY (kegiatan_id) REFERENCES kegiatan(id) ON DELETE CASCADE
);

-- 11. Tabel Evaluasi
CREATE TABLE IF NOT EXISTS evaluasi (
    id INT AUTO_INCREMENT PRIMARY KEY,
    kegiatan_id VARCHAR(20),
    target_kegiatan TEXT,
    hasil_pelaksanaan TEXT,
    kendala TEXT,
    solusi TEXT,
    kesimpulan TEXT,
    saran TEXT,
    FOREIGN KEY (kegiatan_id) REFERENCES kegiatan(id) ON DELETE CASCADE
);

-- Insert Data Dummy Minimal
INSERT INTO jabatan (nama_jabatan) VALUES ('Ketua'), ('Anggota');
INSERT INTO divisi (nama_divisi) VALUES ('BPH'), ('Acara');
INSERT INTO kategori_kegiatan (nama_kategori) VALUES ('Rapat'), ('Seminar');
INSERT INTO lokasi (nama_lokasi, kapasitas) VALUES ('Ruang Rapat 1', 20), ('Aula Utama', 200);

-- Insert Super Admin (Bisa login tanpa data anggota)
INSERT INTO users (username, password, role) VALUES ('admin', 'admin123', 'Super Admin');
