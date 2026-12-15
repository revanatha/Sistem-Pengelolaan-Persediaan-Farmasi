/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi.model;

import java.io.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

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
    
    public String getNamaApotek() {
        return namaApotek;
    }

    public int getJumlahSupplier() {
        return dataSupplier.size();
    }
    
    public Collection<Supplier> getSemuaSupplier() {
        return dataSupplier.values();
    }

    public int getTotalStok() {
        int total = 0;
        for (ProdukFarmasi p : daftarProduk) {
            total += p.getStok();
        }
        return total;
    }
    
    public String getSemuaProdukTeks() {
        if (daftarProduk.isEmpty()) {
            return "Belum ada produk yang tersimpan di apotek.";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < daftarProduk.size(); i++) {
            sb.append(i + 1).append(". ").append(daftarProduk.get(i).getInfoTeks()).append("\n");
        }
        return sb.toString();
    }
    
    public String cariProdukLiveTeks(String kataKunci) {
        if (kataKunci == null || kataKunci.trim().isEmpty()) {
            return getSemuaProdukTeks();
        }
        String kunci = kataKunci.trim().toLowerCase();
        StringBuilder sb = new StringBuilder();
        int nomor = 1;
        for (ProdukFarmasi p : daftarProduk) {
            if (p.getNamaProduk().toLowerCase().contains(kunci)) {
                sb.append(nomor++).append(". ").append(p.getInfoTeks()).append("\n");
            }
        }
        if (sb.length() == 0) {
            return "Tidak ada produk yang cocok dengan kata kunci: \"" + kataKunci + "\"";
        }
        return sb.toString();
    }
    
    public String getLogRestockTeks() {
        File fileLog = new File("log_restock.txt");
        if (!fileLog.exists()) {
            return "Belum ada log aktivitas restock apotek.";
        }
        StringBuilder sb = new StringBuilder();
        try (Scanner mesinBaca = new Scanner(fileLog)) {
            while (mesinBaca.hasNextLine()) {
                sb.append(mesinBaca.nextLine()).append("\n");
            }
        } catch (FileNotFoundException e) {
            return "Gagal membuka file log: " + e.getMessage();
        }
        return sb.toString();
    }
    
    public void simpanDataKeFile() {
        try {
            FileOutputStream fileKeluar = new FileOutputStream("data_apotek.dat");
            ObjectOutputStream mesinPembeku = new ObjectOutputStream(fileKeluar);
            
            mesinPembeku.writeObject(this.daftarProduk);
            mesinPembeku.writeObject(this.dataSupplier);
            
            mesinPembeku.close();
            System.out.println("[SYSTEM LOG] Seluruh data produk dan supplier berhasil disimpan ke file data_apotek.dat");
        } catch (Exception e) {
            System.out.println("[SYSTEM ERROR] Gagal menyimpan data: " + e.getMessage());
        }
    }
    
    @SuppressWarnings("unchecked")
    public void muatDataDariFile() {
        try {
            File cekFile = new File("data_apotek.dat");
            if (!cekFile.exists()) {
                System.out.println("[SYSTEM LOG] File data_apotek.dat belum ditemukan (memulai sesi baru).");
                return;
            }
            
            FileInputStream fileMasuk = new FileInputStream(cekFile);
            ObjectInputStream mesinPembangkit = new ObjectInputStream(fileMasuk);
            
            this.daftarProduk = (ArrayList<ProdukFarmasi>) mesinPembangkit.readObject();
            this.dataSupplier = (HashMap<String, Supplier>) mesinPembangkit.readObject();
            
            ProdukFarmasi.totalProdukDitambahkan = this.daftarProduk.size();
            
            mesinPembangkit.close();
            System.out.println("[SYSTEM LOG] Data Produk (" + daftarProduk.size() + ") & supplier (" + dataSupplier.size() + ") berhasil dimuat ulang dari data_apotek.dat");
        } catch (Exception e) {
            System.out.println("[SYSTEM ERROR] Gagal memuat data: " + e.getMessage());
        }
    }
    
    public void bacaLogRestock() {
        System.out.println("\n--- Riwayat Log Restock Apotek ---");
        try {
            File fileLog = new File("log_restock.txt");
            if (!fileLog.exists()) {
                System.out.println("Belum ada log aktivitas restock apotek.");
                return;
            }
            
            Scanner mesinBaca = new Scanner(fileLog);
            while (mesinBaca.hasNextLine()) {
                System.out.println(mesinBaca.nextLine());
            }
            mesinBaca.close();
        } catch (FileNotFoundException e) {
            System.out.println("Gagal membuka file log: " + e.getMessage());
        }
    }
    
    public void setNamaApotek(String namaApotek) {
        this.namaApotek = namaApotek;
    }
    
    public boolean isIdProdukTerdaftar(String idProduk) {
        for (ProdukFarmasi p : daftarProduk) {
            if (p.getIdProduk().equalsIgnoreCase(idProduk)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isIdSupplierTerdaftar(String idSupplier) {
        return dataSupplier.containsKey(idSupplier);
    }
    
    public ArrayList<ProdukFarmasi> getDaftarProduk() {
        return this.daftarProduk;
    }
    
    public ArrayList<Supplier> getDaftarSupplier() {
        ArrayList<Supplier> hasil = new ArrayList<>(dataSupplier.values());
        hasil.sort(Comparator.comparing(Supplier::getIdSupplier));
        return hasil;
    }
    
    public void hapusProduk(int index) {
        if (index < 0 || index >= daftarProduk.size()) {
            throw new IndexOutOfBoundsException("Indeks produk tidak valid.");
        }
        daftarProduk.remove(index);
        ProdukFarmasi.totalProdukDitambahkan = daftarProduk.size();
    }
    
    public ProdukFarmasi cariProdukObjek(String namaProduk) throws ProdukTidakDitemukanException {
        for (ProdukFarmasi p : daftarProduk) {
            if (p.getNamaProduk().equalsIgnoreCase(namaProduk.trim())) {
                return p;
            }
        }
        throw new ProdukTidakDitemukanException("Produk dengan nama '" + namaProduk.trim() + "' tidak terdaftar di sistem.");
    }
}
