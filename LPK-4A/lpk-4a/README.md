# RESTful API Sederhana dengan Express.js

Backend API RESTful minimalis yang dibangun menggunakan **Node.js** dan **Express.js**. Menggunakan penyimpanan data *in-memory* (array) untuk mendemonstrasikan operasi CRUD lengkap dengan status kode HTTP dan penanganan error standar.

---

## Persyaratan Sistem
- **Node.js** (v18 atau lebih baru)
- **npm** (Node Package Manager)
- **Postman** atau alat uji API serupa (cURL, Thunder Client)

---

## Panduan Instalasi & Menjalankan

1. **Clone repository atau buka direktori proyek**:
   ```bash
   cd lpk-4a
   ```

2. **Install dependensi (`express` dan `nodemon`)**:
   ```bash
   npm install
   ```

3. **Jalankan server dalam mode development**:
   ```bash
   npm run dev
   ```
   *Server akan berjalan di `http://localhost:3000` dengan auto-restart aktif.*

---

## Dokumentasi Endpoint API

Base URL: `http://localhost:3000`

### 1. Ambil Semua Item
- **URL**: `/api/items`
- **Method**: `GET`
- **Deskripsi**: Mengembalikan seluruh daftar item yang tersimpan di memori.
- **Response Success (200 OK)**:
  ```json
  {
    "sukses": true,
    "data": [
      { "id": 1, "nama": "Laptop", "harga": 8000000 },
      { "id": 2, "nama": "Mouse", "harga": 150000 }
    ]
  }
  ```

---

### 2. Ambil Item Berdasarkan ID
- **URL**: `/api/items/:id`
- **Method**: `GET`
- **Deskripsi**: Mencari dan mengembalikan detail satu item spesifik berdasarkan ID.
- **URL Params**: `id=[integer]`
- **Response Success (200 OK)**:
  ```json
  {
    "sukses": true,
    "data": { "id": 1, "nama": "Laptop", "harga": 8000000 }
  }
  ```
- **Response Error (404 Not Found)**:
  ```json
  {
    "sukses": false,
    "pesan": "Item tidak ditemukan"
  }
  ```

---

### 3. Tambah Item Baru
- **URL**: `/api/items`
- **Method**: `POST`
- **Deskripsi**: Menambahkan data item baru ke dalam memori. ID akan digenerate secara otomatis (`auto-increment`).
- **Headers**: `Content-Type: application/json`
- **Request Body**:
  ```json
  {
    "nama": "Keyboard Mechanical",
    "harga": 450000
  }
  ```
- **Response Success (201 Created)**:
  ```json
  {
    "sukses": true,
    "data": {
      "id": 3,
      "nama": "Keyboard Mechanical",
      "harga": 450000
    }
  }
  ```
- **Response Error (400 Bad Request)**: *(Jika field `nama` atau `harga` kosong)*
  ```json
  {
    "sukses": false,
    "pesan": "nama dan harga wajib diisi"
  }
  ```

---

### 4. Perbarui Data Item (Update)
- **URL**: `/api/items/:id`
- **Method**: `PUT`
- **Deskripsi**: Memperbarui nama dan/atau harga item berdasarkan ID. Mendukung pembaruan sebagian (*partial update*).
- **URL Params**: `id=[integer]`
- **Headers**: `Content-Type: application/json`
- **Request Body**:
  ```json
  {
    "nama": "Laptop Pro 14",
    "harga": 12000000
  }
  ```
- **Response Success (200 OK)**:
  ```json
  {
    "sukses": true,
    "data": {
      "id": 1,
      "nama": "Laptop Pro 14",
      "harga": 12000000
    }
  }
  ```
- **Response Error (404 Not Found)**:
  ```json
  {
    "sukses": false,
    "pesan": "Item tidak ditemukan"
  }
  ```

---

### 5. Hapus Item (Delete)
- **URL**: `/api/items/:id`
- **Method**: `DELETE`
- **Deskripsi**: Menghapus item dari memori berdasarkan ID.
- **URL Params**: `id=[integer]`
- **Response Success (200 OK)**:
  ```json
  {
    "sukses": true,
    "pesan": "Item berhasil dihapus"
  }
  ```
- **Response Error (404 Not Found)**:
  ```json
  {
    "sukses": false,
    "pesan": "Item tidak ditemukan"
  }
  ```

---

## Teknologi yang Digunakan
- **Node.js** — Runtime lingkungan JavaScript
- **Express.js** — Web framework minimalis
- **Nodemon** — Alat pengembangan (development tool) untuk auto-reload server
