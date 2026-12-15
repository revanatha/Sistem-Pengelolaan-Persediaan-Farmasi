/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi.controller;

/**
 *
 * @author Talitha Reva Nabila
 */
import com.mycompany.sistempengelolaanpersediaanfarmasi.model.Apotek;
import com.mycompany.sistempengelolaanpersediaanfarmasi.model.AlatKesehatan;
import com.mycompany.sistempengelolaanpersediaanfarmasi.model.Kosmetik;
import com.mycompany.sistempengelolaanpersediaanfarmasi.model.Obat;
import com.mycompany.sistempengelolaanpersediaanfarmasi.model.ProdukFarmasi;
import com.mycompany.sistempengelolaanpersediaanfarmasi.model.ProdukTidakDitemukanException;
import com.mycompany.sistempengelolaanpersediaanfarmasi.model.Supplier;
import com.mycompany.sistempengelolaanpersediaanfarmasi.view.DialogHelper;
import java.io.IOException;
import java.util.*;
import javafx.scene.input.*;
import javafx.scene.control.*;
import javafx.fxml.FXML;
import java.time.LocalDate;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert.AlertType;

public class DashboardController {
    private static final String STYLE_ERROR_BORDER = "-fx-border-color: #dc2626;";
    private static final String STYLE_NORMAL = "";
    private static final String PREFIX_PETUGAS = "Petugas: ";
    private static final String PESAN_WAJIB_DIISI = "Kolom ini wajib diisi.";
    private static final String PESAN_HARGA_ANGKA = "Harga harus berupa angka.";
    private static final String PESAN_STOK_ANGKA = "Stok harus berupa angka bulat.";
    private static final String PESAN_JUMLAH_ANGKA = "Jumlah restock harus berupa angka bulat.";
    private static final String JUDUL_TIPE_DATA = "Kesalahan Tipe Data";
    private static final String JUDUL_ATURAN_BISNIS = "Aturan Bisnis Dilanggar";
    private static final String JUDUL_BELUM_DIPILIH = "Belum Dipilih";
    private static final String JUDUL_KESALAHAN_FILE = "Kesalahan File";
    private static final String JUDUL_RESTOCK_CEPAT = "Restock Cepat";
    private static final List<String> OPSI_LOKASI_RAK = List.of("Rak A (Obat Umum)", "Rak B (Obat Keras)",
                                               "Rak C (Alat Kesehatan)", "Rak D (Kosmetik)", "Rak Pendingin");
    
    private Apotek apotek;
    private Runnable onLogoutCallback;
    
    private final List<Integer> indeksTampil = new ArrayList<>();
    private final List<Supplier> cacheSupplier = new ArrayList<>();
    
    @FXML private Label lblJudulApotek;
    @FXML private Label lblPetugasAktif;
    @FXML private Label lblStatusBar;
    @FXML private Label lblStatistik;
    
    @FXML private ToggleGroup tgJenisProduk;
    @FXML private RadioButton rbObat;
    @FXML private RadioButton rbAlkes;
    @FXML private RadioButton rbKosmetik;
    
    @FXML private TextField tfIdProduk;
    @FXML private Label lblErrorId;
    @FXML private TextField tfNamaProduk;
    @FXML private Label lblErrorNama;
    @FXML private TextField tfHarga;
    @FXML private Label lblErrorHarga;
    @FXML private TextField tfStok;
    @FXML private Label lblErrorStok;
    @FXML private DatePicker dpExpired;
    @FXML private Label lblErrorExpired;
    @FXML private ComboBox<String> cbLokasiRak;
    @FXML private Label lblErrorLokasi;
    @FXML private Label lblKhusus1;
    @FXML private TextField tfKhusus1;
    @FXML private Label lblErrorKhusus1;
    @FXML private Label lblKhusus2;
    @FXML private TextField tfKhusus2;
    @FXML private Label lblErrorKhusus2;
    @FXML private TextArea taCatatan;
    @FXML private CheckBox chkPerluResep;
    
