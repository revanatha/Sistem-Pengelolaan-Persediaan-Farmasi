/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi.model;

import java.io.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Talitha Reva Nabila
 */
public class Apotek {
    public static final String NAMA_FILE_DATA = "data_apotek.dat";
    public static final String NAMA_FILE_LOG = "log_restock.txt";
    public static final int PANJANG_MINIMAL_NAMA_APOTEK = 3;
    private static final String NAMA_RAK_UTAMA = "Rak Penyimpanan";
    private static final int KAPASITAS_RAK_UTAMA = 1000;
    private static final String PESAN_LOG_KOSONG = "Belum ada log aktivitas restock apotek.";
    
    private String namaApotek;
    private RakPenyimpanan rakUtama;
    
    private ArrayList<ProdukFarmasi> daftarProduk;
    private HashMap<String, Supplier> dataSupplier;
    
    private final String fileData;
    private final String fileLog;
    
    public Apotek(String namaApotek) {
        this(namaApotek, NAMA_FILE_DATA, NAMA_FILE_LOG);
    }
    
    public Apotek(String namaApotek, String fileData, String fileLog) {
        this.namaApotek = namaApotek;
        this.rakUtama = new RakPenyimpanan(NAMA_RAK_UTAMA, KAPASITAS_RAK_UTAMA);
        
        this.daftarProduk = new ArrayList<>();
        this.dataSupplier = new HashMap<>();
        this.fileData = fileData;
        this.fileLog = fileLog;
    }
    
    public void inisialisasiSistem() {
        System.out.println("\n*** Menginisialisasi Sistem " + namaApotek + " ***");
        rakUtama.statusRak();
    }
    
    public void tambahProduk(ProdukFarmasi produk) {
        if (isIdProdukTerdaftar(produk.getIdProduk())) {
            throw new IllegalArgumentException("ID " + produk.getIdProduk() + " sudah terdaftar (duplikasi ditolak).");
        }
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
        System.out.println("Total Produk Farmasi yang Terdaftar: " + daftarProduk.size());
    }
    
    public void cariProduk(String namaProduk) throws ProdukTidakDitemukanException {
        System.out.println("Mencari produk berdasarkan nama: " + namaProduk);
        cariProdukObjek(namaProduk).tampilkanInfo();
    }
    
