/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistempengelolaanpersediaanfarmasi;

import java.util.ArrayList;
import java.util.List;
import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.Stage; 

/**
 *
 * @author Talitha Reva Nabila
 */

public class SistemPengelolaanPersediaanFarmasi extends Application {

    private Apotek apotek;

    private Stage primaryStage;
    private Scene sceneLogin;
    private Scene sceneDashboard;
    private Scene sceneTambah;
    private Scene sceneRestock;

    private final List<Label> semuaPetugas = new ArrayList<>();
    private final List<Label> semuaStatistik = new ArrayList<>();
    private final List<Label> semuaStatus = new ArrayList<>();
    private String teksPetugas = "Petugas: -";
    private String teksStatistik = "";

    private TextArea taDaftarProduk;
    private TextField tfCari;
    private TextArea taLogRestock;
    private ComboBox<String> cbProdukRestock;
    private ComboBox<String> cbSupplierRestock;
    private final List<Supplier> listSupplier = new ArrayList<>();

    private static final String STYLE_HEADER = "-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #1f3a5f;";
    private static final String STYLE_INFO = "-fx-font-size: 11px; -fx-text-fill: #666666;";
    private static final String STYLE_ERROR = "-fx-font-size: 11px; -fx-text-fill: #dc2626;";
    private static final String STYLE_BTN_LOGIN = "-fx-background-color: #2563eb; -fx-text-fill: white; -fx-font-weight: bold;";
    private static final String STYLE_BTN_LOGIN_HOVER = "-fx-background-color: #1d4ed8; -fx-text-fill: white; -fx-font-weight: bold;";
    private static final String STYLE_BTN_TAMBAH = "-fx-background-color: #16a34a; -fx-text-fill: white; -fx-font-weight: bold;";
    private static final String STYLE_BTN_TAMBAH_HOVER = "-fx-background-color: #15803d; -fx-text-fill: white; -fx-font-weight: bold;";
    private static final String STYLE_NAV_AKTIF = "-fx-background-color: #1f3a5f; -fx-text-fill: white; -fx-font-weight: bold;";
    private static final String STYLE_NAV = "-fx-background-color: white; -fx-text-fill: #1f3a5f; -fx-border-color: #cbd5e1;";

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;

        apotek = new Apotek("Apotek Sehat Sentosa");
        apotek.inisialisasiSistem();
        apotek.muatDataDariFile();
        isiDataAwalJikaKosong();

        sceneLogin = buatSceneLogin();
        sceneDashboard = buatSceneDashboard();
        sceneTambah = buatSceneTambah();
        sceneRestock = buatSceneRestock();

        primaryStage.setTitle("Apotek Sehat Sentosa - Login Petugas");
        primaryStage.setScene(sceneLogin);
        primaryStage.setResizable(false); 
        primaryStage.setMinWidth(420);
        primaryStage.setMinHeight(320);
        primaryStage.centerOnScreen();

        primaryStage.setOnCloseRequest(event -> {
            apotek.simpanDataKeFile();
            System.out.println("Aplikasi ditutup. Data otomatis tersimpan.");
        });

