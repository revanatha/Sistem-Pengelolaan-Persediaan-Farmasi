/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi;

import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author Talitha Reva Nabila
 */
public class ProsesRestock {
    public static void eksekusiRestock(Supplier supplier, ProdukFarmasi produk, int jumlahMasuk) {
        System.out.println("\n============ NOTA PROSES RESTOCK ============");
        System.out.println("Supplier        : " + supplier.getNamaSupplier() + " (ID: " + supplier.getIdSupplier() + ")");
        System.out.println("Kontak Supplier : " + supplier.getNoKontak());
        System.out.println("Produk Farmasi  : " + produk.getNamaProduk() + "(ID: " + produk.getIdProduk() + ")");
        System.out.println("Jumlah Restock  : " + jumlahMasuk);
        
        produk.updateStok(jumlahMasuk);
        
        System.out.println("Status          : Produk berhasil di-restock.");
        System.out.println("===============================================");
        
        try {
            FileWriter pipaTulis = new FileWriter("log_restock.txt", true);
            String log = "Supplier: " + supplier.getNamaSupplier() + " (" + supplier.getIdSupplier() + ")"
                        + " | Produk: " + produk.getNamaProduk() + " (" + produk.getIdProduk() + ")"
                        + " | Masuk: " + jumlahMasuk + " | Stok Akhir: " + produk.getStok() + "\n";
                        
            pipaTulis.write(log);
            pipaTulis.close();
            System.out.println("[SYSTEM LOG] Riwayat Restock berhasil dicatat ke log_restock.txt");
        } catch (IOException e) {
            System.out.println("Peringatan: Gagal menulis log restock ke file. " + e.getMessage());
        }
    }
    
    public static String eksekusiRestockGUI(Supplier supplier, ProdukFarmasi produk, int jumlahMasuk) {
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
        
        try (FileWriter pipaTulis = new FileWriter("log_restock.txt", true)) {
            String log = "Supplier: " + supplier.getNamaSupplier() + " (" + supplier.getIdSupplier() + ")"
                        + " | Produk: " + produk.getNamaProduk() + " (" + produk.getIdProduk() + ")"
                        + " | Masuk: " + jumlahMasuk + " | Stok Akhir: " + produk.getStok() + "\n";
            pipaTulis.write(log);
        } catch (IOException e) {
            nota.append("\n[Peringatan Log] Gagal menulis log_restock.txt: ").append(e.getMessage());
        }
        return nota.toString();
    }
}

