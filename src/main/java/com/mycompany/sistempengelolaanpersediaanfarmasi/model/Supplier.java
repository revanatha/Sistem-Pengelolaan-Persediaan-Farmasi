/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi.model;

import java.io.Serializable;

/**
 * Entitas supplier. Seluruh aturan validasi supplier ditegakkan di konstruktor (Single Source of Truth).
 *
 * @author Talitha Reva Nabila
 */
public class Supplier implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public static final String POLA_ID = "S\\d{2,3}";
    public static final String POLA_KONTAK = "\\+?[0-9\\-]{7,15}";
    public static final int PANJANG_MINIMAL_NAMA = 3;
    
    private String idSupplier;
    private String namaSupplier;
    private String noKontak;
    
    /**
     * Membuat supplier baru.
     *
     * @param idSupplier   ID supplier, huruf S + 2-3 angka (contoh: S03)
     * @param namaSupplier nama supplier, minimal {@value #PANJANG_MINIMAL_NAMA} karakter
     * @param noKontak     nomor kontak, 7-15 digit (boleh diawali + dan memakai tanda hubung)
     * @throws IllegalArgumentException jika ada data yang melanggar aturan validasi
     */
    public Supplier(String idSupplier, String namaSupplier, String noKontak) {
        if (idSupplier == null || !idSupplier.trim().matches(POLA_ID)) {
            throw new IllegalArgumentException("ID supplier harus berformat huruf S + 2-3 angka (contoh: S03).");
        }
        
        if (namaSupplier == null || namaSupplier.trim().length() < PANJANG_MINIMAL_NAMA) {
            throw new IllegalArgumentException("Nama supplier minimal " + PANJANG_MINIMAL_NAMA + " karakter.");
        }
        
        if (noKontak == null || !noKontak.trim().matches(POLA_KONTAK)) {
            throw new IllegalArgumentException("Format kontak tidak valid (7-15 digit, contoh: 0721-445566).");
        }
        
        this.idSupplier = idSupplier.trim();
        this.namaSupplier = namaSupplier.trim();
        this.noKontak = noKontak.trim();
    }
    
    public String getIdSupplier() {
        return idSupplier;
    }
    
    public String getNamaSupplier() {
        return namaSupplier;
    }
    
    public String getNoKontak() {
        return noKontak;
    }
}
