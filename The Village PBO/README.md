# TheVillagePBO Themed Panel Editable

Project ini versi Java Swing MVC untuk NetBeans dengan design sederhana berwarna seperti referensi The Village.

## Halaman/Frame

- `LoginFrame` = halaman login.
- `RegisterFrame` = halaman daftar akun.
- `RoleChoiceFrame` = halaman pilih peran.
- `DashboardFrame` = frame utama dengan sidebar.

## Panel Terpisah di Dashboard

Semua panel ada di package `view` dan punya file `.form` agar bisa diedit lewat tab Design NetBeans:

- `OverviewPanel`
- `EventPanel`
- `TiketPanel`
- `ProdukPanel`
- `PengelolaPanel`
- `TransaksiPanel`
- `TransactionHistoryPanel`
- `LaporanPanel`

Dashboard hanya menjadi container/sidebar, sedangkan isi halaman dipisah per panel dengan CardLayout.

## Cara Import

1. Extract ZIP.
2. Start Apache dan MySQL dari XAMPP.
3. Import `database/the_village.sql` ke phpMyAdmin.
4. Buka NetBeans.
5. Pilih `File > Open Project`.
6. Pilih folder `TheVillagePBO_Themed_Panel_Editable`.
7. Run project.

## Login Demo

| Role | Email | Password |
|---|---|---|
| User | user@village.test | 12345 |
| Penyelenggara | organizer@village.test | 12345 |
| Admin BG | admin@village.test | 12345 |

## Catatan

- Register page sudah ada. Untuk demo PBO, password disimpan plain text agar mudah diuji dari Java.
- Tambah Pengelola memakai data lokal sederhana agar tidak merusak struktur ERD asli.
- Transaction History mengambil data dari tabel `transaksi`.


## Update Style JFrame

Project ini sudah dibuat dengan pola style seperti contoh project kelompok lain:
- Ada class `TheVillageStyle.java` untuk warna, font, button, card, field, dan JTable.
- Setiap JFrame/JPanel memanggil `initCustomLogic()` setelah `initComponents()`.
- File `.form` tetap aman untuk NetBeans Design karena warna utama diterapkan dari Java saat runtime.
- Nama folder project dibuat singkat: `The Village PBO`.

Style utama:
- Cream village background
- Brown primary button/sidebar
- Orange accent button
- White card
- Styled JTable header dan row height


## Frame Utama yang Bisa Dibuka Langsung

Versi ini sudah dibuat supaya file yang memang seharusnya berupa JFrame terlihat jelas di NetBeans:

- `LoginFrame.java`
- `RegisterFrame.java`
- `RoleChoiceFrame.java`
- `AdminDashboardFrame.java`

Panel fitur tetap dipisah sebagai `JPanel`, karena panel itu isi halaman di dalam dashboard dan bukan window utama.

Kalau ingin preview langsung dari NetBeans, buka salah satu file frame di atas lalu klik kanan `Run File`.
