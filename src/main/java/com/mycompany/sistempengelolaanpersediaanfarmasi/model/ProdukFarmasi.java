/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;


/**
 * Kelas abstrak induk seluruh produk farmasi (Obat, Alat Kesehatan, Kosmetik).
 * Seluruh aturan validasi domain produk ditegakkan di sini (Single Source of Truth).
 *
 * @author Talitha Reva Nabila
 */
public abstract class ProdukFarmasi implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public static final String POLA_ID = "[A-Z]{2}\\d{3}";
    public static final int PANJANG_MINIMAL_NAMA = 3;
    private static final String LOKASI_RAK_DEFAULT = "Rak Umum";
    private static final String CATATAN_DEFAULT = "-";

    private static final String PESAN_HARGA = "Harga produk harus lebih dari 0!";
    private static final String PESAN_STOK = "Stok tidak boleh negatif.";
    private static final String PESAN_FORMAT_TANGGAL = "Format tanggal kedaluwarsa harus yyyy-MM-dd (contoh: 2028-12-31).";
    private static final String PESAN_SUDAH_KEDALUWARSA = "Produk sudah/akan kedaluwarsa hari ini, tidak dapat ditambahkan.";
    
    private String idProduk;
    private String namaProduk;
    private double harga;
    private int stok;
    private String expired;
    
    private String lokasiRak = LOKASI_RAK_DEFAULT;
    private String catatan = CATATAN_DEFAULT;
    private boolean perluResep = false;
    
    /**
     * Membuat produk farmasi baru setelah seluruh data lolos validasi domain.
     *
     * @param idProduk   ID produk, format 2 huruf kapital + 3 angka (contoh: OB003)
     * @param namaProduk nama produk, minimal {@value #PANJANG_MINIMAL_NAMA} karakter
     * @param harga      harga produk, harus lebih dari 0
     * @param stok       stok awal, tidak boleh negatif
     * @param expired    tanggal kedaluwarsa format yyyy-MM-dd, harus setelah hari ini
     * @throws IllegalArgumentException jika salah satu data melanggar aturan validasi
     */
    public ProdukFarmasi(String idProduk, String namaProduk, double harga, int stok, String expired){
        if (idProduk == null || !idProduk.trim().matches(POLA_ID)) {
            throw new IllegalArgumentException("ID produk harus berformat 2 huruf kapital + 3 angka (contoh: OB003).");
        }
        
        if (namaProduk == null || namaProduk.trim().length() < PANJANG_MINIMAL_NAMA) {
            throw new IllegalArgumentException("Nama produk minimal " + PANJANG_MINIMAL_NAMA + " karakter.");
        }
        
        if(harga <= 0) {
            throw new IllegalArgumentException(PESAN_HARGA);
        }
        
        if (stok < 0) {
            throw new IllegalArgumentException(PESAN_STOK);
        }
       
        validasiKedaluwarsa(expired);
        
        this.idProduk = idProduk.trim();
        this.namaProduk = namaProduk.trim();
        this.harga = harga;
        this.stok = stok;
        this.expired = expired.trim();
    }
    
    private static void validasiKedaluwarsa(String expired) {
        if (expired == null || expired.isBlank()) {
            throw new IllegalArgumentException("Tanggal kedaluwarsa wajib diisi.");
        }
        LocalDate tanggal;
        try {
            tanggal = LocalDate.parse(expired.trim());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(PESAN_FORMAT_TANGGAL);
        }
        if (!tanggal.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(PESAN_SUDAH_KEDALUWARSA);
        }
    }
    
    public String getIdProduk() {
        return idProduk;
    }
    
    public String getNamaProduk() {
        return namaProduk;
    }
    
    public double getHarga() {
        return harga;
    }
    
    public int getStok() {
        return stok;
    }
    
    public String getExpired() {
        return expired;
    }
    
    public String getLokasiRak() {
        return (lokasiRak == null || lokasiRak.isBlank()) ? LOKASI_RAK_DEFAULT : lokasiRak;
    }
    
    public void setLokasiRak(String lokasiRak) {
        this.lokasiRak = lokasiRak;
    }
    
    public String getCatatan() {
        return (catatan == null || catatan.isBlank()) ? CATATAN_DEFAULT : catatan;
    }
    
    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }
    
    public boolean isPerluResep() {
        return perluResep;
    }
    
    public void setPerluResep(boolean perluResep) {
        this.perluResep = perluResep;
    }
    
    /**
     * Mengubah harga produk.
     *
     * @param harga harga baru, harus lebih dari 0
     * @throws IllegalArgumentException jika harga kurang dari atau sama dengan 0
     */
    public void setHarga(double harga) {
        if (harga <= 0) {
            throw new IllegalArgumentException(PESAN_HARGA);
        }
        this.harga = harga;
    }
    
    /**
     * Mengubah stok produk.
     *
     * @param stok stok baru, tidak boleh negatif
     * @throws IllegalArgumentException jika stok negatif
     */
    public void setStok(int stok) {
        if (stok < 0) {
            throw new IllegalArgumentException(PESAN_STOK);
        }
        this.stok = stok;
    }
    
    public void tampilkanInfo() {
        System.out.printf("ID: %-5s | Nama Produk: %-15s | Harga: Rp%.2f | Stok: %d | Exp: %-10s ", 
                           this.idProduk, this.namaProduk, this.harga, this.stok, this.expired);
    }
    
    /**
     * @return ringkasan satu baris produk (ID, nama, harga, stok, kedaluwarsa) untuk ditampilkan di UI
     */
    public String getInfoTeks() {
        return String.format("ID: %s | %s | Rp%,.0f | Stok: %d | Exp: %s",
                this.idProduk, this.namaProduk, this.harga, this.stok, this.expired);
    }
    
    /**
     * @return info produk lengkap termasuk lokasi rak, status resep, dan catatan
     */
    public String getDetailLengkap() {
        return getInfoTeks()
                + "\nLokasi Rak  : " + getLokasiRak()
                + "\nPerlu Resep : " + (isPerluResep() ? "Ya" : "Tidak")
                + "\nCatatan     : " + getCatatan();
    }
    
    public void caraSimpan() {
        System.out.println("SOP penyimpanan belum ditemukan.");
    }
    
    public abstract void prosedurAuditFisik();
   
    /**
     * Menambah stok akibat restock.
     *
     * @param jumlahMasuk jumlah barang masuk, harus lebih dari 0
     * @throws IllegalArgumentException jika jumlah kurang dari atau sama dengan 0
     */
    public void updateStok(int jumlahMasuk) {
        if (jumlahMasuk <= 0) {
            throw new IllegalArgumentException("Jumlah restock harus lebih dari 0.");
        }
        this.stok += jumlahMasuk;
    }
}
