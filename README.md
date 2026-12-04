# ASN Note

Aplikasi catatan Android yang minimalis, ringan, dan sepenuhnya luring. Bagian dari **ASN Suite**.

Saya mengembangkan ASN Note sebagai *custom build* dari [Notally](https://github.com/OmGodse/Notally) oleh Om Godse, yang berlisensi GPL v3. Karena itu seluruh repositori ini juga dilisensikan di bawah GPL v3. Lihat [Lisensi](#lisensi).

| | |
|---|---|
| Versi | 1.1.1 (versionCode 3) |
| Pengembang | Alpi Sukrian Nasution, ASN Studio |
| Application ID | `com.asnstudio.asnnote` |
| Android | minimum 8.0 (API 26); compileSdk 36, targetSdk 35 |

## Fitur

- **Catatan teks** dengan format tebal, miring, monospasi, dan coret, serta tautan (web, telepon, surel).
- **Daftar centang**: tambah, hapus, dan urutkan ulang dengan seret.
- **Semat** catatan (bagian "Tersemat" dan "Lainnya") dan **pencarian** pada judul, isi, dan item daftar.
- **Pilih banyak** catatan (tekan lama) untuk semat, ekspor, atau hapus permanen.
- **Ekspor** satu catatan ke TXT, JSON, atau HTML lewat pemilih lokasi penyimpanan perangkat.
- Catatan kosong tidak disimpan; catatan lama yang dikosongkan dihapus otomatis.
- Menerima teks bagikan dari aplikasi lain (`ACTION_SEND`, `text/plain`) sebagai catatan baru; pintasan peluncur "Buat catatan" dan "Buat daftar".
- Tanpa izin internet; data hanya tersimpan di perangkat.
- Tema gelap tunggal, font Manrope, antarmuka Bahasa Indonesia.

Kartu catatan menampilkan tanggal relatif, satu baris judul, hingga 8 baris isi, dan hingga 4 item daftar.

## Arsitektur

Satu modul (`:app`) dengan pola MVVM sederhana.

```
Activity / Fragment ──observe──▶ ViewModel (LiveData) ──▶ Room DAO ──▶ SQLite
```

- **UI**: `MainActivity` menampung `NavHostFragment` (`Notes` → `Search`). `TakeNote` dan `MakeList` mewarisi `NoteActivity` yang berbagi layout dan logika simpan, ekspor, dan hapus.
- **ViewModel**: `BaseNoteModel` (daftar, pencarian, mode pilih) dan `NoteModel` (catatan yang sedang diedit).
- **Data**: Room, database `AsnNoteDatabase` versi 1 (tabel `BaseNote` dan `Label`); item daftar, span format, dan label disimpan sebagai JSON lewat `Converters`.
- **Simpan otomatis**: saat activity ditutup atau state disimpan.
- **Ekspor**: `ExportHelper` menampilkan pilihan format lalu membuka `ACTION_CREATE_DOCUMENT`; `NoteExporter` menulis langsung ke lokasi pilihan pengguna, tanpa berkas sementara dan tanpa `FileProvider`.

## Teknologi

| Komponen | Versi |
|---|---|
| Kotlin | 2.2.10 |
| Android Gradle Plugin | 9.0.1 |
| Gradle | 9.2.1 |
| KSP | 2.2.10-2.0.2 |
| Room | 2.7.0 |
| AndroidX Navigation | 2.3.5 |
| Material Components for Android | 1.4.0 |
| Font Manrope (variabel) | 4.505 |

Java 21, View Binding.

## Struktur proyek

```
.github/workflows/build.yml     Build APK debug
app/
  proguard-rules.pro
  src/main/java/com/asnstudio/asnnote/
    activities/ fragments/ viewmodels/ room/ recyclerview/
    miscellaneous/ view/ util/
  src/main/res/                 layout, drawable, font, token desain asn_*, string
design/icons/                   sumber SVG ikon peluncur
```

## Build

Prasyarat: JDK 21 dan Android SDK Platform 36.

```bash
./gradlew clean assembleDebug     # app/build/outputs/apk/debug/ASN-Note-v1.1.1-debug.apk
```

APK debug ditandatangani dengan debug keystore bawaan Android Gradle Plugin. Build `release` hanya mengaktifkan shrink dan tidak ditandatangani; saya belum menyediakan konfigurasi tanda tangan untuk rilis.

Workflow CI (`Build Debug APK`) berjalan pada *push*, *pull request*, dan pemicu manual. Ia membangun APK dan mengunggahnya sebagai artifact `ASN-Note-v1.1.1-debug` (disimpan 30 hari); saya tidak mengotomatiskan rilis atau publikasi.

## Lisensi

GNU General Public License v3.0 ([LICENSE](LICENSE)).

- © 2026 Alpi Sukrian Nasution, ASN Studio: kode, aset, dan komponen yang saya tambahkan.
- © Om Godse dan kontributor Notally: kode dan aset yang berasal dari Notally. Bagian yang lisensinya tidak dinyatakan terpisah di proyek asal mengikuti GPL v3.

Atribusi dan lisensi pihak ketiga: [LICENSES.md](LICENSES.md). Riwayat perubahan: [CHANGELOG.md](CHANGELOG.md).
