/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi.model;

import java.io.FileWriter;
import java.io.IOException;

// [M15-UBAH 3.e.i] deskripsi Javadoc kelas ditambahkan
/**
 * Layanan proses restock: menambah stok produk, menyusun nota, dan mencatat riwayat ke file log.
 *
 * @author Talitha Reva Nabila
 */
public class ProsesRestock {
    private ProsesRestock() {
    }
    
    /**
     * Menjalankan restock: menambah stok produk lalu mencatat riwayat ke file log (mode append).
     *
     * @param supplier    supplier pengirim barang
     * @param produk      produk yang di-restock
     * @param jumlahMasuk jumlah barang masuk, harus lebih dari 0
     * @param fileLog     path file log restock
     * @return teks nota restock untuk ditampilkan oleh Controller
     * @throws IllegalArgumentException jika jumlahMasuk kurang dari atau sama dengan 0 (stok tidak berubah)
     * @throws IOException              jika log gagal ditulis (stok sudah terlanjur diperbarui)
     */
    public static String eksekusiRestock(Supplier supplier, ProdukFarmasi produk, int jumlahMasuk, String fileLog)
            throws IOException {
        int stokLama = produk.getStok();
        produk.updateStok(jumlahMasuk);
        
        StringBuilder nota = new StringBuilder();
        nota.append("Supplier     : ").append(supplier.getNamaSupplier())
            .append(" (").append(supplier.getIdSupplier()).append(")\n");
        nota.append("Produk       : ").append(produk.getNamaProduk())
            .append(" (").append(produk.getIdProduk()).append(")\n");
        nota.append("Stok Lama    : ").append(stokLama).append("\n");
        nota.append("Jumlah Masuk : ").append(jumlahMasuk).append("\n");
        nota.append("Stok Akhir   : ").append(produk.getStok()).append("\n");
        nota.append("Status       : Produk berhasil di-restock.");
        
        try (FileWriter pipaTulis = new FileWriter(fileLog, true)) {
            pipaTulis.write(buatBarisLog(supplier, produk, jumlahMasuk));
        }
        return nota.toString();
    }
    
    private static String buatBarisLog(Supplier supplier, ProdukFarmasi produk, int jumlahMasuk) {
        return "Supplier: " + supplier.getNamaSupplier() + " (" + supplier.getIdSupplier() + ")"
                + " | Produk: " + produk.getNamaProduk() + " (" + produk.getIdProduk() + ")"
                + " | Masuk: " + jumlahMasuk + " | Stok Akhir: " + produk.getStok() + "\n";
    }
}
