/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi.model;

/**
 * Produk farmasi berjenis alat kesehatan (dapat diretur ke distributor).
 *
 * @author Talitha Reva Nabila
 */
public class AlatKesehatan extends ProdukFarmasi implements DapatDiretur {
    private static final long serialVersionUID = 1L;
    private String kategoriAlat;
    
    /**
     * Membuat alat kesehatan baru.
     *
     * @param idProduk     ID produk (lihat {@link ProdukFarmasi})
     * @param namaProduk   nama produk
     * @param harga        harga, harus lebih dari 0
     * @param stok         stok awal, tidak boleh negatif
     * @param expired      tanggal kedaluwarsa format yyyy-MM-dd
     * @param kategoriAlat kategori alat, wajib diisi
     * @throws IllegalArgumentException jika ada data yang melanggar aturan validasi
     */
    public AlatKesehatan (String idProduk, String namaProduk, double harga, int stok, 
                          String expired, String kategoriAlat) {
        super(idProduk, namaProduk, harga, stok, expired);
        if (kategoriAlat == null || kategoriAlat.isBlank()) {
            throw new IllegalArgumentException("Kategori alat harus diisi!");
        }
        this.kategoriAlat = kategoriAlat;
    }
    
    @Override
    public void tampilkanInfo(){
        System.out.print("[Alat Kesehatan] ");
        super.tampilkanInfo();
        System.out.printf(" | Kategori Alat: %-15s\n", this.kategoriAlat);
    }
    
    @Override
    public String getInfoTeks() {
        return "[Alat Kesehatan] " + super.getInfoTeks()
                + String.format(" | Kategori Alat: %s", this.kategoriAlat);
    }
    
    @Override
    public void caraSimpan() {
        System.out.println("SOP Simpan Alkes: Simpan di tempat yang kering dan higienis.");
    }
    
    @Override
    public void prosedurAuditFisik() {
        System.out.println("SOP Audit Alkes: Pastikan segel kemasan steril tidak robek dan tidak ada bagian logam yang berkarat.");
    }
    
    @Override
    public void prosedurReturSupplier() {
        System.out.println("[Retur] Kembalikan alat kesehatan yang cacat produksi atau segel rusak beserta garansinya ke distributor utama.");
    }
}
