/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi.model;

import java.io.Serializable;

/**
 *
 * @author Talitha Reva Nabila
 */
public abstract class ProdukFarmasi implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public static final String POLA_ID = "[A-Z]{2}\\d{3}";
    public static final int PANJANG_MINIMAL_NAMA = 3;
    private static final String LOKASI_RAK_DEFAULT = "Rak Umum";
    private static final String CATATAN_DEFAULT = "-";
    
    private String idProduk;
    private String namaProduk;
    private double harga;
    private int stok;
    private String expired;
    
    private String lokasiRak = LOKASI_RAK_DEFAULT;
    private String catatan = CATATAN_DEFAULT;
    private boolean perluResep = false;
    
    public static int totalProdukDitambahkan = 0;
    
    public ProdukFarmasi(String idProduk, String namaProduk, double harga, int stok, String expired){
        if (idProduk == null || !idProduk.trim().matches(POLA_ID)) {
            throw new IllegalArgumentException("ID produk harus berformat 2 huruf kapital + 3 angka (contoh: OB003).");
        }
        
        if (namaProduk == null || namaProduk.trim().length() < PANJANG_MINIMAL_NAMA) {
            throw new IllegalArgumentException("Nama produk minimal " + PANJANG_MINIMAL_NAMA + " karakter.");
        }
        
        if(harga <= 0) {
            throw new IllegalArgumentException("Harga produk harus lebih dari 0!");
        }
        
        if (stok < 0) {
            throw new IllegalArgumentException("Stok tidak boleh negatif.");
        }
        
        if (expired == null || expired.isBlank()) {
            throw new IllegalArgumentException("Tanggal kedaluwarsa wajib diisi.");
        }
        
        this.idProduk = idProduk;
        this.namaProduk = namaProduk;
        this.harga = harga;
        this.stok = stok;
        this.expired = expired;
        totalProdukDitambahkan++;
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
    
    public void setHarga(double harga) {
        if (harga >= 0) {
            this.harga = harga;
        } else {
            System.out.println("Error: Harga tidak boleh negatif!");
        }
    }
    
    public void setStok(int stok) {
        if (stok >= 0) {
            this.stok = stok;
        }
    }
    
    public void tampilkanInfo() {
        System.out.printf("ID: %-5s | Nama Produk: %-15s | Harga: Rp%.2f | Stok: %d | Exp: %-10s ", 
                           this.idProduk, this.namaProduk, this.harga, this.stok, this.expired);
    }
    
    public String getInfoTeks() {
        return String.format("ID: %s | %s | Rp%,.0f | Stok: %d | Exp: %s",
                this.idProduk, this.namaProduk, this.harga, this.stok, this.expired);
    }
    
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
    
    public void updateStok(int jumlahMasuk) {
        if (jumlahMasuk <= 0) {
            throw new IllegalArgumentException("Jumlah restock harus lebih dari 0.");
        }
        this.stok += jumlahMasuk;
    }
}

