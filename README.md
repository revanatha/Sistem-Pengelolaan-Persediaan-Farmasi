# SistemPengelolaanPersediaanFarmasi — Aplikasi Persediaan Apotek (JavaFX MVC)

Aplikasi desktop berbasis JavaFX untuk mengelola persediaan produk farmasi
(`Obat`, `Alat Kesehatan`, `Kosmetik`), data supplier, serta proses restock pada
**Apotek Sehat Sentosa**, dengan penerapan prinsip **Separation of Concerns (SoC)**,
arsitektur **Model-View-Controller (MVC)**, dan persistensi data berbasis **File I/O**
(`.dat` dan `.txt`).

## Arsitektur Paket (MVC)
- `com.mycompany.sistempengelolaanpersediaanfarmasi` — Bootstrapper aplikasi (`Launcher`,
  `SistemPengelolaanPersediaanFarmasi`) untuk inisialisasi Model, pemuatan FXML, dan
  *Dependency Injection* ke Controller.
- `com.mycompany.sistempengelolaanpersediaanfarmasi.model` — Entitas domain (`ProdukFarmasi`,
  `Obat`, `AlatKesehatan`, `Kosmetik`, `Supplier`, `RakPenyimpanan`), interface (`DapatDiretur`,
  `RegulasiKetat`), exception bisnis (`ProdukTidakDitemukanException`), layanan restock
  (`ProsesRestock`), serta pengelola data/File I/O (`Apotek`). Paket ini bebas dari `javafx.*`.
- `com.mycompany.sistempengelolaanpersediaanfarmasi.view` — Utilitas dialog UI (`DialogHelper`);
  tampilan deklaratif FXML berada di `src/main/resources/fxml/` (`LoginView.fxml`, `DashboardView.fxml`).
- `com.mycompany.sistempengelolaanpersediaanfarmasi.controller` — Pengendali interaksi pengguna,
  pemeriksaan form, dan sinkronisasi View (`LoginController`, `DashboardController`).
- `com.mycompany.sistempengelolaanpersediaanfarmasi.test` — Pengujian lapisan Model (`ModelTest`),
  berada di `src/test/java`.

## Prasyarat Sistem
- Java Development Kit (JDK) sesuai konfigurasi `pom.xml` (`maven.compiler.release`)
- JavaFX 21 (dikelola melalui Maven)
- Apache Maven / IDE (NetBeans, IntelliJ IDEA, atau VS Code)

## Cara Menjalankan Aplikasi & Pengujian
1. Jalankan aplikasi JavaFX menggunakan Maven:

   ```
   mvn clean javafx:run
   ```

   (atau jalankan kelas `Launcher` dari IDE). Login: `admin` / `1234`.
2. Jalankan pengujian lapisan Model (`ModelTest.java`) dengan opsi VM `-ea`
   (*Enable Assertions*). Dari IDE: tambahkan `-ea` pada VM Options lalu Run File. Dari terminal:

   ```
   mvn clean test-compile
   java -ea -cp target/classes:target/test-classes com.mycompany.sistempengelolaanpersediaanfarmasi.test.ModelTest
   ```

   (di Windows gunakan `;` sebagai pengganti `:` pada classpath). Seluruh 6 test case harus mencetak `[PASS]`.
