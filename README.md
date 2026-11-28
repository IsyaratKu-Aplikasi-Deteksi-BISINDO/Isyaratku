[readme_isyaratku.md](https://github.com/user-attachments/files/35542027/readme_isyaratku.md)
# IsyaratKu

Aplikasi *mobile* penerjemah 32 kosakata Bahasa Isyarat Indonesia (BISINDO) secara *real-time* berbasis **MediaPipe Holistic** dan **LSTM** dengan luaran multimodal berupa teks dan sintesis suara (*Text-to-Speech*).

## Struktur Proyek

```text
Isyaratku/
├── bisindo_backend/    # Layanan REST API (FastAPI) & inferensi model LSTM (Docker)
└── bisindo_mobile/     # Aplikasi Android (Flutter + Native Kotlin MediaPipe Holistic)
```

## Prasyarat

* **Docker** (untuk menjalankan layanan *backend*)
* **Flutter SDK** (untuk membangun dan menjalankan aplikasi Android)
* **Perangkat Android** dengan mode *USB Debugging* aktif (disarankan menggunakan perangkat fisik untuk akses kamera)

---

## Cara Menjalankan Proyek

### 1. Clone Repositori
```bash
git clone https://github.com/IsyaratKu-Aplikasi-Deteksi-BISINDO/Isyaratku.git
cd Isyaratku
```

### 2. Menjalankan Backend (Docker)
1. Masuk ke direktori *backend* dan pastikan berkas model `si2_best.keras` tersedia di dalam folder `app/models/`:
   ```bash
   cd bisindo_backend
   ```
2. Bangun *image* Docker:
   ```bash
   docker build -t bisindo-backend .
   ```
3. Jalankan kontainer *backend* pada port `8000`:
   ```bash
   docker run -d -p 8000:8000 --name bisindo-api bisindo-backend
   ```
4. Verifikasi bahwa API sudah aktif melalui terminal atau *browser*:
   * **Health Check:** `http://localhost:8000/health`
   * **Dokumentasi API (Swagger UI):** `http://localhost:8000/docs`

### 3. Menjalankan Frontend (Flutter Android)
1. Pastikan perangkat Android dan komputer *server* Docker terhubung ke **jaringan Wi-Fi/LAN yang sama**, lalu cek alamat IP lokal komputer Anda (misalnya `192.168.1.10`).
2. Buka berkas `bisindo_mobile/lib/services/api_service.dart` dan sesuaikan alamat IP *server* tujuan pada konfigurasi *base URL* (port `8000`).
3. Masuk ke direktori *frontend* dan unduh dependensi Flutter:
   ```bash
   cd ../bisindo_mobile
   flutter pub get
   ```
4. Hubungkan perangkat Android ke komputer, lalu jalankan aplikasi:
   ```bash
   flutter run
   ```
   *(Opsional) Untuk membangun berkas instalasi APK:*
   ```bash
   flutter build apk
   ```

---

## Cara Penggunaan Aplikasi

1. Buka aplikasi **IsyaratKu** di perangkat Android dan tekan tombol **Mulai Deteksi** (izinkan akses kamera jika diminta).
2. Posisikan tubuh bagian atas dan **tangan kanan** menghadap kamera dalam pencahayaan ruangan yang memadai.
3. Peragakan salah satu dari 32 kosakata BISINDO yang didukung.
4. Setelah 30 *frame* gerakan terkumpul dan diproses oleh *backend*, kata hasil terjemahan beserta skor *confidence* akan muncul pada kartu **Hasil Penerjemahan** dan dibacakan melalui fitur **Text-to-Speech (TTS)**.

---

## Troubleshooting

* **`TimeoutException after 0:00:15` di aplikasi:** Pastikan alamat IP pada `lib/services/api_service.dart` sesuai dengan IP komputer *host* Docker, HP dan komputer berada di jaringan Wi-Fi yang sama, serta *firewall* tidak memblokir port `8000`.
* **`Conflict: The container name "/bisindo-api" is already in use`:** Hapus kontainer lama terlebih dahulu dengan perintah `docker rm -f bisindo-api` sebelum menjalankan `docker run` kembali.