    /**
     * Mendaftarkan supplier baru.
     *
     * @param supplier supplier yang akan didaftarkan
     * @throws IllegalArgumentException jika ID supplier sudah terdaftar
     */
    public void tambahSupplier(Supplier supplier) {
         if (isIdSupplierTerdaftar(supplier.getIdSupplier())) {
            throw new IllegalArgumentException("ID " + supplier.getIdSupplier() + " sudah terdaftar (duplikasi ditolak).");
        }
        dataSupplier.put(supplier.getIdSupplier(), supplier);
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
    
    /**
     * @return seluruh supplier sebagai koleksi read-only
     */
    public Collection<Supplier> getSemuaSupplier() {
        return Collections.unmodifiableCollection(dataSupplier.values());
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
    
    /**
     * Membaca seluruh isi file log restock.
     *
     * @return isi log, atau pesan informasi jika file log belum ada
     * @throws IOException jika file log ada tetapi gagal dibaca
    */
    public String getLogRestockTeks() {
        File berkasLog = new File(fileLog);
        if (!berkasLog.exists()) {
            return PESAN_LOG_KOSONG;
        }
        StringBuilder sb = new StringBuilder();
        try (Scanner mesinBaca = new Scanner(berkasLog)) {
            while (mesinBaca.hasNextLine()) {
                sb.append(mesinBaca.nextLine()).append("\n");
            }
        }
        return sb.toString();
    }
    
    /**
     * Menyimpan seluruh produk dan supplier ke file .dat (serialisasi).
     *
     * @throws IOException jika file gagal ditulis
     */
    public void simpanDataKeFile() {
         try (ObjectOutputStream mesinPembeku = new ObjectOutputStream(new FileOutputStream(fileData))) {
            mesinPembeku.writeObject(this.daftarProduk);
            mesinPembeku.writeObject(this.dataSupplier);
        }
    }
    
    /**
     * Memuat produk dan supplier dari file .dat. Jika file belum ada, data dibiarkan kosong (sesi baru).
     *
     * @throws IOException            jika file gagal dibaca atau rusak
     * @throws ClassNotFoundException jika kelas pada file tidak dikenali
     */
    @SuppressWarnings("unchecked")
    public void muatDataDariFile() throws IOException, ClassNotFoundException {
        File cekFile = new File(fileData);
        if (!cekFile.exists()) {
            return;
        }
        try (ObjectInputStream mesinPembangkit = new ObjectInputStream(new FileInputStream(cekFile))) {
            this.daftarProduk = (ArrayList<ProdukFarmasi>) mesinPembangkit.readObject();
            this.dataSupplier = (HashMap<String, Supplier>) mesinPembangkit.readObject();
        }
    }
    
    public void bacaLogRestock() {
        System.out.println("\n--- Riwayat Log Restock Apotek ---");
        try {
            System.out.print(getLogRestockTeks());
        } catch (IOException e) {
            System.out.println("Gagal membuka file log: " + e.getMessage());
        }
    }
    
    /**
     * Mengubah nama apotek.
     *
     * @param namaApotek nama baru, minimal {@value #PANJANG_MINIMAL_NAMA_APOTEK} karakter
     * @throws IllegalArgumentException jika nama kosong atau terlalu pendek
     */
    public void setNamaApotek(String namaApotek) {
        if (namaApotek == null || namaApotek.trim().length() < PANJANG_MINIMAL_NAMA_APOTEK) {
            throw new IllegalArgumentException("Nama apotek minimal " + PANJANG_MINIMAL_NAMA_APOTEK + " karakter.");
        }
        this.namaApotek = namaApotek.trim();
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
    
    /**
     * @return daftar produk sebagai list read-only
     */
    
    public List<ProdukFarmasi> getDaftarProduk() {
        return Collections.unmodifiableList(this.daftarProduk);
    }
   
    /**
     * @return daftar supplier terurut berdasarkan ID, sebagai list read-only
     */
    public List<Supplier> getDaftarSupplier() {
        ArrayList<Supplier> hasil = new ArrayList<>(dataSupplier.values());
        hasil.sort(Comparator.comparing(Supplier::getIdSupplier));
        return Collections.unmodifiableList(hasil);
    }
    
    /**
     * Menghapus produk berdasarkan indeks.
     *
     * @param index indeks produk pada daftar
     * @throws IndexOutOfBoundsException jika indeks tidak valid
     */
    public void hapusProduk(int index) {
        if (index < 0 || index >= daftarProduk.size()) {
            throw new IndexOutOfBoundsException("Indeks produk tidak valid.");
        }
        daftarProduk.remove(index);
    }
    
    /**
     * Mencari produk berdasarkan nama (tidak peka huruf besar/kecil).
     *
     * @param namaProduk nama produk yang dicari
     * @return produk yang ditemukan
     * @throws ProdukTidakDitemukanException jika tidak ada produk dengan nama tersebut
     */
    public ProdukFarmasi cariProdukObjek(String namaProduk) throws ProdukTidakDitemukanException {
        for (ProdukFarmasi p : daftarProduk) {
            if (p.getNamaProduk().equalsIgnoreCase(namaProduk.trim())) {
                return p;
            }
        }
        throw new ProdukTidakDitemukanException("Produk dengan nama '" + namaProduk.trim() + "' tidak terdaftar di sistem.");
    }
    
    /**
     * Memproses restock produk dari supplier dan mencatatnya ke file log.
     *
     * @param supplier    supplier pengirim
     * @param produk      produk yang di-restock
     * @param jumlahMasuk jumlah barang masuk, harus lebih dari 0
     * @return teks nota restock
     * @throws IllegalArgumentException jika jumlah tidak valid
     * @throws IOException              jika log gagal ditulis (stok sudah terlanjur diperbarui)
     */
    public String prosesRestock(Supplier supplier, ProdukFarmasi produk, int jumlahMasuk) throws IOException {
        return ProsesRestock.eksekusiRestock(supplier, produk, jumlahMasuk, fileLog);
    }
}
