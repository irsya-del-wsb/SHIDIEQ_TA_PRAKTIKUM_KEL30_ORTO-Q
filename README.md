# OrthoQueue (Ortho-Q)

### Sistem Reservasi dan Antrean Pelayanan Pasien Ortodontis Berbasis JavaFX

![Java](https://img.shields.io/badge/Java-21-orange)
![JavaFX](https://img.shields.io/badge/JavaFX-GUI-blue)
![Maven](https://img.shields.io/badge/Maven-Build%20Tool-red)
![Architecture](https://img.shields.io/badge/Architecture-MVC-green)
![Status](https://img.shields.io/badge/Status-Completed-brightgreen)

## Deskripsi Project

OrthoQueue merupakan aplikasi berbasis desktop yang dirancang untuk 
membantu proses reservasi dan pengelolaan antrean pelayanan pasien 
ortodontis secara lebih mudah, teratur, dan efisien.

Aplikasi ini dikembangkan menggunakan bahasa pemrograman Java dengan 
JavaFX sebagai antarmuka grafis, serta menerapkan konsep Object-Oriented 
Programming (OOP), pendekatan Model-View-Controller (MVC), dan struktur 
data Queue dengan prinsip First In, First Out (FIFO).

Project ini dibuat untuk memenuhi Tugas Akhir Praktikum 
Pemrograman Dasar, Departemen Teknik Komputer, Fakultas Teknik, 
Universitas Diponegoro.

## Tujuan Project

- Mempermudah proses reservasi pasien ortodontis.
- Membantu pengelolaan data dan antrean pasien.
- Mengurangi kemungkinan terjadinya duplikasi reservasi.
- Mengimplementasikan struktur data Queue dalam sebuah aplikasi.
- Menerapkan materi Praktikum Pemrograman Dasar.

## Fitur Aplikasi

### User

- Melakukan booking berdasarkan tanggal dan jenis layanan.
- Memasukkan data nama, nomor HP, dan alamat.
- Melihat daftar booking.
- Mengedit dan membatalkan booking sebelum konfirmasi.
- Validasi duplikasi nama dan nomor HP.
- Validasi jumlah nomor HP (minimal 11 maksimal 13)
- Validasi kuota maksimal 50 pasien per tanggal.

### Admin

- Menampilkan data booking berdasarkan tanggal.
- Melakukan pencarian pasien berdasarkan nama.
- Mengonfirmasi kehadiran pasien pada hari pelaksanaan.
- Memberikan nomor antrean secara otomatis.
- Menampilkan jumlah pasien hadir dan belum hadir.
- Mengelompokkan antrean berdasarkan jenis layanan.

### Dokter

- Menampilkan antrean Kontrol dan Pasang secara terpisah.
- Memanggil pasien berdasarkan prinsip FIFO.
- Memprioritaskan pelayanan Kontrol.
- Menampilkan informasi pasien yang sedang dilayani.
- Menyelesaikan pelayanan dan mengeluarkan pasien dari antrean.
- Memperbarui status dan jumlah antrean.

## Alur Kerja Aplikasi

1. User melakukan login dan mengisi data booking.
2. Data booking disimpan berdasarkan tanggal yang dipilih.
3. Admin mengonfirmasi kehadiran pasien pada hari H.
4. Sistem memberikan nomor antrean secara otomatis.
5. Pasien dimasukkan ke Queue sesuai jenis layanan.
6. Dokter memanggil pasien berdasarkan urutan antrean.
7. Dokter menyelesaikan pelayanan pasien.
8. Pasien yang telah selesai dapat melakukan booking kembali.

### Perubahan Status Pasien

```text
Menunggu Kehadiran
        ↓
Menunggu Panggilan
        ↓
Sedang Dilayani
        ↓
      Selesai
```

## Teknologi yang Digunakan

| Teknologi | Kegunaan |
|---|---|
| Java | Bahasa pemrograman utama |
| JDK 21 | Lingkungan pengembangan Java |
| JavaFX | Framework antarmuka grafis |
| Scene Builder | Perancangan GUI |
| FXML | Penyimpanan desain antarmuka |
| CSS | Pengaturan tampilan aplikasi |
| Maven | Dependency management dan build tool |
| IntelliJ IDEA | Integrated Development Environment |
| Git dan GitHub | Version control |

## Arsitektur Aplikasi

OrthoQueue menggunakan pendekatan MVC (Model-View-Controller) 
sederhana untuk memisahkan tanggung jawab setiap bagian program.

| Komponen | Implementasi |
|---|---|
| Model | User.java, Login.java, Antrian_Data.java |
| View | FXML dan CSS |
| Controller | Seluruh class pada package control |

Pemisahan tersebut bertujuan agar source code lebih terstruktur, 
mudah dipahami, dipelihara, dan dikembangkan.

## Struktur Project

```text
TA_Orto_Q/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/ta_orto_q/
│       │       ├── Main.java
│       │       │
│       │       ├── model/
│       │       │   ├── Login.java
│       │       │   └── User.java
│       │       │
│       │       ├── data/
│       │       │   └── Antrian_Data.java
│       │       │
│       │       └── control/
│       │           ├── Control_Login.java
│       │           ├── Control_User.java
│       │           ├── Control_Daftar_User.java
│       │           ├── Control_Admin.java
│       │           └── Control_Dokter.java
│       │
│       └── resources/
│           └── com/ta_orto_q/
│               ├── login.fxml
│               ├── user_dashboard.fxml
│               ├── user_edit.fxml
│               ├── admin_dashboard.fxml
│               ├── dokter_dashboard.fxml
│               └── style.css
│
├── .gitignore
├── pom.xml
└── README.md
```

## Implementasi Materi Pemrograman Dasar

Beberapa konsep pemrograman yang diterapkan dalam project ini:

- Variabel dan tipe data
- Operator aritmatika dan logika
- Pengondisian (if, else if, else)
- Perulangan
- Function dan method
- Class dan object
- Constructor
- Encapsulation
- Abstraction
- Inheritance
- Polymorphism
- Getter dan setter
- Method overriding
- Exception handling
- Generics
- CRUD (Create, Read, Update, Delete)
- Graphical User Interface (GUI)
- Event handling
- Struktur data Queue

## Struktur Data

| Struktur Data | Kegunaan |
|---|---|
| List | Mendefinisikan kumpulan data pasien |
| ArrayList | Menyimpan daftar booking pasien |
| Map | Mendefinisikan pasangan key dan value |
| HashMap | Mengelompokkan data berdasarkan tanggal |
| Queue | Mengatur urutan pelayanan pasien |
| LinkedList | Implementasi struktur data Queue |
| ObservableList | Menyiapkan data untuk TableView JavaFX |

### Implementasi Queue

Program menggunakan dua antrean, yaitu Queue Kontrol 
dan Queue Pasang.

```java
private static Map<LocalDate, Queue<User>>
        antrianKontrol = new HashMap<>();

private static Map<LocalDate, Queue<User>>
        antrianPasang = new HashMap<>();
```

Operasi Queue yang digunakan:

| Method | Fungsi |
|---|---|
| offer() | Menambahkan pasien ke belakang antrean |
| peek() | Mengambil pasien terdepan tanpa menghapusnya |
| poll() | Mengambil dan mengeluarkan pasien terdepan |

Setiap antrean menerapkan prinsip FIFO, dengan layanan 
Kontrol sebagai prioritas sebelum layanan Pasang.

## Cara Menjalankan Aplikasi

### Persyaratan

- Java Development Kit (JDK) 21
- Apache Maven
- IntelliJ IDEA atau IDE Java lainnya
- Git

### 1. Clone Repository

```bash
git clone https://github.com/irsya-del-wsb/SHIDIEQ_TA_PRAKTIKUM_KEL30_ORTO-Q.git
```

### 2. Masuk ke Folder Project

```bash
cd SHIDIEQ_TA_PRAKTIKUM_KEL30_ORTO-Q
```

### 3. Jalankan Aplikasi

```bash
mvn clean javafx:run
```

Aplikasi juga dapat dijalankan melalui IntelliJ IDEA dengan 
membuka project sebagai Maven Project dan menjalankan 
JavaFX Maven Plugin.

## Tampilan Aplikasi

### Login Page

Halaman untuk melakukan autentikasi pengguna dan menentukan 
dashboard sesuai role.

### User Dashboard

Halaman untuk melakukan booking pasien berdasarkan tanggal 
dan jenis layanan.

### Daftar Booking

Halaman untuk melihat, mengedit, dan menghapus data booking.

### Admin Dashboard

Halaman untuk mengonfirmasi kehadiran dan memberikan nomor 
antrean pasien.

### Dokter Dashboard

Halaman untuk melakukan pemanggilan dan penyelesaian 
pelayanan pasien berdasarkan Queue.

## Keterbatasan Aplikasi

- Data masih disimpan sementara di dalam RAM (in-memory).
- Data akan hilang ketika aplikasi ditutup sepenuhnya.
- Belum menggunakan database.
- Sistem autentikasi masih menggunakan akun dummy.
- Aplikasi belum mendukung penggunaan pada beberapa 
  komputer secara bersamaan.

## Pengembangan Selanjutnya

- Integrasi database.
- Sistem registrasi dan autentikasi pengguna.
- Penyimpanan riwayat pelayanan secara permanen.
- Notifikasi nomor antrean pasien.
- Pengembangan sistem berbasis client-server.
- Penambahan fitur laporan pelayanan.

## Pengembang

**Nama:** Shidieq Irsyadul Ibad 
**NIM:** 21120126120007 
**Kelompok Praktikum:** 30  
**Departemen:** Teknik Komputer  
**Fakultas:** Teknik  
**Universitas:** Universitas Diponegoro  

## Informasi Project

- Tugas Akhir Praktikum Pemrograman Dasar
- Nama aplikasi: OrthoQueue (Ortho-Q)
- Jenis aplikasi: Desktop Application
- Metode pengembangan: Iterative Development
- Status: Completed

---

**OrthoQueue — Organizing Queues, Simplifying Care.**

Dikembangkan sebagai bentuk implementasi ilmu pemrograman 
dasar dalam penyelesaian permasalahan sehari-hari.
