/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi.controller;

/**
 *
 * @author Talitha Reva Nabila
 */

import java.util.*;
import javafx.scene.input.*;
import javafx.scene.control.*;
import javafx.fxml.FXML;
import java.time.LocalDate;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert.AlertType;

public class DashboardController {
    private static final String STYLE_ERROR_BORDER = "-fx-border-color: #dc2626;";
    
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
        cbLokasiRak.getItems().addAll("Rak A (Obat Umum)", "Rak B (Obat Keras)", "Rak C (Alat Kesehatan)",
                "Rak D (Kosmetik)", "Rak Pendingin");
        dpExpired.setValue(null);
    }
    
    public void initData(Apotek apotek, String namaPetugas, Runnable onLogout) {
        this.apotek = apotek;
        this.onLogoutCallback = onLogout;

        lblJudulApotek.setText(apotek.getNamaApotek().toUpperCase());
        lblPetugasAktif.setText("Petugas: " + namaPetugas);
        refreshSemuaTampilan();
    }
    
    @FXML
    private void handlePilihJenis(ActionEvent event) {
        if (rbObat.isSelected()) {
            lblKhusus1.setText("Dosis:");
            tfKhusus1.setPromptText("Contoh: 500mg");
            lblKhusus2.setText("Jenis Obat:");
            tfKhusus2.setPromptText("Contoh: Tablet");
            tfKhusus2.setDisable(false);
        } else if (rbAlkes.isSelected()) {
            lblKhusus1.setText("Kategori Alat:");
            tfKhusus1.setPromptText("Contoh: Diagnostik");
            lblKhusus2.setText("-");
            tfKhusus2.clear();
            tfKhusus2.setPromptText("Tidak diperlukan");
            tfKhusus2.setDisable(true);
        } else {
            lblKhusus1.setText("Jenis Kulit:");
            tfKhusus1.setPromptText("Contoh: Berminyak");
            lblKhusus2.setText("Area Penggunaan:");
            tfKhusus2.setPromptText("Contoh: Wajah");
            tfKhusus2.setDisable(false);
        }
        lblErrorKhusus1.setText("");
        lblErrorKhusus2.setText("");
        tfKhusus1.setStyle("");
        tfKhusus2.setStyle("");
    }
    
    @FXML
    private void handleAksiProduk(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnTambahProduk".equals(sumber.getId())) {
            prosesTambahProduk();
        } else if ("btnResetProduk".equals(sumber.getId())) {
            resetFormProduk();
            lblStatusBar.setText("Form produk dibersihkan.");
        }
    }
    
    @FXML
    private void handleKeyFormProduk(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            prosesTambahProduk();
        }
    }
    
     private void prosesTambahProduk() {
        bersihkanErrorProduk();
        boolean isValid = true;

        String id = tfIdProduk.getText().trim().toUpperCase();
        String nama = tfNamaProduk.getText().trim();
        String teksHarga = tfHarga.getText().trim();
        String teksStok = tfStok.getText().trim();
        LocalDate expired = dpExpired.getValue();
        String lokasi = cbLokasiRak.getValue();
        String khusus1 = tfKhusus1.getText().trim();
        String khusus2 = tfKhusus2.getText().trim();
        
        if (id.isEmpty()) {
            setErrorField(tfIdProduk, lblErrorId, "ID produk wajib diisi.");
            isValid = false;
        } else if (!id.matches("[A-Z]{2}\\d{3}")) {
            setErrorField(tfIdProduk, lblErrorId, "Format ID: 2 huruf + 3 angka (contoh: OB003).");
            isValid = false;
        } else if (apotek.isIdProdukTerdaftar(id)) {
            setErrorField(tfIdProduk, lblErrorId, "ID " + id + " sudah terdaftar (duplikasi ditolak).");
            isValid = false;
        }
        
        if (nama.isEmpty()) {
            setErrorField(tfNamaProduk, lblErrorNama, "Nama produk wajib diisi.");
            isValid = false;
        } else if (nama.length() < 3) {
            setErrorField(tfNamaProduk, lblErrorNama, "Nama produk minimal 3 karakter.");
            isValid = false;
        }

        if (teksHarga.isEmpty()) {
            setErrorField(tfHarga, lblErrorHarga, "Harga wajib diisi.");
            isValid = false;
        }
        if (teksStok.isEmpty()) {
            setErrorField(tfStok, lblErrorStok, "Stok wajib diisi.");
            isValid = false;
        }
        
        if (expired == null) {
            setErrorField(dpExpired, lblErrorExpired, "Tanggal kedaluwarsa wajib dipilih.");
            isValid = false;
        } else if (!expired.isAfter(LocalDate.now())) {
            setErrorField(dpExpired, lblErrorExpired, "Produk sudah/akan kedaluwarsa hari ini, tidak dapat ditambahkan.");
            isValid = false;
        }
        
        if (lokasi == null) {
            setErrorField(cbLokasiRak, lblErrorLokasi, "Silakan pilih lokasi rak.");
            isValid = false;
        }

        if (khusus1.isEmpty()) {
            setErrorField(tfKhusus1, lblErrorKhusus1, "Kolom ini wajib diisi.");
            isValid = false;
        }
        if (!rbAlkes.isSelected() && khusus2.isEmpty()) {
            setErrorField(tfKhusus2, lblErrorKhusus2, "Kolom ini wajib diisi.");
            isValid = false;
        }
        
        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Gagal",
                    "Data Produk Belum Lengkap",
                    "Periksa kembali kolom yang ditandai warna merah sebelum menyimpan.");
            return;
        }
        
        try {
            double harga = Double.parseDouble(teksHarga);
            int stok = Integer.parseInt(teksStok);

            if (harga <= 0) {
                throw new IllegalArgumentException("Harga harus lebih dari 0.");
            }
            if (stok < 0) {
                throw new IllegalArgumentException("Stok tidak boleh negatif.");
            }
            
            ProdukFarmasi produkBaru;
            if (rbObat.isSelected()) {
                produkBaru = new Obat(id, nama, harga, stok, expired.toString(), khusus1, khusus2);
            } else if (rbAlkes.isSelected()) {
                produkBaru = new AlatKesehatan(id, nama, harga, stok, expired.toString(), khusus1);
            } else {
                produkBaru = new Kosmetik(id, nama, harga, stok, expired.toString(), khusus1, khusus2);
            }
            
            produkBaru.setLokasiRak(lokasi);
            produkBaru.setCatatan(taCatatan.getText().trim());
            produkBaru.setPerluResep(chkPerluResep.isSelected());

            apotek.tambahProduk(produkBaru);
            resetFormProduk();
            refreshSemuaTampilan();
            
            lblStatusBar.setText("Produk \"" + nama + "\" berhasil ditambahkan.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Berhasil",
                    "Produk \"" + nama + "\" berhasil ditambahkan ke " + apotek.getNamaApotek() + ".");
            
        } catch (NumberFormatException e) {
            setErrorField(tfHarga, lblErrorHarga, "Harga/stok harus berupa angka.");
            setErrorField(tfStok, lblErrorStok, "Stok harus berupa angka bulat.");
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Tipe Data",
                    "NumberFormatException Terdeteksi",
                    "Kolom Harga hanya boleh angka, dan Stok hanya boleh angka bulat.");
            
        } catch (IllegalArgumentException e) {
            if (e.getMessage().startsWith("Harga")) {
                setErrorField(tfHarga, lblErrorHarga, e.getMessage());
            } else {
                setErrorField(tfStok, lblErrorStok, e.getMessage());
            }
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Aturan Bisnis Dilanggar",
                    "Nilai Di Luar Rentang", e.getMessage());
            
        } catch (Exception e) {    
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Sistem",
                    "Gagal Menambahkan Produk", e.getMessage());
            e.printStackTrace();
        }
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
    private void handleRestockCepat(ActionEvent event) {
        try {
            ProdukFarmasi terpilih = getProdukTerpilih();
            if (terpilih == null) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Dipilih",
                        "Pilih produk pada daftar terlebih dahulu sebelum restock.");
                return;
            }
            
            if (cacheSupplier.isEmpty()) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Supplier Kosong",
                        "Belum ada supplier. Daftarkan supplier di tab Manajemen Supplier.");
                return;
            }
            
            List<String> opsiSupplier = new ArrayList<>();
            for (Supplier s : cacheSupplier) {
                opsiSupplier.add(s.getIdSupplier() + " - " + s.getNamaSupplier());
            }

            Optional<String> pilihanSupplier = DialogHelper.tampilkanPilihan(
                    "Restock Cepat", "Produk: " + terpilih.getNamaProduk(),
                    "Pilih supplier:", opsiSupplier.get(0), opsiSupplier);
            if (pilihanSupplier.isEmpty()) {
                lblStatusBar.setText("Restock dibatalkan.");
                return;
            }
            
            Optional<String> inputJumlah = DialogHelper.tampilkanInputTeks(
                    "Restock Cepat", "Produk: " + terpilih.getNamaProduk(),
                    "Jumlah barang masuk:", "10");
            if (inputJumlah.isEmpty()) {
                lblStatusBar.setText("Restock dibatalkan.");
                return;
            }

            int jumlah = Integer.parseInt(inputJumlah.get().trim());
            if (jumlah <= 0) {
                throw new IllegalArgumentException("Jumlah restock harus lebih dari 0.");
            }
            
            Supplier supplier = cacheSupplier.get(opsiSupplier.indexOf(pilihanSupplier.get()));
            jalankanRestock(supplier, terpilih, jumlah);

        } catch (NumberFormatException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Tipe Data",
                    "Jumlah restock harus berupa angka bulat.");
        } catch (IllegalArgumentException e) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Input Tidak Valid", e.getMessage());
        }
    }
    
    @FXML
    private void handleHapusProduk(ActionEvent event) {
        int idxList = lvProduk.getSelectionModel().getSelectedIndex();
        if (idxList < 0) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Dipilih",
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
    private void handleAksiSupplier(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnResetSupplier".equals(sumber.getId())) {
            resetFormSupplier();
            lblStatusBar.setText("Form supplier dibersihkan.");
            return;
        }

        bersihkanErrorSupplier();
        boolean isValid = true;

        String id = tfIdSupplier.getText().trim().toUpperCase();
        String nama = tfNamaSupplier.getText().trim();
        String kontak = tfKontak.getText().trim();
        
        if (id.isEmpty()) {
            setErrorField(tfIdSupplier, lblErrorIdSupplier, "ID supplier wajib diisi.");
            isValid = false;
        } else if (!id.matches("S\\d{2,3}")) {
            setErrorField(tfIdSupplier, lblErrorIdSupplier, "Format ID: huruf S + 2-3 angka (contoh: S03).");
            isValid = false;
        } else if (apotek.isIdSupplierTerdaftar(id)) {
            setErrorField(tfIdSupplier, lblErrorIdSupplier, "ID " + id + " sudah terdaftar (duplikasi ditolak).");
            isValid = false;
        }
        
        if (nama.isEmpty()) {
            setErrorField(tfNamaSupplier, lblErrorNamaSupplier, "Nama supplier wajib diisi.");
            isValid = false;
        } else if (nama.length() < 3) {
            setErrorField(tfNamaSupplier, lblErrorNamaSupplier, "Nama supplier minimal 3 karakter.");
            isValid = false;
        }
        
        if (kontak.isEmpty()) {
            setErrorField(tfKontak, lblErrorKontak, "No. kontak wajib diisi.");
            isValid = false;
        } else if (!kontak.matches("\\+?[0-9\\-]{7,15}")) {
            setErrorField(tfKontak, lblErrorKontak, "Format kontak tidak valid (7-15 digit, contoh: 0721-445566).");
            isValid = false;
        }
        
        if (!chkVerifikasi.isSelected()) {
            lblErrorVerifikasi.setText("Centang untuk menyatakan data sudah diverifikasi.");
            isValid = false;
        }

        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Supplier Gagal",
                    "Periksa kembali kolom ID, Nama, Kontak, dan centang verifikasi.");
            return;
        }
        
        try {
            apotek.tambahSupplier(new Supplier(id, nama, kontak));
            resetFormSupplier();
            refreshSemuaTampilan();
            lblStatusBar.setText("Supplier baru terdaftar: " + nama + " (" + id + ")");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Pendaftaran Sukses",
                    "Supplier " + nama + " berhasil didaftarkan.");
        } catch (Exception e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Sistem",
                    "Gagal Mendaftarkan Supplier", e.getMessage());
            e.printStackTrace();
        }
    }
    
     @FXML
    private void handleProsesRestock(ActionEvent event) {
        lblErrorRestock.setText("");
        cbSupplierRestock.setStyle("");
        cbProdukRestock.setStyle("");
        tfJumlahRestock.setStyle("");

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
            if (jumlah <= 0) {
                throw new IllegalArgumentException("Jumlah restock harus lebih dari 0.");
            }
            Supplier supplier = cacheSupplier.get(idxSupplier);
            ProdukFarmasi produk = apotek.getProdukByIndex(idxProduk);
            jalankanRestock(supplier, produk, jumlah);
            tfJumlahRestock.clear();
        } catch (NumberFormatException e) {
            tfJumlahRestock.setStyle(STYLE_ERROR_BORDER);
            lblErrorRestock.setText("Jumlah harus berupa angka bulat.");
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Tipe Data",
                    "Jumlah restock hanya boleh diisi angka bulat.");
        } catch (IllegalArgumentException e) {
            tfJumlahRestock.setStyle(STYLE_ERROR_BORDER);
            lblErrorRestock.setText(e.getMessage());
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Aturan Bisnis Dilanggar", e.getMessage());
        } catch (Exception e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Sistem",
                    "Gagal Memproses Restock", e.getMessage());
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleMuatLog(ActionEvent event) {
        taLogRestock.setText(apotek.getLogRestockTeks());
        lblStatusBar.setText("File log_restock.txt berhasil dimuat ulang.");
    }
    
    private void jalankanRestock(Supplier supplier, ProdukFarmasi produk, int jumlah) {
        String nota = ProsesRestock.eksekusiRestockGUI(supplier, produk, jumlah);
        refreshSemuaTampilan();
        lblStatusBar.setText("Restock " + produk.getNamaProduk() + " +" + jumlah + " dari " + supplier.getNamaSupplier() + ".");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Nota Restock", "Restock Berhasil", nota);
    }
    
    @FXML
    private void handleUbahNamaApotek(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Ubah Nama Apotek", "Pembaruan Identitas Sistem",
                "Masukkan nama apotek baru:", apotek.getNamaApotek());

        hasil.ifPresent(namaBaru -> {
            if (namaBaru.trim().length() < 3) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Nama Terlalu Pendek",
                        "Nama apotek minimal 3 karakter.");
            } else {
                apotek.setNamaApotek(namaBaru.trim());
                lblJudulApotek.setText(apotek.getNamaApotek().toUpperCase());
                lblStatusBar.setText("Nama apotek diubah menjadi: " + namaBaru.trim());
            }
        });
    }
    
    @FXML
    private void handleSimpanData(ActionEvent event) {
        apotek.simpanDataKeFile();
        lblStatusBar.setText("Data apotek berhasil disimpan ke data_apotek.dat.");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Penyimpanan Berhasil",
                "Seluruh data produk dan supplier telah diserialisasi ke data_apotek.dat.");
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Logout", "Keluar dari Dashboard",
                "Data akan disimpan otomatis sebelum kembali ke halaman Login. Lanjutkan?");
        if (setuju && onLogoutCallback != null) {
            apotek.simpanDataKeFile();
            onLogoutCallback.run();
        }
    }
    
     private void refreshSemuaTampilan() {
        muatListProduk(tfCariProduk.getText());

        cacheSupplier.clear();
        cacheSupplier.addAll(apotek.getDaftarSupplier());

        lvSupplier.getItems().clear();
        cbSupplierRestock.getItems().clear();
        for (Supplier s : cacheSupplier) {
            lvSupplier.getItems().add(s.getIdSupplier() + " - " + s.getNamaSupplier() + " (" + s.getNoKontak() + ")");
            cbSupplierRestock.getItems().add(s.getIdSupplier() + " - " + s.getNamaSupplier());
        }

        cbProdukRestock.getItems().clear();
        for (ProdukFarmasi p : apotek.getDaftarProduk()) {
            cbProdukRestock.getItems().add(p.getIdProduk() + " - " + p.getNamaProduk() + " (stok " + p.getStok() + ")");
        }
        
        taLogRestock.setText(apotek.getLogRestockTeks());
        lblStatistik.setText("Produk: " + apotek.getJumlahProduk()
                + " | Total Stok: " + apotek.getTotalStok()
                + " | Supplier: " + apotek.getJumlahSupplier());
    }
     
    private void muatListProduk(String filter) {
        lvProduk.getItems().clear();
        indeksTampil.clear();

        String kunci = (filter == null) ? "" : filter.trim().toLowerCase();
        ArrayList<ProdukFarmasi> semua = apotek.getDaftarProduk();

        for (int i = 0; i < semua.size(); i++) {
            ProdukFarmasi p = semua.get(i);
            if (kunci.isEmpty() || p.getNamaProduk().toLowerCase().contains(kunci)) {
                lvProduk.getItems().add((indeksTampil.size() + 1) + ". [" + p.getIdProduk() + "] "
                        + p.getNamaProduk() + " | Stok: " + p.getStok() + " | " + p.getLokasiRak());
                indeksTampil.add(i);
            }
        }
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
        tfIdProduk.setStyle("");      lblErrorId.setText("");
        tfNamaProduk.setStyle("");    lblErrorNama.setText("");
        tfHarga.setStyle("");         lblErrorHarga.setText("");
        tfStok.setStyle("");          lblErrorStok.setText("");
        dpExpired.setStyle("");       lblErrorExpired.setText("");
        cbLokasiRak.setStyle("");     lblErrorLokasi.setText("");
        tfKhusus1.setStyle("");       lblErrorKhusus1.setText("");
        tfKhusus2.setStyle("");       lblErrorKhusus2.setText("");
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
        handlePilihJenis(null);
        bersihkanErrorProduk();
    }

    private void bersihkanErrorSupplier() {
        tfIdSupplier.setStyle("");    lblErrorIdSupplier.setText("");
        tfNamaSupplier.setStyle("");  lblErrorNamaSupplier.setText("");
        tfKontak.setStyle("");        lblErrorKontak.setText("");
        lblErrorVerifikasi.setText("");
    }
    
    private void resetFormSupplier() {
        tfIdSupplier.clear();
        tfNamaSupplier.clear();
        tfKontak.clear();
        chkVerifikasi.setSelected(false);
        bersihkanErrorSupplier();
    }
}