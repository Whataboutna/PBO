# Aplikasi Cek Bintang (Zodiak) — Java Swing & MySQL (JDBC)

Proyek ini merupakan implementasi **Pemrograman Berorientasi Objek (PBO)** menggunakan **Java Swing** sebagai antarmuka grafis (GUI) dan **MySQL (JDBC)** untuk menyimpan serta menampilkan riwayat pengecekan zodiak pengguna secara persisten.

---

## 📁 Struktur Proyek

Berdasarkan struktur repositori `whataboutna/pbo`:

```text
PBO/
├── Array List/
│   ├── Bank.java
│   ├── BankAccount.java
│   └── ReadMe.md
├── GUI/
│   ├── Person.java
│   ├── SwingExample.java
│   ├── User.java
│   ├── UserDAO.java
│   ├── ZodiacApp.java
│   ├── ZodiacCalculator.java
│   ├── mysql-connector-j-26.10.0.jar
│   └── readme.md
├── Inheritance and Polymorphism/
│   ├── Bentuk.java
│   ├── BujurSangkar.java
│   ├── Lingkaran.java
│   ├── MainBentuk.java
│   ├── README.md
│   └── Silinder.java
├── HasilProgram.png
└── README.md
```

---

## 🧠 Konsep PBO & JDBC yang Diterapkan

* **Inheritance (`extends`):** Class `User` mewarisi atribut (`nama`, `tanggal`, `bulan`) dan struktur dari superclass `Person`.
* **Interface (`implements`):** `ZodiacCalculator` mendefinisikan kontrak method `determineZodiac()` yang wajib diimplementasikan oleh `User`.
* **Polymorphism (`@Override`):** Method `greeting()` pada `Person` di-override pada `User` untuk menampilkan sapaan beserta hasil zodiak.
* **Encapsulation:** Penggunaan akses modifier (`private`, `protected`, `public`) serta pemisahan logika akses database di dalam `UserDAO`.
* **DAO Pattern (Data Access Object):** Seluruh operasi database (`CREATE`, `READ`, `UPDATE`, `DELETE`) dipisahkan ke dalam `UserDAO.java`.
* **Keamanan & Keandalan Database:**
  * Menggunakan **`PreparedStatement`** untuk mencegah *SQL Injection*.
  * Menggunakan **Database Transaction** (`setAutoCommit(false)`, `commit()`, dan `rollback()`) agar data tetap konsisten jika terjadi kegagalan query.
  * Menggunakan **`ResultSet`** untuk membaca seluruh data dari tabel `users`.
* **Java Swing GUI & Event Handling:** Penggunaan `JFrame`, `JPanel`, `BorderLayout`, `GridLayout`, `FlowLayout`, `JTextField`, `JComboBox`, `JButton`, `JList`, `JScrollPane`, `JOptionPane`, serta `ActionListener`.

---

## ✨ Fitur Aplikasi

* **Input Data Pengguna:** Memasukkan nama, memilih tanggal lahir (`1–31`), dan bulan lahir (`Januari–Desember`).
* **Validasi Input:**
  * Peringatan (`JOptionPane`) jika nama kosong.
  * Validasi tanggal yang tidak sesuai dengan jumlah hari pada bulan tertentu (misal: `30 Februari` atau `31 April`).
* **Cek Bintang (Tanpa Simpan):** Menampilkan hasil zodiak langsung di antarmuka tanpa menyimpan ke database.
* **Hitung & Simpan (Create & Read):** Menghitung zodiak lalu menyimpannya ke database MySQL menggunakan `PreparedStatement` dan transaksi (`commit`/`rollback`).
* **Riwayat Database:** Menampilkan daftar seluruh data pengguna yang tersimpan di tabel `users` secara real-time di dalam `JList`.

---

## 🛠️ Persiapan & Cara Menjalankan

### 1. Persiapan Database (MySQL / XAMPP)
1. Nyalakan **Apache** dan **MySQL** di XAMPP Control Panel.
2. Buka **phpMyAdmin** (`http://localhost/phpmyadmin`).
3. Buat database baru bernama `db_pbo_zodiac` dan jalankan query SQL berikut:

