/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi;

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
    }
}