    @FXML private TextField tfCariProduk;
    @FXML private ListView<String> lvProduk;
    
    @FXML private TextField tfIdSupplier;
    @FXML private Label lblErrorIdSupplier;
    @FXML private TextField tfNamaSupplier;
    @FXML private Label lblErrorNamaSupplier;
    @FXML private TextField tfKontak;
    @FXML private Label lblErrorKontak;
    @FXML private CheckBox chkVerifikasi;
    @FXML private Label lblErrorVerifikasi;
    @FXML private ListView<String> lvSupplier;
    
    @FXML private ComboBox<String> cbSupplierRestock;
    @FXML private ComboBox<String> cbProdukRestock;
    @FXML private TextField tfJumlahRestock;
    @FXML private Label lblErrorRestock;
    @FXML private TextArea taLogRestock;
    
    @FXML
    public void initialize() {
        cbLokasiRak.getItems().addAll(OPSI_LOKASI_RAK);
        dpExpired.setValue(null);
    }
    
    public void initData(Apotek apotek, String namaPetugas, Runnable onLogout) {
        this.apotek = apotek;
        this.onLogoutCallback = onLogout;

        lblJudulApotek.setText(apotek.getNamaApotek().toUpperCase());
        lblPetugasAktif.setText(PREFIX_PETUGAS + namaPetugas);
        refreshSemuaTampilan();
    }
    
    @FXML
    private void handlePilihJenis(ActionEvent event) {
        perbaruiFormJenis();
    }
    
    private void perbaruiFormJenis() {
        if (rbObat.isSelected()) {
            aturFieldKhusus("Dosis:", "Contoh: 500mg", "Jenis Obat:", "Contoh: Tablet", true);
        } else if (rbAlkes.isSelected()) {
            aturFieldKhusus("Kategori Alat:", "Contoh: Diagnostik", "-", "Tidak diperlukan", false);
        } else {
            aturFieldKhusus("Jenis Kulit:", "Contoh: Berminyak", "Area Penggunaan:", "Contoh: Wajah", true);
        }
        lblErrorKhusus1.setText("");
        lblErrorKhusus2.setText("");
        tfKhusus1.setStyle(STYLE_NORMAL);
        tfKhusus2.setStyle(STYLE_NORMAL);
    }
    
    private void aturFieldKhusus(String label1, String prompt1, String label2, String prompt2, boolean field2Aktif) {
        lblKhusus1.setText(label1);
        tfKhusus1.setPromptText(prompt1);
        lblKhusus2.setText(label2);
        tfKhusus2.setPromptText(prompt2);
        if (!field2Aktif) {
            tfKhusus2.clear();
        }
        tfKhusus2.setDisable(!field2Aktif);
    }
    
    @FXML
    private void handleTambahProduk(ActionEvent event) {
        prosesTambahProduk();
    }
    
    @FXML
    private void handleResetProduk(ActionEvent event) {
        resetFormProduk();
        lblStatusBar.setText("Form produk dibersihkan.");
    }
    