```sql
CREATE DATABASE IF NOT EXISTS db_pbo_zodiac;
USE db_pbo_zodiac;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    tanggal_lahir DATE NOT NULL,
    zodiak VARCHAR(30) NOT NULL
);
```

### 2. Konfigurasi Library & Classpath
* Pastikan file **`mysql-connector-j-26.10.0.jar`** sudah ditambahkan ke **Referenced Libraries** di VS Code (atau di-add ke *Build Path / Libraries* di IDE lain).
* Pastikan `interface ZodiacCalculator` hanya dideklarasikan di `ZodiacCalculator.java` (tidak duplikat di `User.java`).
* Pastikan kredensial di `UserDAO.java` sesuai dengan pengaturan MySQL lokal (`USER = "root"`, `PASSWORD = ""` untuk default XAMPP).

### 3. Menjalankan Program
1. Buka folder proyek di VS Code.
2. Pastikan **Workspace Trust** sudah diaktifkan (bukan *Restricted Mode*).
3. Jalankan file `ZodiacApp.java`.

---

## 📸 Screenshot (SS)

1. **SS Struktur Proyek & Referenced Libraries di VS Code**
   * Menampilkan panel Explorer (`GUI/`) dan **Java Projects → Referenced Libraries** yang memperlihatkan `mysql-connector-j-26.10.0.jar` sudah terpasang.
   * ![SS Struktur VS Code](./screenshot_1.png)

2. **SS Database & Struktur Tabel di phpMyAdmin**
   * Menampilkan database `db_pbo_zodiac` beserta struktur kolom tabel `users` (`id`, `nama`, `tanggal_lahir`, `zodiak`).
   * ![SS Struktur Tabel phpMyAdmin](./ss_2.png)

3. **SS Tampilan Awal Aplikasi GUI**
   * Menampilkan jendela aplikasi `Cek Bintang (Zodiak)` saat pertama kali dijalankan sebelum menekan tombol simpan.
   * ![SS Tampilan Awal GUI](./ss_3.png)

4. **SS Validasi Input (Nama Kosong)**
   * Menampilkan dialog peringatan `JOptionPane` saat tombol ditekan dalam kondisi nama masih kosong.
   * ![SS Validasi Nama Kosong](./ss_7.png)

5. **SS Validasi Input (Tanggal Tidak Valid)**
   * Menampilkan pesan error di aplikasi saat memilih tanggal yang tidak valid (misalnya `31 Februari`).
   * ![SS Validasi Tanggal](./ss_8.png)

6. **SS Fitur "Cek Bintang" (Tanpa Simpan ke DB)**
   * Menampilkan hasil zodiak yang muncul di label hasil setelah menekan tombol **Cek Bintang**, dengan status belum disimpan.
   * ![SS Cek Bintang](./ss_4.png)

7. **SS Fitur "Hitung & Simpan" (Berhasil Masuk ke Riwayat)**
   * Menampilkan hasil zodiak, status berhasil disimpan, serta data baru yang langsung muncul di daftar **Riwayat di Database (`JList`)**.
   * ![SS Hitung dan Simpan](./ss_5.png)

8. **SS Bukti Data Masuk di phpMyAdmin**
   * Menampilkan isi tabel `users` di `phpMyAdmin` setelah data disimpan melalui aplikasi Java.
   * ![SS Data phpMyAdmin](./ss_6.png)

---

## 📝 Ringkasan File di Folder `GUI/`

| File | Deskripsi |
| :--- | :--- |
| `Person.java` | Class induk (*superclass*) yang menyimpan atribut dasar pengguna (`nama`, `tanggal`, `bulan`). |
| `ZodiacCalculator.java` | Interface yang mendefinisikan method `determineZodiac()`. |
| `User.java` | Subclass dari `Person` yang mengimplementasikan `ZodiacCalculator` dan override `greeting()`. |
| `UserDAO.java` | *Data Access Object* untuk koneksi JDBC ke MySQL serta operasi CRUD (`insert`, `getAll`, `update`, `delete`). |
| `ZodiacApp.java` | Entry point aplikasi GUI berbasis Swing yang menghubungkan form input, logika zodiak, dan `UserDAO`. |
| `mysql-connector-j-26.10.0.jar` | Driver JDBC resmi untuk menghubungkan aplikasi Java ke MySQL. |
