# Tugas Praktikum 5 - Desain Pemrograman Berorientasi Objek (TP5DPBO2425C1)

Saya **Mochamamd Azka Basria** dengan NIM **2405170** mengerjakan Tugas Praktikum 5 dalam mata kuliah Desain Pemrograman Berorientasi Objek untuk keberkahan-Nya maka saya tidak akan melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.

_Repository_ ini merupakan implementasi aplikasi GUI untuk manajemen data produk menggunakan Java Swing yang terintegrasi dengan **database MySQL**. Program ini mendemonstrasikan penggunaan konsep OOP (_Object-Oriented Programming_) dan **JDBC (Java Database Connectivity)** untuk operasi CRUD (Create, Read, Update, Delete) yang persisten.

---

## Fitur Utama

### **Aplikasi GUI Product Management dengan Database**

- **Koneksi Database:** Terhubung langsung dengan database MySQL untuk semua operasi data.
- **Tampilan Data Produk:** Menampilkan daftar produk dalam format tabel yang datanya diambil dari database.
- **Operasi CRUD Lengkap:**
  - **Create:** Menambah data produk baru ke dalam database.
  - **Read:** Membaca dan menampilkan data produk dari database.
  - **Update:** Mengubah data produk yang sudah ada di database.
  - **Delete:** Menghapus data produk dari database.
- **Validasi Input:**
  - Memastikan input harga dan stok berupa angka.
  - Mencegah duplikasi ID produk saat penambahan data.
  - Memvalidasi input kosong.
- **Format Mata Uang:** Menampilkan harga dalam format Rupiah Indonesia.
- **Konfirmasi Hapus:** Menampilkan dialog konfirmasi sebelum menghapus data untuk mencegah kesalahan.
- **Manajemen Status:** Menggunakan radio button untuk status "Tersedia" dan "Habis".

---

## 🛠 Konsep OOP & Database yang Diterapkan

### 1\. **Class & Object**

- **`Product`:** Kelas model yang merepresentasikan entitas produk dengan atribut: `id`, `nama`, `harga`, `kategori`, `stok`, dan `status`.
- **`Database`:** Kelas yang bertanggung jawab untuk mengelola koneksi dan eksekusi query ke database MySQL.
- **`ProductMenu`:** Kelas utama yang mengatur GUI (View) dan logika aplikasi (Controller).

### 2\. **Encapsulation (Enkapsulasi)**

- Semua atribut dalam kelas `Product` dan `Database` bersifat **private**.
- Akses ke atribut dilakukan melalui method **public** (getter dan setter).
- Contoh:
  ```java
  public String getId() { return this.id; }
  public void setId(String id) { this.id = id; }
  ```

### 3\. **JDBC (Java Database Connectivity)**

- Aplikasi menggunakan JDBC untuk menjembatani antara program Java dengan database MySQL.
- Kelas `Database` mengelola `Connection` dan `Statement` untuk melakukan query `SELECT`, `INSERT`, `UPDATE`, dan `DELETE`.

### 4\. **GUI Components sebagai Object**

- Komponen Swing seperti `JTextField`, `JButton`, `JTable` diimplementasikan sebagai objek.
- Interaksi pengguna ditangani menggunakan `ActionListener` dan `MouseAdapter`.

---

### Ilustrasi Diagram

![Diagram Kelas ProductData](dokumentasi/tp4.png)
_Catatan: Diagram di atas menggambarkan struktur kelas. Alur data kini ditangani oleh kelas `Database` yang berkomunikasi dengan server MySQL._

---

## 📂 Struktur Proyek

```
ProductData/
├── .idea/
├── dokumentasi/
├── out/
├── src/
│   ├── Database.java
│   ├── Product.java
│   ├── ProductMenu.java
│   └── ProductMenu.form
└── README.md
```

---

## 📌 Desain dan Alur Kerja

### **Desain Class**

- **`Product` (Model):**

  - Menyimpan data untuk satu produk.
  - Memiliki atribut `id`, `nama`, `harga`, `kategori`, `stok`, `status` beserta getter dan setter.

- **`Database` (Model/Data Access):**

  - **Atribut:** `Connection`, `Statement`.
  - **Method:** Constructor untuk inisialisasi koneksi, `selectQuery()`, dan `insertUpdateDeleteQuery()` untuk eksekusi SQL.

- **`ProductMenu` (View & Controller):**

  - **Komponen GUI:** Mengelola semua elemen visual.
  - **Logika:**
    - `setTable()`: Mengambil data dari database dan menampilkannya di `JTable`.
    - `insertData()`: Mengirim data baru ke database.
    - `updateData()`: Mengirim perintah update ke database.
    - `deleteData()`: Mengirim perintah delete ke database.
    - `clearForm()`: Mengosongkan form input.

