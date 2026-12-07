/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi;

/**
 *
 * @author Talitha Reva Nabila
 */
public class Kosmetik extends ProdukFarmasi implements RegulasiKetat {
    private String jenisKulit;
    private String areaPenggunaan;
    
    public Kosmetik(String idProduk, String namaProduk, double harga, int stok, String expired, 
                    String jenisKulit, String areaPenggunaan) throws Exception {
        super(idProduk, namaProduk, harga, stok, expired);
        if (jenisKulit.isEmpty()) {
            throw new Exception("Jenis kulit harus diisi!");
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
