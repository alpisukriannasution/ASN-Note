# Changelog

Semua perubahan penting pada ASN Note dicatat di sini.

## [1.1.1] - 2026-12-03

### Perbaikan
- Aplikasi tidak lagi langsung tertutup/"telah berhenti" saat dibuka. Penyebabnya: `ExportHelper` dibuat sebagai
  properti di `MainActivity` dan `NoteActivity` sebelum activity terpasang ke sistem, sehingga pemanggilan
  `getString()` di dalamnya menyebabkan `NullPointerException` saat activity dibuat. Kini dibuat secara `lazy`
  (hanya saat pertama kali dipakai) di semua activity yang memakainya (`MainActivity`, `TakeNote`, `MakeList`).
- versionName 1.1.1, versionCode 3; nama APK/artifact CI menjadi `ASN-Note-v1.1.1-<tipe>.apk`.

## [1.1] - 2026-12-03

### Identitas
- Nama aplikasi menjadi **ASN Note**; pengembang Alpi Sukrian Nasution; perusahaan **ASN Studio**; suite **ASN Suite**.
- Application ID dan namespace menjadi `com.asnstudio.asnnote` (berganti dari `com.alpisukriannasution.alpisnote`;
  data v1.0 tidak otomatis terbawa karena ID berbeda).
- APK hasil build bernama `ASN-Note-v1.1-<tipe>.apk`. versionName 1.1, versionCode 2.
- Kelas `AlpisNoteDatabase`/`AlpisNoteApplication` diganti menjadi `AsnNoteDatabase`/`AsnNoteApplication`.

### Perbaikan
- Teks "Catatan" di halaman depan kini tebal (bold).
- Catatan kosong tidak lagi disimpan; catatan lama yang dikosongkan dihapus.
- Tombol tambah daftar centang kini berukuran dan berbentuk sama dengan tombol tambah catatan.
- Ekspor disederhanakan: pilihan Bagikan, Lihat berkas, dan Simpan ke perangkat dihapus. Setelah memilih format
  (TXT, JSON, HTML), aplikasi langsung membuka pemilih lokasi penyimpanan perangkat.
- Tombol kembali di halaman pencarian kini kembali ke halaman utama, bukan keluar aplikasi.
- Dihapus: `FileProvider`, `MenuDialog`, dan string yang tidak terpakai.

### Lisensi
- Atribusi Notally (Om Godse, GPL v3) dipertahankan; karya baru diatribusikan kepada Alpi Sukrian Nasution.

## [1.0]
- Rilis awal turunan dari Notally (Alpi's Note).