        primaryStage.show();
    }

    private void isiDataAwalJikaKosong() {
        try {
            if (apotek.getJumlahProduk() == 0) {
                apotek.tambahProduk(new Obat("OB001", "Paracetamol", 5000, 100, "2027-12-31", "500mg", "Tablet"));
                apotek.tambahProduk(new Obat("OB002", "Amoxicillin", 12000, 60, "2027-06-30", "500mg", "Kapsul"));
                apotek.tambahProduk(new AlatKesehatan("AK001", "Termometer Digital", 35000, 25, "2030-01-01", "Diagnostik"));
                apotek.tambahProduk(new Kosmetik("KS001", "Sunscreen SPF50", 65000, 30, "2028-03-15", "Semua Jenis", "Wajah"));
                apotek.tambahProduk(new AlatKesehatan("AK002", "Masker Medis", 25000, 200, "2029-05-20", "Pelindung"));
            }
            if (apotek.getJumlahSupplier() == 0) {
                apotek.tambahSupplier(new Supplier("S01", "PT Kimia Farma Trading", "021-5551234"));
                apotek.tambahSupplier(new Supplier("S02", "PBF Sehat Jaya", "0721-445566"));
            }
        } catch (Exception e) {
            System.out.println("[SYSTEM ERROR] Gagal mengisi data awal: " + e.getMessage());
        }
    }

    private Scene buatSceneLogin() {
        VBox rootLogin = new VBox(15);
        rootLogin.setPadding(new Insets(25));
        rootLogin.setAlignment(Pos.CENTER);
        rootLogin.setStyle("-fx-background-color: #f4f6f9;");

        Label lblJudul = new Label("APOTEK SEHAT SENTOSA");
        lblJudul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1f3a5f;");
        Label lblSubjudul = new Label("Silakan login menggunakan akun petugas (admin / 1234)");
        lblSubjudul.setStyle("-fx-font-size: 12px; -fx-text-fill: #555555;");

        GridPane gridForm = new GridPane();
        gridForm.setHgap(10);
        gridForm.setVgap(10);
        gridForm.setAlignment(Pos.CENTER);

        Label lblUser = new Label("Username:");
        TextField tfUsername = new TextField();
        tfUsername.setPromptText("Masukkan username...");
        tfUsername.setPrefWidth(210);

        Label lblPass = new Label("Password:");
        PasswordField pfPassword = new PasswordField();
        pfPassword.setPromptText("Masukkan password...");
        pfPassword.setPrefWidth(210);

        gridForm.add(lblUser, 0, 0);
        gridForm.add(tfUsername, 1, 0);
        gridForm.add(lblPass, 0, 1);
        gridForm.add(pfPassword, 1, 1);

        Label lblInfoLogin = new Label("Tips: Tekan Enter untuk masuk, atau ESC untuk reset form.");
        lblInfoLogin.setStyle(STYLE_INFO);

        Button btnLogin = new Button("Masuk");
        btnLogin.setStyle(STYLE_BTN_LOGIN);
        btnLogin.setPrefWidth(100);

        Button btnReset = new Button("Reset");
        btnReset.setStyle("-fx-background-color: #e2e8f0; -fx-text-fill: #1e293b;");
        btnReset.setPrefWidth(100);

        HBox boxTombol = new HBox(10, btnLogin, btnReset);
        boxTombol.setAlignment(Pos.CENTER);

        rootLogin.getChildren().addAll(lblJudul, lblSubjudul, gridForm, boxTombol, lblInfoLogin);
        Scene scene = new Scene(rootLogin, 420, 300);

        Runnable aksiLogin = () -> {
            String user = tfUsername.getText().trim();
            String pass = pfPassword.getText();

            if (user.equalsIgnoreCase("admin") && pass.equals("1234")) {
                setPetugas("Petugas: " + user);
                perbaruiTampilanProduk();
                setStatus("Berhasil login sebagai " + user + ".");

                primaryStage.setTitle("Apotek Sehat Sentosa - Dashboard Utama");
                primaryStage.setScene(sceneDashboard);
                primaryStage.setResizable(true); 
                primaryStage.setMinWidth(820);
                primaryStage.setMinHeight(540);
                primaryStage.centerOnScreen();

                tfUsername.clear();
                pfPassword.clear();
                lblInfoLogin.setText("Tips: Tekan Enter untuk masuk, atau ESC untuk reset form.");
                lblInfoLogin.setStyle(STYLE_INFO);
            } else {
                lblInfoLogin.setText("Login gagal! Gunakan username 'admin' dan password '1234'.");
                lblInfoLogin.setStyle(STYLE_ERROR);
            }
        };

        btnLogin.setOnAction(event -> aksiLogin.run());
        pfPassword.setOnAction(event -> aksiLogin.run());
        btnReset.setOnAction(event -> {
            tfUsername.clear();
            pfPassword.clear();
            lblInfoLogin.setText("Form login telah dibersihkan.");
            lblInfoLogin.setStyle(STYLE_INFO);
        });

        btnLogin.setOnMouseEntered(event -> btnLogin.setStyle(STYLE_BTN_LOGIN_HOVER));
        btnLogin.setOnMouseExited(event -> btnLogin.setStyle(STYLE_BTN_LOGIN));

        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                tfUsername.clear();
                pfPassword.clear();
                lblInfoLogin.setText("Shortcut [ESC] ditekan: Form direset.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #0284c7;");
            }
        });

        return scene;
    }

    private BorderPane buatKerangka(String judulHalaman, int menuAktif, Region konten) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f4f6f9;");

        HBox navbar = new HBox(15);
        navbar.setPadding(new Insets(12, 20, 12, 20));
        navbar.setAlignment(Pos.CENTER_LEFT);
        navbar.setStyle("-fx-background-color: #1f3a5f;");

        Label lblAppTitle = new Label("APOTEK SEHAT SENTOSA - " + judulHalaman);
        lblAppTitle.setStyle("-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label lblPetugas = new Label(teksPetugas);
        lblPetugas.setStyle("-fx-text-fill: #e2e8f0; -fx-font-size: 13px;");
        semuaPetugas.add(lblPetugas);

        Button btnLogout = new Button("Logout");
        btnLogout.setStyle("-fx-background-color: #ef4444; -fx-text-fill: white; -fx-font-weight: bold;");

        btnLogout.setOnAction(event -> {
            apotek.simpanDataKeFile();
            primaryStage.setTitle("Apotek Sehat Sentosa - Login Petugas");
            primaryStage.setScene(sceneLogin);
            primaryStage.setResizable(false);
            primaryStage.setMinWidth(420);
            primaryStage.setMinHeight(320);
            primaryStage.setWidth(420);
            primaryStage.setHeight(330);
            primaryStage.centerOnScreen();
        });

        navbar.getChildren().addAll(lblAppTitle, spacer, lblPetugas, btnLogout);
        root.setTop(navbar);

        VBox sidebar = new VBox(10);
        sidebar.setPadding(new Insets(15));
        sidebar.setPrefWidth(210);
        sidebar.setStyle("-fx-background-color: #e9eef5; -fx-border-color: #cbd5e1; -fx-border-width: 0 1 0 0;");

        Label lblMenu = new Label("PANEL KONTROL");
        lblMenu.setStyle("-fx-font-weight: bold; -fx-text-fill: #1f3a5f;");

        Button btnNavDaftar = buatTombolNav("Daftar Produk", menuAktif == 0);
        Button btnNavTambah = buatTombolNav("Tambah Produk", menuAktif == 1);
        Button btnNavRestock = buatTombolNav("Restock & Riwayat", menuAktif == 2);

        btnNavDaftar.setOnAction(event -> pindahHalaman(sceneDashboard, "Dashboard Utama"));
        btnNavTambah.setOnAction(event -> pindahHalaman(sceneTambah, "Tambah Produk"));
        btnNavRestock.setOnAction(event -> pindahHalaman(sceneRestock, "Restock & Riwayat"));

        Label lblStatistik = new Label(teksStatistik);
        lblStatistik.setStyle("-fx-font-size: 12px; -fx-text-fill: #334155;");
        semuaStatistik.add(lblStatistik);

        Button btnSimpanFile = new Button("Simpan Data (.dat)");
        btnSimpanFile.setMaxWidth(Double.MAX_VALUE);
        btnSimpanFile.setOnAction(event -> {
            apotek.simpanDataKeFile();
            setStatus("Data produk & supplier berhasil disimpan ke data_apotek.dat.");
        });

        Region spasiSidebar = new Region();
        VBox.setVgrow(spasiSidebar, Priority.ALWAYS);

        sidebar.getChildren().addAll(lblMenu, btnNavDaftar, btnNavTambah, btnNavRestock,
                lblStatistik, spasiSidebar, btnSimpanFile);
        root.setLeft(sidebar);

        root.setCenter(konten);

        HBox statusBar = new HBox();
        statusBar.setPadding(new Insets(8, 15, 8, 15));
        statusBar.setStyle("-fx-background-color: #f1f5f9; -fx-border-color: #cbd5e1; -fx-border-width: 1 0 0 0;");
        Label lblStatus = new Label("Siap digunakan.");
        lblStatus.setStyle("-fx-font-size: 12px; -fx-text-fill: #334155;");
        semuaStatus.add(lblStatus);
        statusBar.getChildren().add(lblStatus);
        root.setBottom(statusBar);

        return root;
    }

    private Scene buatSceneDashboard() {
        Label lblDaftarHeader = new Label("Daftar Produk");
        lblDaftarHeader.setStyle(STYLE_HEADER);

        tfCari = new TextField();
        tfCari.setPromptText("Ketik nama produk untuk Live Search...");
        HBox.setHgrow(tfCari, Priority.ALWAYS);
        Button btnRefresh = new Button("Muat Ulang Daftar");
        HBox barCari = new HBox(10, new Label("Cari Produk:"), tfCari, btnRefresh);
        barCari.setAlignment(Pos.CENTER_LEFT);

        taDaftarProduk = new TextArea();
        taDaftarProduk.setEditable(false);
        taDaftarProduk.setWrapText(true);
        taDaftarProduk.setStyle("-fx-font-family: 'Monospaced'; -fx-font-size: 12px;");
        VBox.setVgrow(taDaftarProduk, Priority.ALWAYS);

        Label lblHintMouse = new Label("Tip: Klik ganda area daftar produk untuk refresh cepat.");
        lblHintMouse.setStyle("-fx-font-size: 11px; -fx-text-fill: #64748b;");

        VBox konten = new VBox(10, lblDaftarHeader, barCari, taDaftarProduk, lblHintMouse);
        konten.setPadding(new Insets(15));

        tfCari.setOnKeyReleased(event -> {
            String kataKunci = tfCari.getText();
            taDaftarProduk.setText(apotek.cariProdukLiveTeks(kataKunci));
            setStatus("Filter pencarian aktif: \"" + kataKunci + "\"");
        });

        btnRefresh.setOnAction(event -> {
            tfCari.clear();
            perbaruiTampilanProduk();
            setStatus("Daftar produk berhasil dimuat ulang.");
        });

        taDaftarProduk.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                tfCari.clear();
                perbaruiTampilanProduk();
                setStatus("Double-click terdeteksi: Daftar produk disegarkan.");
            }
        });

        return new Scene(buatKerangka("DASHBOARD PERSEDIAAN", 0, konten), 900, 600);
    }

    private Scene buatSceneTambah() {
        Label lblFormHeader = new Label("Tambah Produk Farmasi");
        lblFormHeader.setStyle(STYLE_HEADER);

        GridPane gridTambah = new GridPane();
        gridTambah.setHgap(10);
        gridTambah.setVgap(10);

        ComboBox<String> cbKategori = new ComboBox<>();
        cbKategori.getItems().addAll("Obat", "Alat Kesehatan", "Kosmetik");
        cbKategori.setValue("Obat");

        TextField tfId = new TextField();
        tfId.setPromptText("Contoh: OB003");
        TextField tfNama = new TextField();
        tfNama.setPromptText("Nama produk");
        TextField tfHarga = new TextField();
        tfHarga.setPromptText("Contoh: 15000");
        TextField tfStok = new TextField();
        tfStok.setPromptText("Contoh: 50");
        TextField tfExpired = new TextField();
        tfExpired.setPromptText("Contoh: 31-12-2028");

        Label lblKhusus1 = new Label("Dosis:");
        TextField tfKhusus1 = new TextField();
        tfKhusus1.setPromptText("Contoh: 500mg");
        Label lblKhusus2 = new Label("Jenis Obat:");
        TextField tfKhusus2 = new TextField();
        tfKhusus2.setPromptText("Contoh: Tablet");

        Button btnTambah = new Button("Tambah Produk");
        btnTambah.setStyle(STYLE_BTN_TAMBAH);

        gridTambah.add(new Label("Kategori:"), 0, 0);
        gridTambah.add(cbKategori, 1, 0);
        gridTambah.add(new Label("ID Produk:"), 2, 0);
        gridTambah.add(tfId, 3, 0);
        gridTambah.add(new Label("Nama Produk:"), 0, 1);
        gridTambah.add(tfNama, 1, 1);
        gridTambah.add(new Label("Harga (Rp):"), 2, 1);
        gridTambah.add(tfHarga, 3, 1);
        gridTambah.add(new Label("Stok:"), 0, 2);
        gridTambah.add(tfStok, 1, 2);
        gridTambah.add(new Label("Kedaluwarsa:"), 2, 2);
        gridTambah.add(tfExpired, 3, 2);
        gridTambah.add(lblKhusus1, 0, 3);
        gridTambah.add(tfKhusus1, 1, 3);
        gridTambah.add(lblKhusus2, 2, 3);
        gridTambah.add(tfKhusus2, 3, 3);
        gridTambah.add(btnTambah, 3, 4);

        aturKolomRata(gridTambah, 1, 3);
        lebarPenuh(cbKategori, tfId, tfNama, tfHarga, tfStok, tfExpired, tfKhusus1, tfKhusus2);

        VBox konten = new VBox(15, lblFormHeader, gridTambah);
        konten.setPadding(new Insets(20));

        cbKategori.setOnAction(event -> {
            String kategori = cbKategori.getValue();
            tfKhusus2.setDisable(false);
            if ("Obat".equals(kategori)) {
                lblKhusus1.setText("Dosis:");
                tfKhusus1.setPromptText("Contoh: 500mg");
                lblKhusus2.setText("Jenis Obat:");
                tfKhusus2.setPromptText("Contoh: Tablet");
            } else if ("Alat Kesehatan".equals(kategori)) {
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
            }
        });

        btnTambah.setOnAction(event -> {
            try {
                String kategori = cbKategori.getValue();
                String id = tfId.getText().trim();
                String nama = tfNama.getText().trim();
                String expired = tfExpired.getText().trim();
                String khusus1 = tfKhusus1.getText().trim();
                String khusus2 = tfKhusus2.getText().trim();

                boolean perluKhusus2 = !"Alat Kesehatan".equals(kategori);
                if (id.isEmpty() || nama.isEmpty() || expired.isEmpty()
                        || tfHarga.getText().trim().isEmpty() || tfStok.getText().trim().isEmpty()
                        || khusus1.isEmpty() || (perluKhusus2 && khusus2.isEmpty())) {
                    setStatus("Gagal: Semua kolom wajib diisi!");
                    return;
                }
                if (idSudahAda(id)) {
                    setStatus("Gagal: ID produk '" + id + "' sudah terdaftar!");
                    return;
                }

                double harga = Double.parseDouble(tfHarga.getText().trim());
                int stok = Integer.parseInt(tfStok.getText().trim());
                if (stok < 0) {
                    setStatus("Gagal: Stok tidak boleh negatif!");
                    return;
                }

                if ("Obat".equals(kategori)) {
                    apotek.tambahProduk(new Obat(id, nama, harga, stok, expired, khusus1, khusus2));
                } else if ("Alat Kesehatan".equals(kategori)) {
                    apotek.tambahProduk(new AlatKesehatan(id, nama, harga, stok, expired, khusus1));
                } else {
                    apotek.tambahProduk(new Kosmetik(id, nama, harga, stok, expired, khusus1, khusus2));
                }

                tfId.clear();
                tfNama.clear();
                tfHarga.clear();
                tfStok.clear();
                tfExpired.clear();
                tfKhusus1.clear();
                tfKhusus2.clear();
                tfCari.clear();
                perbaruiTampilanProduk();
                setStatus("Sukses: Produk \"" + nama + "\" berhasil ditambahkan.");
            } catch (NumberFormatException e) {
                setStatus("Error: Harga dan stok harus berupa angka!");
            } catch (Exception e) {
                setStatus("Error: " + e.getMessage());
            }
        });

        btnTambah.setOnMouseEntered(event -> {
            btnTambah.setStyle(STYLE_BTN_TAMBAH_HOVER);
            setStatus("Klik untuk menambahkan produk baru ke apotek.");
        });
        btnTambah.setOnMouseExited(event -> btnTambah.setStyle(STYLE_BTN_TAMBAH));

        return new Scene(buatKerangka("TAMBAH PRODUK", 1, konten), 900, 600);
    }

    private Scene buatSceneRestock() {
        Label lblRestockHeader = new Label("Proses Restock Persediaan");
        lblRestockHeader.setStyle(STYLE_HEADER);

        GridPane gridRestock = new GridPane();
        gridRestock.setHgap(10);
        gridRestock.setVgap(10);

        cbSupplierRestock = new ComboBox<>();
        cbSupplierRestock.setPromptText("Pilih supplier...");
        cbProdukRestock = new ComboBox<>();
        cbProdukRestock.setPromptText("Pilih produk...");
        TextField tfJumlahRestock = new TextField();
        tfJumlahRestock.setPromptText("Jumlah barang masuk");

        Button btnRestock = new Button("Proses Restock");
        btnRestock.setStyle("-fx-background-color: #0284c7; -fx-text-fill: white; -fx-font-weight: bold;");

        gridRestock.add(new Label("Supplier:"), 0, 0);
        gridRestock.add(cbSupplierRestock, 1, 0);
        gridRestock.add(new Label("Produk:"), 0, 1);
        gridRestock.add(cbProdukRestock, 1, 1);
        gridRestock.add(new Label("Jumlah:"), 0, 2);
        gridRestock.add(tfJumlahRestock, 1, 2);
        gridRestock.add(btnRestock, 1, 3);

        aturKolomRata(gridRestock, 1);
        lebarPenuh(cbSupplierRestock, cbProdukRestock, tfJumlahRestock);

        VBox boxRestock = new VBox(15, lblRestockHeader, gridRestock);
        boxRestock.setPrefWidth(320);
        boxRestock.setMinWidth(300);

        Label lblLogHeader = new Label("Riwayat Restock");
        lblLogHeader.setStyle(STYLE_HEADER);
        taLogRestock = new TextArea();
        taLogRestock.setEditable(false);
        taLogRestock.setWrapText(true);
        taLogRestock.setStyle("-fx-font-family: 'Monospaced'; -fx-font-size: 12px;");
        VBox.setVgrow(taLogRestock, Priority.ALWAYS);
        Button btnLog = new Button("Muat Ulang Riwayat");

        VBox boxLog = new VBox(10, lblLogHeader, taLogRestock, btnLog);
        HBox.setHgrow(boxLog, Priority.ALWAYS);

        HBox konten = new HBox(30, boxRestock, boxLog);
        konten.setPadding(new Insets(20));

        btnRestock.setOnAction(event -> {
            try {
                int idxSupplier = cbSupplierRestock.getSelectionModel().getSelectedIndex();
                int idxProduk = cbProdukRestock.getSelectionModel().getSelectedIndex();
                if (idxSupplier < 0 || idxProduk < 0) {
                    setStatus("Gagal: Pilih supplier dan produk terlebih dahulu!");
                    return;
                }
                int jumlah = Integer.parseInt(tfJumlahRestock.getText().trim());
                if (jumlah <= 0) {
                    setStatus("Gagal: Jumlah restock harus lebih dari 0!");
                    return;
                }

                Supplier supplier = listSupplier.get(idxSupplier);
                ProdukFarmasi produk = apotek.getProdukByIndex(idxProduk);
                ProsesRestock.eksekusiRestock(supplier, produk, jumlah);

                tfJumlahRestock.clear();
                perbaruiTampilanProduk();
                setStatus("Sukses: " + produk.getNamaProduk() + " di-restock +" + jumlah
                        + " dari " + supplier.getNamaSupplier() + ".");
            } catch (NumberFormatException e) {
                setStatus("Error: Jumlah restock harus berupa angka!");
            } catch (Exception e) {
                setStatus("Error: " + e.getMessage());
            }
        });

        btnLog.setOnAction(event -> {
            taLogRestock.setText(apotek.getLogRestockTeks());
            setStatus("Riwayat restock dimuat ulang.");
        });

        return new Scene(buatKerangka("RESTOCK & RIWAYAT", 2, konten), 900, 600);
    }

    private Button buatTombolNav(String teks, boolean aktif) {
        Button b = new Button(teks);
        b.setMaxWidth(Double.MAX_VALUE);
        b.setAlignment(Pos.CENTER_LEFT);
        b.setStyle(aktif ? STYLE_NAV_AKTIF : STYLE_NAV);
        return b;
    }

    private void pindahHalaman(Scene scene, String judul) {
        primaryStage.setTitle("Apotek Sehat Sentosa - " + judul);
        primaryStage.setScene(scene);
    }

    private void setStatus(String teks) {
        for (Label l : semuaStatus) {
            l.setText(teks);
        }
    }

    private void setPetugas(String teks) {
        teksPetugas = teks;
        for (Label l : semuaPetugas) {
            l.setText(teks);
        }
    }
    
    private void aturKolomRata(GridPane grid, int... kolomIsian) {
        for (int k : kolomIsian) {
            while (grid.getColumnConstraints().size() <= k) {
                grid.getColumnConstraints().add(new ColumnConstraints());
            }
            ColumnConstraints cc = grid.getColumnConstraints().get(k);
            cc.setHgrow(Priority.ALWAYS);
            cc.setMinWidth(120);
        }
    }

    private void lebarPenuh(Control... kontrol) {
        for (Control c : kontrol) {
            c.setMaxWidth(Double.MAX_VALUE);
        }
    }

    private boolean idSudahAda(String id) {
        for (int i = 0; i < apotek.getJumlahProduk(); i++) {
            if (apotek.getProdukByIndex(i).getIdProduk().equalsIgnoreCase(id)) {
                return true;
            }
        }
        return false;
    }

    private void perbaruiTampilanProduk() {
        taDaftarProduk.setText(apotek.getSemuaProdukTeks());
        taLogRestock.setText(apotek.getLogRestockTeks());

        teksStatistik = "Nama: " + apotek.getNamaApotek() + "\n"
                + "Total Produk : " + apotek.getJumlahProduk() + "\n"
                + "Total Stok : " + apotek.getTotalStok() + "\n"
                + "Total Supplier : " + apotek.getJumlahSupplier();
        for (Label l : semuaStatistik) {
            l.setText(teksStatistik);
        }

        int idxProdukLama = cbProdukRestock.getSelectionModel().getSelectedIndex();
        int idxSupplierLama = cbSupplierRestock.getSelectionModel().getSelectedIndex();

        cbProdukRestock.getItems().clear();
        for (int i = 0; i < apotek.getJumlahProduk(); i++) {
            ProdukFarmasi p = apotek.getProdukByIndex(i);
            cbProdukRestock.getItems().add(p.getIdProduk() + " - " + p.getNamaProduk() + " (stok " + p.getStok() + ")");
        }
        if (idxProdukLama >= 0 && idxProdukLama < cbProdukRestock.getItems().size()) {
            cbProdukRestock.getSelectionModel().select(idxProdukLama);
        }

        listSupplier.clear();
        listSupplier.addAll(apotek.getSemuaSupplier());
        cbSupplierRestock.getItems().clear();
        for (Supplier s : listSupplier) {
            cbSupplierRestock.getItems().add(s.getIdSupplier() + " - " + s.getNamaSupplier());
        }
        if (idxSupplierLama >= 0 && idxSupplierLama < cbSupplierRestock.getItems().size()) {
            cbSupplierRestock.getSelectionModel().select(idxSupplierLama);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
