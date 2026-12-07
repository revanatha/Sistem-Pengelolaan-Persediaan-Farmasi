/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi;

/**
 *
 * @author Talitha Reva Nabila
 */

public class AlatKesehatan extends ProdukFarmasi implements DapatDiretur {
    private String kategoriAlat;
    
    public AlatKesehatan (String idProduk, String namaProduk, double harga, int stok, 
                          String expired, String kategoriAlat) throws Exception {
        super(idProduk, namaProduk, harga, stok, expired);
        if (kategoriAlat.isEmpty()) {
            throw new Exception("Kategori alat harus diisi!");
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
        System.out.println("[Retur] Kembalikan alat kesesehatan yang cacat produksi atau segel rusak beserta garansinya ke distributor utama.");
    }
}
