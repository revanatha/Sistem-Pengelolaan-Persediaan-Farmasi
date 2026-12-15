/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistempengelolaanpersediaanfarmasi;

import com.mycompany.sistempengelolaanpersediaanfarmasi.controller.LoginController;
import com.mycompany.sistempengelolaanpersediaanfarmasi.model.AlatKesehatan;
import com.mycompany.sistempengelolaanpersediaanfarmasi.model.Apotek;
import com.mycompany.sistempengelolaanpersediaanfarmasi.model.Kosmetik;
import com.mycompany.sistempengelolaanpersediaanfarmasi.model.Obat;
import com.mycompany.sistempengelolaanpersediaanfarmasi.model.Supplier;
import com.mycompany.sistempengelolaanpersediaanfarmasi.view.DialogHelper;
import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage; 

/**
 *
 * @author Talitha Reva Nabila
 */

public class SistemPengelolaanPersediaanFarmasi extends Application {
    private static final String PATH_LOGIN_FXML = "/fxml/LoginView.fxml";
    private static final String PATH_DASHBOARD_FXML = "/fxml/DashboardView.fxml";
    private static final String NAMA_APOTEK = "Apotek Sehat Sentosa";
    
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

        apotek = new Apotek(NAMA_APOTEK);
        apotek.inisialisasiSistem();
        
        try {
            apotek.muatDataDariFile();
        } cattch (IOException | ClassNotFoundException e) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Peringatan Muat Data",
                    "Gagal memuat data awal dari berkas: " + e.getMessage());
        }
        isiDataAwalJikaKosong();

        primaryStage.setOnCloseRequest(event -> {
            try {
                apotek.simpanDataKeFile();
            } catch  (IOException e) {
                DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Menyimpan",
                        "Data gagal disimpan saat menutup aplikasi: " + e.getMessage());
            }
            
            tampilkanLogin();
            primaryStage.show();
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
        } catch (IllegalArgumentException e) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Peringatan Data Awal",
                    "Gagal mengisi data awal: " + e.getMessage());
        }
    }
    
    private void tampilkanLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(PATH_LOGIN_FXML));
            Parent root = loader.load();

            LoginController controller = loader.getController();
            controller.setOnLoginSuccess(this::tampilkanDashboard);

            Scene sceneLogin = new Scene(root, 420, 300);
            sceneLogin.setOnKeyPressed(event -> {
                if (event.getCode() == KeyCode.ESCAPE) {
                    controller.handleShortcutReset();
                }
            });

            primaryStage.setTitle(NAMA_APOTEK + " - Login Petugas");
            primaryStage.setScene(sceneLogin);
            primaryStage.setResizable(false);
            primaryStage.setMinWidth(420);
            primaryStage.setMinHeight(320);
            primaryStage.setWidth(420);
            primaryStage.setHeight(330);
            primaryStage.centerOnScreen();
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Memuat View",
                    "Gagal memuat LoginView.fxml: " + e.getMessage());
        }
    }
    
    private void tampilkanDashboard(String namaPetugas) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(PATH_DASHBOARD_FXML));
            Parent root = loader.load();

            DashboardController controller = loader.getController();
            controller.initData(apotek, namaPetugas, this::tampilkanLogin);

            Scene sceneDashboard = new Scene(root, 1020, 700);
            sceneDashboard.getAccelerators().put(
                    new KeyCodeCombination(KeyCode.S, KeyCombination.CONTROL_DOWN),
                    controller::handleSimpanData
            );

            primaryStage.setTitle(NAMA_APOTEK + " - Dashboard Utama");
            primaryStage.setScene(sceneDashboard);
            primaryStage.setResizable(true);
            primaryStage.setMinWidth(820);
            primaryStage.setMinHeight(540);
            primaryStage.sizeToScene();
            primaryStage.centerOnScreen();
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Memuat View",
                    "Gagal memuat DashboardView.fxml: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
