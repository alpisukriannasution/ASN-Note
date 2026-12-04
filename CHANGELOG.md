# Changelog

## [1.1.1] — 2026-12-03

### Diperbaiki
- Aplikasi langsung tertutup saat dibuka. Penyebab: `ExportHelper` dibuat sebagai properti activity sebelum activity terpasang ke sistem, sehingga `getString()` memicu `NullPointerException`. Kini dibuat secara `lazy` di `MainActivity`, `TakeNote`, dan `MakeList`.

### Diubah
- Versi 1.1.1 (versionCode 3); nama APK dan artifact CI menjadi `ASN-Note-v1.1.1-<tipe>.apk`.

## [1.1] — 2026-12-03

### Diubah
- Identitas diubah menjadi ASN Note, di bawah ASN Studio dan ASN Suite.
- Application ID dan namespace `com.alpisukriannasution.alpisnote` → `com.asnstudio.asnnote`; data v1.0 tidak terbawa karena ID berbeda.
- Kelas `AlpisNoteDatabase` dan `AlpisNoteApplication` menjadi `AsnNoteDatabase` dan `AsnNoteApplication`.
- Versi 1.1 (versionCode 2).
- Ekspor disederhanakan: pilihan Bagikan, Lihat berkas, dan Simpan ke perangkat dihapus; setelah memilih format (TXT, JSON, HTML), aplikasi langsung membuka pemilih lokasi penyimpanan.

### Diperbaiki
- Catatan kosong tidak lagi disimpan; catatan lama yang dikosongkan dihapus.
- Tombol kembali di halaman pencarian kembali ke halaman utama, bukan keluar aplikasi.
- Teks "Catatan" di halaman depan tebal; tombol tambah daftar centang sama ukuran dan bentuknya dengan tombol tambah catatan.

### Dihapus
- `FileProvider`, `MenuDialog`, dan string yang tidak terpakai.

### Lisensi
- Atribusi Notally (Om Godse, GPL v3) tetap saya pertahankan; karya baru saya atribusikan kepada diri saya sendiri (Alpi Sukrian Nasution).

## [1.0]

Rilis awal sebagai "Alpi's Note", custom build saya dari Notally.
