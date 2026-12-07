/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi;

import java.io.Serializable;

/**
 *
 * @author Talitha Reva Nabila
 */
public abstract class ProdukFarmasi implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String idProduk;
    private String namaProduk;
    private double harga;
    private int stok;
    private String expired;
    
    private String lokasiRak = "Rak Umum";
    private String catatan = "-";
    private boolean perluResep = false;
    
    public static int totalProdukDitambahkan = 0;
    
    public ProdukFarmasi(String idProduk, String namaProduk, double harga, int stok, String expired) throws Exception {
        if(harga <= 0) {
            throw new Exception("Harga produk harus lebih dari 0!");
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
        return (lokasiRak == null || lokasiRak.isBlank()) ? "Rak Umum" : lokasiRak;
    }
    
    public void setLokasiRak(String lokasiRak) {
        this.lokasiRak = lokasiRak;
    }
    
    public String getCatatan() {
        return (catatan == null || catatan.isBlank()) ? "-" : catatan;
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
        this.stok += jumlahMasuk;
        System.out.println("Stok saat ini   : " + this.stok);
    }
}

