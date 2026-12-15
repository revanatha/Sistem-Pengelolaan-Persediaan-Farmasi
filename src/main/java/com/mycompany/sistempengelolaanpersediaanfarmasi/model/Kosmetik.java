/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi.model;

/**
 * Produk farmasi berjenis kosmetik (diawasi BPOM).
 *
 * @author Talitha Reva Nabila
 */
public class Kosmetik extends ProdukFarmasi implements RegulasiKetat {
    private static final long serialVersionUID = 1L;
    private String jenisKulit;
    private String areaPenggunaan;
    
    /**
     * Membuat kosmetik baru.
     *
     * @param idProduk       ID produk (lihat {@link ProdukFarmasi})
     * @param namaProduk     nama produk
     * @param harga          harga, harus lebih dari 0
     * @param stok           stok awal, tidak boleh negatif
     * @param expired        tanggal kedaluwarsa format yyyy-MM-dd
     * @param jenisKulit     jenis kulit sasaran, wajib diisi
     * @param areaPenggunaan area penggunaan, wajib diisi
     * @throws IllegalArgumentException jika ada data yang melanggar aturan validasi
     */
    public Kosmetik(String idProduk, String namaProduk, double harga, int stok, String expired, 
                    String jenisKulit, String areaPenggunaan){
        super(idProduk, namaProduk, harga, stok, expired);
        if (jenisKulit == null || jenisKulit.isBlank()) {
            throw new IllegalArgumentException("Jenis kulit harus diisi!");
        }
        
        if (areaPenggunaan == null || areaPenggunaan.isBlank()) {
            throw new IllegalArgumentException("Area penggunaan harus diisi!");
        }
        
        this.jenisKulit = jenisKulit;
        this.areaPenggunaan = areaPenggunaan;
    }
    
    @Override
    public void tampilkanInfo(){
        System.out.print("[Kosmetik] ");
        super.tampilkanInfo();
        System.out.printf(" | Jenis Kulit: %-15s | Area Penggunaan: %-10s\n", this.jenisKulit, this.areaPenggunaan);
    }
    
    @Override
    public String getInfoTeks() {
        return "[Kosmetik] " + super.getInfoTeks()
                + String.format(" | Jenis Kulit: %s | Area: %s", this.jenisKulit, this.areaPenggunaan);
    }
    
    @Override
    public void caraSimpan() {
        System.out.println("SOP Simpan Kosmetik: Simpan di suhu ruang, pastikan tertutup rapat, dan hindari paparan sinar matahari langsung.");
    }
    
    @Override
    public void prosedurAuditFisik() {
        System.out.println("SOP Audit Kosmetik: Periksa kebocoran pada tube/botol dan pastikan tidak ada perubahan bau kimia.");
    }
    
    @Override
    public void buatLaporanBPOM() {
        System.out.println("[Regulasi] Pastikan nomor notifikasi (NA) terdaftar aktif dan tidak ada peringatan penarikan publik dari BPOM.");
    }
}