    @FXML
    private void handleKeyFormProduk(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            prosesTambahProduk();
        }
    }
    
     private void prosesTambahProduk() {
        bersihkanErrorProduk();
        
        if (!validasiFormProduk()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Gagal",
                    "Data Produk Belum Lengkap",
                    "Periksa kembali kolom yang ditandai warna merah sebelum menyimpan.");
            return;
        }
        
        try {
            ProdukFarmasi produkBaru = buatProdukDariForm();
            apotek.tambahProduk(produkBaru);
            String nama = produkBaru.getNamaProduk();
            
            resetFormProduk();
            refreshSemuaTampilan();
            lblStatusBar.setText("Produk \"" + nama + "\" berhasil ditambahkan.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Berhasil",
                    "Produk \"" + nama + "\" berhasil ditambahkan ke " + apotek.getNamaApotek() + ".");
        } catch (NumberFormatException e) {
            setErrorField(tfHarga, lblErrorHarga, PESAN_HARGA_ANGKA);
            setErrorField(tfStok, lblErrorStok, PESAN_STOK_ANGKA);
            DialogHelper.tampilkanAlert(AlertType.ERROR, JUDUL_TIPE_DATA,
                    "NumberFormatException Terdeteksi",
                    "Kolom Harga hanya boleh angka, dan Stok hanya boleh angka bulat.");
        } catch (IllegalArgumentException e) {
            lblStatusBar.setText("Gagal: " + e.getMessage());
            DialogHelper.tampilkanAlert(AlertType.ERROR, JUDUL_ATURAN_BISNIS,
                    "Data Tidak Memenuhi Ketentuan", e.getMessage());
        }
    }
    
    private boolean validasiFormProduk() {
        boolean valid = periksaWajibIsi(tfIdProduk, lblErrorId, "ID produk wajib diisi.");
        valid &= periksaWajibIsi(tfNamaProduk, lblErrorNama, "Nama produk wajib diisi.");
        valid &= periksaWajibIsi(tfHarga, lblErrorHarga, "Harga wajib diisi.");
        valid &= periksaWajibIsi(tfStok, lblErrorStok, "Stok wajib diisi.");
        
        if (dpExpired.getValue() == null) {
            setErrorField(dpExpired, lblErrorExpired, "Tanggal kedaluwarsa wajib dipilih.");
            valid = false;
        }
        if (cbLokasiRak.getValue() == null) {
            setErrorField(cbLokasiRak, lblErrorLokasi, "Silakan pilih lokasi rak.");
            valid = false;
        }
        
        valid &= periksaWajibIsi(tfKhusus1, lblErrorKhusus1, PESAN_WAJIB_DIISI);
        if (!rbAlkes.isSelected()) {
            valid &= periksaWajibIsi(tfKhusus2, lblErrorKhusus2, PESAN_WAJIB_DIISI);
        }
        return valid;
    }
    
    private ProdukFarmasi buatProdukDariForm() {
        String id = tfIdProduk.getText().trim().toUpperCase();
        String nama = tfNamaProduk.getText().trim();
        double harga = Double.parseDouble(tfHarga.getText().trim());
        int stok = Integer.parseInt(tfStok.getText().trim());
        String expired = dpExpired.getValue().toString();
        String khusus1 = tfKhusus1.getText().trim();
        String khusus2 = tfKhusus2.getText().trim();
        
        ProdukFarmasi produk;
        if (rbObat.isSelected()) {
            produk = new Obat(id, nama, harga, stok, expired, khusus1, khusus2);
        } else if (rbAlkes.isSelected()) {
            produk = new AlatKesehatan(id, nama, harga, stok, expired, khusus1);
        } else {
            produk = new Kosmetik(id, nama, harga, stok, expired, khusus1, khusus2);
        }
        
        produk.setLokasiRak(cbLokasiRak.getValue());
        produk.setCatatan(taCatatan.getText().trim());
        produk.setPerluResep(chkPerluResep.isSelected());
        return produk;
    }
    
    @FXML
    private void handleLiveSearch(KeyEvent event) {
        muatListProduk(tfCariProduk.getText());
        lblStatusBar.setText("Filter aktif: \"" + tfCariProduk.getText() + "\"");
    }
    
    @FXML
    private void handleKlikDaftarProduk(MouseEvent event) {
        ProdukFarmasi terpilih = getProdukTerpilih();
        if (terpilih == null) {
            return;
        }
        
        if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Detail Produk",
                    terpilih.getNamaProduk(), terpilih.getDetailLengkap());
        } else if (event.getButton() == MouseButton.SECONDARY) {
            lblStatusBar.setText(String.format(
                    "Klik kanan pada '%s' di koordinat (%.0f, %.0f) - gunakan tombol di bawah untuk Restock/Hapus.",
                    terpilih.getNamaProduk(), event.getX(), event.getY()));
        }
    }
    
    @FXML
    private void handleCariExact(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Cari Produk (Exact)", "Pencarian Nama Tepat",
                "Masukkan nama lengkap produk:", "");

        hasil.ifPresent(namaCari -> {
            if (namaCari.trim().isEmpty()) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Input Kosong",
                        "Nama pencarian tidak boleh kosong.");
                return;
            }
            try {
                ProdukFarmasi ditemukan = apotek.cariProdukObjek(namaCari);
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Produk Ditemukan",
                        ditemukan.getNamaProduk(), ditemukan.getDetailLengkap());
            } catch (ProdukTidakDitemukanException e) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Tidak Ditemukan",
                        "Custom Exception Tertangkap", e.getMessage());
            }
        });
    }
    
    @FXML
    private void handleHapusProduk(ActionEvent event) {
        int idxList = lvProduk.getSelectionModel().getSelectedIndex();
        if (idxList < 0) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, JUDUL_BELUM_DIPILIH,
                    "Pilih produk yang ingin dihapus dari daftar terlebih dahulu.");
            return;
        }
        
        int idxAsli = indeksTampil.get(idxList);
        ProdukFarmasi target = apotek.getProdukByIndex(idxAsli);

        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Penghapusan",
                "Hapus Produk: " + target.getNamaProduk(),
                "Apakah Anda yakin ingin menghapus produk ini secara permanen?");
        
         if (setuju) {
            try {
                apotek.hapusProduk(idxAsli);
                refreshSemuaTampilan();
                lblStatusBar.setText("Produk \"" + target.getNamaProduk() + "\" telah dihapus.");
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Terhapus",
                        "Data produk berhasil dihapus.");
            } catch (IndexOutOfBoundsException e) {
                DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Menghapus", e.getMessage());
            }
        } else {
            lblStatusBar.setText("Penghapusan dibatalkan.");
        }
    }
    
     @FXML
    private void handleDaftarSupplier(ActionEvent event) {
        bersihkanErrorSupplier();
        
        if (!validasiFormSupplier()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Supplier Gagal",
                    "Periksa kembali kolom ID, Nama, Kontak, dan centang verifikasi.");
            return;
        }
        
        try {
            String id = tfIdSupplier.getText().trim().toUpperCase();
            String nama = tfNamaSupplier.getText().trim();
            String kontak = tfKontak.getText().trim();
            
            apotek.tambahSupplier(new Supplier(id, nama, kontak));
            resetFormSupplier();
            refreshSemuaTampilan();
            lblStatusBar.setText("Supplier baru terdaftar: " + nama + " (" + id + ")");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Pendaftaran Sukses",
                    "Supplier " + nama + " berhasil didaftarkan.");
        } catch (IllegalArgumentException e) {
            lblStatusBar.setText("Gagal: " + e.getMessage());
            DialogHelper.tampilkanAlert(AlertType.ERROR, JUDUL_ATURAN_BISNIS,
                    "Gagal Mendaftarkan Supplier", e.getMessage());
        }
    }
    
    @FXML
    private void handleResetSupplier(ActionEvent event) {
        resetFormSupplier();
        lblStatusBar.setText("Form supplier dibersihkan.");
    }
    
    private boolean validasiFormSupplier() {
        boolean valid = periksaWajibIsi(tfIdSupplier, lblErrorIdSupplier, "ID supplier wajib diisi.");
        valid &= periksaWajibIsi(tfNamaSupplier, lblErrorNamaSupplier, "Nama supplier wajib diisi.");
        valid &= periksaWajibIsi(tfKontak, lblErrorKontak, "No. kontak wajib diisi.");
        if (!chkVerifikasi.isSelected()) {
            lblErrorVerifikasi.setText("Centang untuk menyatakan data sudah diverifikasi.");
            valid = false;
        }
        return valid;
    }
    
    @FXML
    private void handleRestockCepat(ActionEvent event) {
        ProdukFarmasi terpilih = getProdukTerpilih();
        if (terpilih == null) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, JUDUL_BELUM_DIPILIH,
                    "Pilih produk pada daftar terlebih dahulu sebelum restock.");
            return;
        }
        
        if (cacheSupplier.isEmpty()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Supplier Kosong",
                    "Belum ada supplier. Daftarkan supplier di tab Manajemen Supplier.");
            return;
        }
        
        List<String> opsiSupplier = buatOpsiSupplier();
        Optional<String> pilihanSupplier = DialogHelper.tampilkanPilihan(
                JUDUL_RESTOCK_CEPAT, "Produk: " + terpilih.getNamaProduk(),
                "Pilih supplier:", opsiSupplier.get(0), opsiSupplier);
        if (pilihanSupplier.isEmpty()) {
            lblStatusBar.setText("Restock dibatalkan.");
            return;
        }
        
        Optional<String> inputJumlah = DialogHelper.tampilkanInputTeks(
                JUDUL_RESTOCK_CEPAT, "Produk: " + terpilih.getNamaProduk(),
                "Jumlah barang masuk:", "10");
        if (inputJumlah.isEmpty()) {
            lblStatusBar.setText("Restock dibatalkan.");
            return;
        }
        
        try {
            int jumlah = Integer.parseInt(inputJumlah.get().trim());
            Supplier supplier = cacheSupplier.get(opsiSupplier.indexOf(pilihanSupplier.get()));
            jalankanRestock(supplier, terpilih, jumlah);
        } catch (NumberFormatException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, JUDUL_TIPE_DATA, PESAN_JUMLAH_ANGKA);
        } catch (IllegalArgumentException e) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Input Tidak Valid", e.getMessage());
        }
    }
    
    @FXML
    private void handleProsesRestock(ActionEvent event) {
        bersihkanErrorRestock();

        int idxSupplier = cbSupplierRestock.getSelectionModel().getSelectedIndex();
        int idxProduk = cbProdukRestock.getSelectionModel().getSelectedIndex();
        String teksJumlah = tfJumlahRestock.getText().trim();
        
        if (idxSupplier < 0 || idxProduk < 0 || teksJumlah.isEmpty()) {
            if (idxSupplier < 0) {
                cbSupplierRestock.setStyle(STYLE_ERROR_BORDER);
            }
            if (idxProduk < 0) {
                cbProdukRestock.setStyle(STYLE_ERROR_BORDER);
            }
            if (teksJumlah.isEmpty()) {
                tfJumlahRestock.setStyle(STYLE_ERROR_BORDER);
            }
            lblErrorRestock.setText("Lengkapi supplier, produk, dan jumlah masuk.");
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Form Belum Lengkap",
                    "Pilih supplier, produk, dan isi jumlah barang masuk.");
            return;
        }
        
        try {
            int jumlah = Integer.parseInt(teksJumlah);
            jalankanRestock(cacheSupplier.get(idxSupplier), apotek.getProdukByIndex(idxProduk), jumlah);
            tfJumlahRestock.clear();
        } catch (NumberFormatException e) {
            tfJumlahRestock.setStyle(STYLE_ERROR_BORDER);
            lblErrorRestock.setText(PESAN_JUMLAH_ANGKA);
            DialogHelper.tampilkanAlert(AlertType.ERROR, JUDUL_TIPE_DATA,
                    "Jumlah restock hanya boleh diisi angka bulat.");
        } catch (IllegalArgumentException e) {
            tfJumlahRestock.setStyle(STYLE_ERROR_BORDER);
            lblErrorRestock.setText(e.getMessage());
            DialogHelper.tampilkanAlert(AlertType.WARNING, JUDUL_ATURAN_BISNIS, e.getMessage());
        }
    }
    
    @FXML
    private void handleMuatLog(ActionEvent event) {
        muatLogRestock();
        lblStatusBar.setText("File " + Apotek.NAMA_FILE_LOG + " berhasil dimuat ulang.");
    }
    
    private void jalankanRestock(Supplier supplier, ProdukFarmasi produk, int jumlah) {
        try {
            String nota = apotek.prosesRestock(supplier, produk, jumlah);
            refreshSemuaTampilan();
            lblStatusBar.setText("Restock " + produk.getNamaProduk() + " +" + jumlah + " dari " + supplier.getNamaSupplier() + ".");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Nota Restock", "Restock Berhasil", nota);
        } catch (IOException e) {
            refreshSemuaTampilan();
            DialogHelper.tampilkanAlert(AlertType.ERROR, JUDUL_KESALAHAN_FILE,
                    "Riwayat Restock Gagal Dicatat",
                    "Stok sudah diperbarui, tetapi log gagal ditulis ke " + Apotek.NAMA_FILE_LOG + ": " + e.getMessage());
        }
    }
    
    @FXML
    private void handleUbahNamaApotek(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Ubah Nama Apotek", "Pembaruan Identitas Sistem",
                "Masukkan nama apotek baru:", apotek.getNamaApotek());

        hasil.ifPresent(namaBaru -> {
            try {
                apotek.setNamaApotek(namaBaru);
                lblJudulApotek.setText(apotek.getNamaApotek().toUpperCase());
                lblStatusBar.setText("Nama apotek diubah menjadi: " + apotek.getNamaApotek());
            } catch (IllegalArgumentException e) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Nama Tidak Valid", e.getMessage());
            }
        });
    }
    
    @FXML
    private void handleSimpanData(ActionEvent event) {
        if (simpanData()) {
            lblStatusBar.setText("Data apotek berhasil disimpan ke " + Apotek.NAMA_FILE_DATA + ".");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Penyimpanan Berhasil",
                    "Seluruh data produk dan supplier telah diserialisasi ke " + Apotek.NAMA_FILE_DATA + ".");
        }
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Logout", "Keluar dari Dashboard",
                "Data akan disimpan otomatis sebelum kembali ke halaman Login. Lanjutkan?");
        if (setuju && simpanData() && onLogoutCallback != null) {
            onLogoutCallback.run();
        }
    }
    
    private boolean simpanData() {
        try {
            apotek.simpanDataKeFile();
            return true;
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, JUDUL_KESALAHAN_FILE,
                    "Gagal Menyimpan Data", e.getMessage());
            return false;
        }
    }
    
    private void muatLogRestock() {
        try {
            taLogRestock.setText(apotek.getLogRestockTeks());
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, JUDUL_KESALAHAN_FILE,
                    "Gagal Membaca Log Restock", e.getMessage());
        }
    }
    
     private void refreshSemuaTampilan() {
        muatListProduk(tfCariProduk.getText());

        cacheSupplier.clear();
        cacheSupplier.addAll(apotek.getDaftarSupplier());

        lvSupplier.getItems().clear();
        for (Supplier s : cacheSupplier) {
            lvSupplier.getItems().add(s.getIdSupplier() + " - " + s.getNamaSupplier() + " (" + s.getNoKontak() + ")");
        }
        cbSupplierRestock.getItems().setAll(buatOpsiSupplier());

        cbProdukRestock.getItems().clear();
        for (ProdukFarmasi p : apotek.getDaftarProduk()) {
            cbProdukRestock.getItems().add(p.getIdProduk() + " - " + p.getNamaProduk() + " (stok " + p.getStok() + ")");
        }
        
        muatLogRestock();
        lblStatistik.setText("Produk: " + apotek.getJumlahProduk()
                + " | Total Stok: " + apotek.getTotalStok()
                + " | Supplier: " + apotek.getJumlahSupplier());
    }
     
    private List<String> buatOpsiSupplier() {
        List<String> opsi = new ArrayList<>();
        for (Supplier s : cacheSupplier) {
            opsi.add(s.getIdSupplier() + " - " + s.getNamaSupplier());
        }
        return opsi;
    }
     
    private void muatListProduk(String filter) {
        lvProduk.getItems().clear();
        indeksTampil.clear();

        String kunci = (filter == null) ? "" : filter.trim().toLowerCase();
        List<ProdukFarmasi> semua = apotek.getDaftarProduk();

        for (int i = 0; i < semua.size(); i++) {
            ProdukFarmasi p = semua.get(i);
            if (kunci.isEmpty() || p.getNamaProduk().toLowerCase().contains(kunci)) {
                lvProduk.getItems().add((indeksTampil.size() + 1) + ". [" + p.getIdProduk() + "] "
                        + p.getNamaProduk() + " | Stok: " + p.getStok() + " | " + p.getLokasiRak());
                indeksTampil.add(i);
            }
        }
    }
    
     private boolean periksaWajibIsi(TextInputControl field, Label labelError, String pesan) {
        if (field.getText().trim().isEmpty()) {
            setErrorField(field, labelError, pesan);
            return false;
        }
        return true;
    }
    
    private ProdukFarmasi getProdukTerpilih() {
        int idxList = lvProduk.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            return null;
        }
        return apotek.getProdukByIndex(indeksTampil.get(idxList));
    }

    private void setErrorField(Control field, Label labelError, String pesan) {
        field.setStyle(STYLE_ERROR_BORDER);
        labelError.setText(pesan);
    }
    
    private void bersihkanErrorProduk() {
         tfIdProduk.setStyle(STYLE_NORMAL);      lblErrorId.setText("");
        tfNamaProduk.setStyle(STYLE_NORMAL);    lblErrorNama.setText("");
        tfHarga.setStyle(STYLE_NORMAL);         lblErrorHarga.setText("");
        tfStok.setStyle(STYLE_NORMAL);          lblErrorStok.setText("");
        dpExpired.setStyle(STYLE_NORMAL);       lblErrorExpired.setText("");
        cbLokasiRak.setStyle(STYLE_NORMAL);     lblErrorLokasi.setText("");
        tfKhusus1.setStyle(STYLE_NORMAL);       lblErrorKhusus1.setText("");
        tfKhusus2.setStyle(STYLE_NORMAL);       lblErrorKhusus2.setText("");
    }
    
    private void resetFormProduk() {
        tfIdProduk.clear();
        tfNamaProduk.clear();
        tfHarga.clear();
        tfStok.clear();
        dpExpired.setValue(null);
        cbLokasiRak.setValue(null);
        tfKhusus1.clear();
        tfKhusus2.clear();
        taCatatan.clear();
        chkPerluResep.setSelected(false);
        rbObat.setSelected(true);
        perbaruiFormJenis();
        bersihkanErrorProduk();
    }

    private void bersihkanErrorSupplier() {
        tfIdSupplier.setStyle(STYLE_NORMAL);    lblErrorIdSupplier.setText("");
        tfNamaSupplier.setStyle(STYLE_NORMAL);  lblErrorNamaSupplier.setText("");
        tfKontak.setStyle(STYLE_NORMAL);        lblErrorKontak.setText("");
        lblErrorVerifikasi.setText("");
    }
    
    private void bersihkanErrorRestock() {
        lblErrorRestock.setText("");
        cbSupplierRestock.setStyle(STYLE_NORMAL);
        cbProdukRestock.setStyle(STYLE_NORMAL);
        tfJumlahRestock.setStyle(STYLE_NORMAL);
    }
    
    private void resetFormSupplier() {
        tfIdSupplier.clear();
        tfNamaSupplier.clear();
        tfKontak.clear();
        chkVerifikasi.setSelected(false);
        bersihkanErrorSupplier();
    }
}