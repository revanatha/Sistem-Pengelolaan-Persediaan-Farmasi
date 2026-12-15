/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi.model;

/**
 * Produk farmasi berjenis obat (dapat diretur dan diawasi BPOM).
 *
 * @author Talitha Reva Nabila
 */
public class Obat extends ProdukFarmasi implements DapatDiretur, RegulasiKetat {
    private static final long serialVersionUID = 1L;
    private String dosis;
    private String jenis;
   
    /**
     * Membuat obat baru.
     *
     * @param idProduk   ID produk (lihat {@link ProdukFarmasi})
     * @param namaProduk nama produk
     * @param harga      harga, harus lebih dari 0
     * @param stok       stok awal, tidak boleh negatif
     * @param expired    tanggal kedaluwarsa format yyyy-MM-dd
     * @param dosis      dosis obat, wajib diisi
     * @param jenis      jenis obat (tablet, kapsul, dst.), wajib diisi
     * @throws IllegalArgumentException jika ada data yang melanggar aturan validasi
     */
    public Obat(String idProduk, String namaProduk, double harga, int stok, 
                String expired, String dosis, String jenis) {
        super(idProduk, namaProduk, harga, stok, expired);
        if (dosis == null || dosis.isBlank()) {
            throw new IllegalArgumentException("Dosis obat wajib diisi!");
        }
        
        if (jenis == null || jenis.isBlank()) {
            throw new IllegalArgumentException("Jenis obat wajib diisi!");
        }
        
        this.dosis = dosis;
        this.jenis = jenis;
    }
    
    @Override
    public void tampilkanInfo(){
        System.out.print("[Obat] ");
        super.tampilkanInfo();
        System.out.printf(" | Dosis: %-5s | Jenis: %-5s\n", this.dosis, this.jenis);
    }
    
    @Override
    public String getInfoTeks() {
        return "[Obat] " + super.getInfoTeks()
                + String.format(" | Dosis: %s | Jenis: %s", this.dosis, this.jenis);
    }
    
    @Override
    public void caraSimpan() {
        System.out.println("SOP Simpan Obat: Simpan di tempat yang sejuk dan hindari sinar matahari langsung agar zat aktif tidak rusak.");
    }
    
    @Override
    public void prosedurAuditFisik() {
        System.out.println("SOP Audit Obat: Cek keutuhan botol, pastikan tidak ada perubahan warna pada tablet/sirup, dan cocokkan batch number.");
    }
    
    @Override
    public void prosedurReturSupplier() {
        System.out.println("[Retur] Kumpulkan obat rusak/expired, pisahkan di lemari karantina, lalu hubungi Pedagang Besar Farmasi.");
    }
    
    @Override
    public void buatLaporanBPOM() {
        System.out.println("[Regulasi] Catat kartu stok masuk-keluar untuk pelaporan e-NAPZA/SIPO BPOM bulanan.");
    }
}