### **Alur Kerja**

1.  **Inisialisasi:**

    - Aplikasi membuat instance dari kelas `Database` untuk membuka koneksi ke MySQL.
    - Metode `setTable()` dipanggil untuk menjalankan query `SELECT` dan mengisi `JTable` dengan data dari database.

2.  **Operasi Create:**

    - User mengisi form dan menekan tombol "Add".
    - Aplikasi memvalidasi input (tidak kosong, tidak ada duplikasi ID).
    - Query `INSERT` dieksekusi melalui kelas `Database`.
    - Tabel di-refresh untuk menampilkan data baru.

3.  **Operasi Update:**

    - User memilih baris pada tabel.
    - Form terisi dengan data yang dipilih. Tombol "Add" berubah menjadi "Update".
    - Setelah mengubah data, user menekan "Update".
    - Query `UPDATE` dieksekusi, dan tabel di-refresh.

4.  **Operasi Delete:**

    - User memilih data dan menekan tombol "Delete".
    - Dialog konfirmasi muncul. Jika "Yes" dipilih, query `DELETE` dieksekusi.
    - Tabel di-refresh untuk mencerminkan data yang telah dihapus.

---

## 🎯 Fitur Khusus

### **Koneksi Database (JDBC)**

Koneksi ke database MySQL diatur di dalam constructor kelas `Database`.

```java
// src/Database.java
public Database(){
    try{
        connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/db_product", // URL Database
                "root", // Username
                ""      // Password
        );
        statement = connection.createStatement();
    } catch (SQLException e){
        throw new RuntimeException(e);
    }
}
```

### **Validasi Duplikasi ID**

Sebelum menambah data, aplikasi memeriksa apakah ID sudah ada di database.

```java
// src/ProductMenu.java
String checkIdQuery = "SELECT COUNT(*) FROM product WHERE id='" + id + "'";
ResultSet rs = database.selectQuery(checkIdQuery);
if (rs.next() && rs.getInt(1) > 0) {
    JOptionPane.showMessageDialog(this, "ID Produk sudah ada!", "Error", JOptionPane.ERROR_MESSAGE);
    return;
}
```

### **Konfirmasi Hapus**

Dialog konfirmasi untuk mencegah penghapusan data yang tidak disengaja.

```java
// src/ProductMenu.java
int confirmation = JOptionPane.showConfirmDialog(
    mainPanel,
    "Apakah Anda yakin ingin menghapus data ini?",
    "Konfirmasi Hapus",
    JOptionPane.YES_NO_OPTION
);
```

---

## 💻 Teknologi yang Digunakan

- **Java SE** - Bahasa pemrograman.
- **Swing** - Framework untuk membangun GUI.
- **JDBC (Java Database Connectivity)** - API untuk koneksi database.
- **MySQL** - Sistem manajemen database relasional (RDBMS).

---

## 📋 Cara Menjalankan

1.  **Setup Database:**
    - Pastikan Anda memiliki server MySQL yang sedang berjalan (misalnya melalui XAMPP atau Laragon).
    - Buat database baru dengan nama `db_product`.
    - Import file `.sql` yang berisi struktur tabel `product` ke dalam database Anda.
2.  **Konfigurasi Koneksi:**
    - Buka file `src/Database.java`.
    - Sesuaikan URL, username, dan password database jika diperlukan.
3.  **Jalankan Aplikasi:**
    - Pastikan Java Development Kit (JDK) dan MySQL Connector/J library sudah terkonfigurasi di IDE Anda.
    - Jalankan file `ProductMenu.java`.

---

## 📷 Dokumentasi Program

### Tampilan Awal (Data dari Database)

![Tampilan awal](dokumentasi/tampilan%20awal.png)

### Proses Add (Menyimpan ke Database)

![Tampilan awal](dokumentasi/proses%20add.png)

### Sesudah Add (Data Baru Muncul dari Database)

![Tampilan awal](dokumentasi/sesudah%20add.png)

### Proses Update (Mengubah Data di Database)

![Tampilan awal](dokumentasi/proses%20update.png)

### Proses Hapus (Menghapus Data dari Database)

![Tampilan awal](dokumentasi/proses%20hapus.png)

### Sesudah Hapus (Data Hilang dari Database)

![Tampilan awal](dokumentasi/sesudah%20hapus.png)

### Notifikasi Jika Id Sudah Terpakai

![Tampilan awal](dokumentasi/jika%20id%20sudah%20ada.png)

### Notifikasi Jika Kolom Belum Terisi

![Tampilan awal](dokumentasi/jika%20ada%20kolom%20yang%20tidak%20terisi.png)
