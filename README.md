# ASN Note

Aplikasi catatan Android yang minimalis, ringan, dan sepenuhnya offline. Bagian dari **ASN Suite**.

| | |
|---|---|
| Pengembang | Alpi Sukrian Nasution |
| Perusahaan | ASN Studio |
| Rangkaian aplikasi | ASN Suite |
| Versi | 1.1.1 (versionCode 3) |
| Application ID | `com.asnstudio.asnnote` |
| Lisensi | GNU GPL v3 (lihat [LICENSE](LICENSE) dan [LICENSES.md](LICENSES.md)) |

ASN Note adalah karya turunan dari [Notally](https://github.com/OmGodse/Notally) oleh Om Godse (GPL v3).
Seluruh kode di repositori ini karena itu juga dilisensikan di bawah GPL v3.

## Fungsi dan fitur

- **Catatan teks** dengan pemformatan: tebal, miring, monospasi, coret, dan tautan (web, telepon, surel).
- **Daftar centang** dengan tambah item, hapus item, dan urutkan ulang lewat seret.
- **Semat** catatan; catatan tersemat tampil di bagian atas dengan judul bagian "Tersemat" dan "Lainnya".
- **Pencarian** pada judul, isi catatan, dan item daftar.
- **Pilih banyak catatan** (tekan lama) untuk semat, ekspor, atau hapus permanen.
- **Ekspor** satu catatan: pilih format (TXT, JSON, atau HTML), lalu aplikasi langsung membuka pemilih lokasi penyimpanan
  perangkat untuk menentukan tempat berkas disimpan.
- **Catatan kosong tidak disimpan**; catatan lama yang dikosongkan dihapus otomatis.
- Tombol kembali di halaman pencarian mengembalikan ke halaman utama.
- **Terima teks bagikan** dari aplikasi lain (`ACTION_SEND`, `text/plain`) sebagai catatan baru.
- **Pintasan peluncur** "Buat catatan" dan "Buat daftar".
- **Offline penuh**: tidak ada izin internet; data hanya tersimpan di perangkat.
- Tema gelap tunggal (Soft Monochrome Dark) dengan font Manrope, antarmuka Bahasa Indonesia.

Catatan: kartu catatan menampilkan tanggal relatif (mis. "5 menit yang lalu"), maksimal 4 item daftar,
8 baris isi catatan, dan 1 baris judul.

## Arsitektur

Satu modul (`:app`), pola MVVM sederhana tanpa lapisan repository tambahan.

```
Activity / Fragment  ──observe──▶  ViewModel (LiveData)  ──▶  Room DAO  ──▶  SQLite
```

- **UI**: `MainActivity` menampung `NavHostFragment` (grafik `Notes` → `Search`). `TakeNote` (catatan teks) dan
  `MakeList` (daftar) mewarisi `NoteActivity` yang berbagi layout dan logika simpan/ekspor/hapus.
- **ViewModel**: `BaseNoteModel` (daftar, pencarian, mode pilih) dan `NoteModel` (satu catatan yang sedang diedit).
- **Data**: Room, database `AsnNoteDatabase` versi 1, tabel `BaseNote` dan `Label`. Daftar item, span format,
  dan label disimpan sebagai JSON lewat `Converters`.
- **Penyimpanan otomatis**: catatan disimpan saat activity ditutup atau state disimpan.
- **Ekspor**: `ExportHelper` menampilkan pilihan format lalu membuka `ACTION_CREATE_DOCUMENT`; `NoteExporter` menulis isi langsung ke lokasi pilihan pengguna
  (tanpa berkas sementara dan tanpa `FileProvider`).

## Teknologi dan dependency

| Komponen | Versi |
|---|---|
| Kotlin | 2.2.10 |
| Android Gradle Plugin | 9.0.1 |
| Gradle | 9.2.1 |
| KSP | 2.2.10-2.0.2 |
| Room (`runtime`, `ktx`, `compiler`) | 2.7.0 |
| AndroidX Navigation (`fragment-ktx`, `ui-ktx`) | 2.3.5 |
| Material Components for Android | 1.4.0 |
| Font Manrope (variable) | 4.505 |

compileSdk 36, targetSdk 35, minSdk 26, Java 21, View Binding.

## Persyaratan sistem

- Perangkat: Android 8.0 (API 26) atau lebih baru.
- Pengembangan: JDK 21, Android SDK Platform 36 dengan Build-Tools yang sesuai (AGP mengunduhnya otomatis
  bila lisensi SDK sudah diterima), koneksi internet untuk mengunduh dependency pada build pertama.

## Struktur proyek

```
.github/workflows/build.yml         Workflow build APK debug
app/
  build.gradle                      Konfigurasi modul
  proguard-rules.pro                Aturan shrink untuk build release
  src/main/
    AndroidManifest.xml
    java/com/asnstudio/asnnote/
      activities/                   MainActivity, NoteActivity, TakeNote, MakeList
      fragments/                    NoteFragment, Notes, Search
      viewmodels/                   BaseNoteModel, NoteModel
      room/                         Entitas, Converters, database, dao/, livedata/
      recyclerview/                 Adapter, ViewHolder, DragCallback, listener
      miscellaneous/                Ekspor, ekstensi, konstanta, operasi umum
      view/                         OverflowEditText
      util/                         AsnSnack
    res/                            Layout, drawable, font, token desain asn_*, string (Indonesia)
design/icons/                       Sumber SVG ikon peluncur
```

## Konfigurasi dan build

```bash
./gradlew clean assembleDebug
```

APK dihasilkan di `app/build/outputs/apk/debug/ASN-Note-v1.1.1-debug.apk` dan ditandatangani dengan debug keystore bawaan
Android Gradle Plugin (`~/.android/debug.keystore`, dibuat otomatis). Tidak ada konfigurasi tanda tangan khusus
di repositori. Build `release` hanya mengaktifkan shrink dan tidak ditandatangani; tambahkan konfigurasi
tanda tangan sendiri bila ingin merilisnya.

### GitHub Actions

Workflow `Build Debug APK` berjalan pada push, pull request, dan manual (`workflow_dispatch`). Ia menjalankan
`./gradlew clean assembleDebug` dengan JDK 21 lalu mengunggah APK sebagai artifact `ASN-Note-v1.1.1-debug`
(disimpan 30 hari). Tidak ada rilis, tag Git, deployment, maupun publikasi otomatis.

## Lisensi

Proyek ini berlisensi GNU General Public License v3.0. Atribusi dan lisensi komponen pihak ketiga ada di
[LICENSES.md](LICENSES.md).

Hak cipta kode, aset, dan komponen baru: © 2026 Alpi Sukrian Nasution (ASN Studio). Kode, aset, dan komponen yang
diwarisi dari Notally tetap © Om Godse dan kontributor Notally; bagian yang lisensinya tidak tercantum jelas di proyek asli
diwarisi dari proyek Notally dan mengikuti GPL v3. Rincian ada di [LICENSES.md](LICENSES.md). Riwayat perubahan ada di
[CHANGELOG.md](CHANGELOG.md).
