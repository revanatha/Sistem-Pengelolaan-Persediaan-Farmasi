/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi;

import java.util.ArrayList;
import java.util.HashMap;

/**
 *
 * @author Talitha Reva Nabila
 */
public class Apotek {
    private String namaApotek;
    private RakPenyimpanan rakUtama;
    
    private ArrayList<ProdukFarmasi> daftarProduk;
    private HashMap<String, Supplier> dataSupplier;
    
    public Apotek(String namaApotek) {
        this.namaApotek = namaApotek;
        this.rakUtama = new RakPenyimpanan("Rak Penyimpanan", 1000);
        
        this.daftarProduk = new ArrayList<>();
        this.dataSupplier = new HashMap<>();
    }
    
    public void inisialisasiSistem() {
        System.out.println("\n*** Menginisialisasi Sistem " + namaApotek + " ***");
        rakUtama.statusRak();
    }
    
    public void tambahProduk(ProdukFarmasi produk) {
        daftarProduk.add(produk);
    }
    
    public void lihatSemuaProduk() {
        if (daftarProduk.isEmpty()) {
            System.out.println("Belum ada produk yang ditambahkan.");
            return;
        }
        for (int i = 0; i < daftarProduk.size(); i++) {
            System.out.print((i + 1) + ". ");
            ProdukFarmasi p = daftarProduk.get(i);
            p.tampilkanInfo();
            p.caraSimpan();
            p.prosedurAuditFisik();
            
            if (p instanceof DapatDiretur) {
                ((DapatDiretur) p).prosedurReturSupplier();
            }
            if (p instanceof RegulasiKetat) {
                ((RegulasiKetat) p).buatLaporanBPOM();
            }
            System.out.println();
        }
        System.out.println("Total Produk Farmasi yang Terdaftar: " + ProdukFarmasi.totalProdukDitambahkan);
    }
    
    public void cariProduk(String namaProduk) throws ProdukTidakDitemukanException {
        System.out.println("Mencari produk berdasarkan nama: " + namaProduk);
        boolean ditemukan = false;
        for (ProdukFarmasi p : daftarProduk) {
            if (p.getNamaProduk().equalsIgnoreCase(namaProduk)) {
                p.tampilkanInfo();
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            throw new ProdukTidakDitemukanException("Gagal: Produk '" + namaProduk + "' tidak ditemukan.");
        }
    }
    
    public void tambahSupplier(Supplier supplier) {
        dataSupplier.put(supplier.getIdSupplier(), supplier);
        System.out.println("Sukses! Supplier " + supplier.getNamaSupplier() + " berhasil terdaftar.");
    }

    public void cariSupplier(String idSupplier) {
        if (dataSupplier.containsKey(idSupplier)) {
            Supplier s = dataSupplier.get(idSupplier);
            System.out.println("Ditemukan! Nama Supplier: " + s.getNamaSupplier() + " | Kontak: " + s.getNoKontak());
        } else {
            System.out.println("Supplier dengan ID tersebut tidak terdaftar.");
        }
    }
    
    public void lihatSemuaSupplier() {
        System.out.println("Total Supplier Terdaftar: " + dataSupplier.size());
        for (Supplier s : dataSupplier.values()) {
            System.out.println("- ID: " + s.getIdSupplier() + " | Nama Supplier: " + s.getNamaSupplier() + " | Kontak: " + s.getNoKontak());
        }
    }
    
    public Supplier getSupplier(String idSupplier) { 
        return dataSupplier.get(idSupplier); 
    }
    
    public int getJumlahProduk() { 
        return daftarProduk.size(); 
    }
    
    public ProdukFarmasi getProdukByIndex(int index) { 
        return daftarProduk.get(index); 
    }
}
