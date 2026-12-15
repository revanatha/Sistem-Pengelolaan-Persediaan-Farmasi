package com.mycompany.sistempengelolaanpersediaanfarmasi.test;

import com.mycompany.sistempengelolaanpersediaanfarmasi.model.Apotek;
import com.mycompany.sistempengelolaanpersediaanfarmasi.model.Obat;
import com.mycompany.sistempengelolaanpersediaanfarmasi.model.ProdukFarmasi;
import com.mycompany.sistempengelolaanpersediaanfarmasi.model.Supplier;
import java.io.File;
import java.time.LocalDate;
import java.util.List;

/**
 * Unit &amp; Integration Test lapisan Model: Positive, Negative, Enkapsulasi, dan File I/O.
 *
 * @author Talitha Reva Nabila
 */
public class ModelTest {
    // Tanggal kedaluwarsa dibuat dinamis agar test tidak kedaluwarsa seiring waktu.
    private static final String TGL_VALID = LocalDate.now().plusYears(1).toString();
    private static final String FILE_DB_UJI = "test_apotek.dat";
    private static final String FILE_LOG_UJI = "test_log_restock.txt";

    public static void main(String[] args) {
        System.out.println("=== MENJALANKAN UNIT & INTEGRATION TEST SISTEM PERSEDIAAN FARMASI ===");

        try {
            Obat obat = new Obat("OB001", "Paracetamol", 5000, 100, TGL_VALID, "500mg", "Tablet");
            assert "Paracetamol".equals(obat.getNamaProduk()) : "Nama produk tidak sesuai";
            assert obat.getStok() == 100 : "Stok awal tidak sesuai";
            Supplier supplier = new Supplier("S01", "PT Kimia Farma Trading", "021-5551234");
            assert "S01".equals(supplier.getIdSupplier()) : "ID supplier tidak sesuai";
            System.out.println("[PASS] TC-01: Pembuatan objek Obat & Supplier valid.");
        } catch (Throwable e) {
            System.out.println("[FAIL] TC-01: " + e.getMessage());
        }

        try {
            new Obat("OB002", "Amoxicillin", 0, 10, TGL_VALID, "500mg", "Kapsul");
            System.out.println("[FAIL] TC-02: Seharusnya menolak harga 0.");
        } catch (IllegalArgumentException e) {
            try {
                new Obat("ob2", "Amoxicillin", 12000, 10, TGL_VALID, "500mg", "Kapsul");
                System.out.println("[FAIL] TC-02: Seharusnya menolak format ID salah.");
            } catch (IllegalArgumentException e2) {
                System.out.println("[PASS] TC-02: Harga <= 0 dan format ID salah ditolak.");
            }
        }

        try {
            new Obat("OB003", "Ibuprofen", 8000, 10, TGL_VALID, "    ", "Tablet");
            System.out.println("[FAIL] TC-03: Seharusnya menolak dosis kosong.");
        } catch (IllegalArgumentException e) {
            assert e.getMessage().toLowerCase().contains("dosis") : "Pesan error tidak menyebut dosis!";
            assert !e.getMessage().toLowerCase().contains("stok") : "Pesan error salah konteks!";
            System.out.println("[PASS] TC-03: Validasi dosis tepat -> " + e.getMessage());
        }
        
        try {
            Apotek model = new Apotek("Uji Enkapsulasi", FILE_DB_UJI, FILE_LOG_UJI);
            model.tambahProduk(new Obat("OB001", "Paracetamol", 5000, 100, TGL_VALID, "500mg", "Tablet"));
            assert model.getJumlahProduk() == 1 : "Jumlah produk seharusnya 1";
            List<ProdukFarmasi> readOnly = model.getDaftarProduk();
            readOnly.clear();
            System.out.println("[FAIL] TC-04: Seharusnya melempar UnsupportedOperationException.");
        } catch (UnsupportedOperationException e) {
            System.out.println("[PASS] TC-04: Enkapsulasi unmodifiableList & getJumlahProduk valid.");
        } catch (Throwable e) {
            System.out.println("[FAIL] TC-04: " + e.getMessage());
        }
        
        try {
            Apotek model = new Apotek("Uji Duplikasi", FILE_DB_UJI, FILE_LOG_UJI);
            model.tambahProduk(new Obat("OB001", "Paracetamol", 5000, 100, TGL_VALID, "500mg", "Tablet"));
            try {
                model.tambahProduk(new Obat("OB001", "Paracetamol Kedua", 6000, 50, TGL_VALID, "250mg", "Tablet"));
                System.out.println("[FAIL] TC-05: Seharusnya menolak duplikasi ID produk.");
                return;
            } catch (IllegalArgumentException e) {
                assert model.getJumlahProduk() == 1 : "Jumlah produk berubah setelah penolakan";
            }
            model.tambahSupplier(new Supplier("S01", "PT Kimia Farma Trading", "021-5551234"));
            model.tambahSupplier(new Supplier("S01", "Supplier Kedua", "0721-445566"));
            System.out.println("[FAIL] TC-05: Seharusnya menolak duplikasi ID supplier.");
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] TC-05: Duplikasi ID produk & supplier ditolak di Model.");
        } catch (Throwable e) {
            System.out.println("[FAIL] TC-05: " + e.getMessage());
        }

        new File(FILE_DB_UJI).delete();
        new File(FILE_LOG_UJI).delete();
        try {
            Apotek modelSimpan = new Apotek("Uji I/O", FILE_DB_UJI, FILE_LOG_UJI);
            modelSimpan.tambahProduk(new Obat("OB001", "Paracetamol", 5000, 100, TGL_VALID, "500mg", "Tablet"));
            Supplier supplier = new Supplier("S01", "PT Kimia Farma Trading", "021-5551234");
            modelSimpan.tambahSupplier(supplier);
            modelSimpan.prosesRestock(supplier, modelSimpan.getProdukByIndex(0), 25);
            modelSimpan.simpanDataKeFile();

            Apotek modelMuat = new Apotek("Uji I/O", FILE_DB_UJI, FILE_LOG_UJI);
            modelMuat.muatDataDariFile();
            assert modelMuat.getJumlahProduk() == 1 : "Produk gagal dimuat";
            assert modelMuat.getProdukByIndex(0).getStok() == 125 : "Stok hasil restock tidak tersimpan";
            assert modelMuat.getJumlahSupplier() == 1 : "Supplier gagal dimuat";
            assert modelMuat.getLogRestockTeks().contains("S01") : "Log restock tidak tercatat";
            System.out.println("[PASS] TC-06: Integrasi File I/O (.dat & .txt) berhasil.");
        } catch (Throwable e) {
            System.out.println("[FAIL] TC-06: " + e.getMessage());
        } finally {
            new File(FILE_DB_UJI).delete();
            new File(FILE_LOG_UJI).delete();
        }
    }
}
