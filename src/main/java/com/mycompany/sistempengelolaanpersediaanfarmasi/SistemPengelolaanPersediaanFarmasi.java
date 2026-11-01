/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistempengelolaanpersediaanfarmasi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Talitha Reva Nabila
 */

public class SistemPengelolaanPersediaanFarmasi {
    
    public static void cariProduk(String namaProduk, ArrayList<ProdukFarmasi> daftarProduk) throws ProdukTidakDitemukanException {
        System.out.println("Mencari produk berdasarkan nama: " + namaProduk);
        boolean ditemukan = false;
        for (int i = 0; i < daftarProduk.size(); i++) {
            if (daftarProduk.get(i).getNamaProduk().equalsIgnoreCase(namaProduk)) {
                daftarProduk.get(i).tampilkanInfo();
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            throw new ProdukTidakDitemukanException("Gagal: Produk " + namaProduk + " tidak ditemukan.");
        }
    }
    
    public static void simulasiSimpan(ProdukFarmasi item) {
        item.caraSimpan();
    }

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        ArrayList<ProdukFarmasi> daftarProduk = new ArrayList<>();
        
        HashMap<String, String> dataApoteker = new HashMap<>();
        
        boolean isRunning = true;
            
        System.out.println("==============================================");
        System.out.println("    SISTEM PENGELOLAAN PERSEDIAAN FARMASI!    ");
        System.out.println("==============================================");            
            
        while(isRunning) {
            System.out.println("\nMenu Utama:");
            System.out.println("1. Tambah Produk Farmasi");
            System.out.println("2. Lihat Daftar Produk");
            System.out.println("3. Cari Produk");
            System.out.println("4. Manajemen Apoteker");
            System.out.println("5. Update Produk");
            System.out.println("6. Keluar");
            System.out.print("Pilih Menu (1-6): ");
            
            try {
                int pilihan = scanner.nextInt();
                scanner.nextLine();
                
                switch(pilihan) {
                    case 1 :
                        System.out.println("\n-- Pilih Kategori Produk --");
                        System.out.println("1. Obat");
                        System.out.println("2. Alat Kesehatan");
                        System.out.println("3. Kosmetik");
                        System.out.print("Pilihan (1/2/3): ");

                        int kategori = scanner.nextInt();
                        scanner.nextLine();
                            
                        System.out.print("Masukkan ID Produk: ");
                        String idProduk = scanner.nextLine();
                            
                        System.out.print("Masukkan Nama Produk: ");
                        String namaProduk = scanner.nextLine();
                            
                        System.out.print("Masukkan Harga Produk: ");
                        double harga = scanner.nextInt();
                        scanner.nextLine();
                        
                        System.out.print("Masukkan Stok Produk: ");
                        int stok = scanner.nextInt();
                        scanner.nextLine();
                        
                        System.out.print("Masukkan Tanggal Kedaluwarsa: ");
                        String expired = scanner.nextLine();
                            
                        if (kategori == 1) {
                            System.out.print("Masukkan Dosis Obat: ");
                            String dosis = scanner.nextLine();
                            
                            System.out.print("Masukkan Jenis Obat: ");
                            String jenis = scanner.nextLine();
                            scanner.nextLine();
                            
                            daftarProduk.add(new Obat(idProduk, namaProduk, harga, stok, expired, dosis, jenis));
                        } else if (kategori == 2) {
                            System.out.print("Masukkan Kategori Alat: ");
                            String kategoriAlat = scanner.nextLine();
                            scanner.nextLine();
                            
                            daftarProduk.add(new AlatKesehatan(idProduk, namaProduk, harga, stok, expired, kategoriAlat));
                        } else if (kategori == 3) {
                            System.out.print("Masukkan Jenis Kulit: ");
                            String jenisKulit = scanner.nextLine();
                            
                            System.out.print("Masukkan Area Penggunaan: ");
                            String areaPenggunaan = scanner.nextLine();
                            scanner.nextLine();
                            
                            daftarProduk.add(new Kosmetik(idProduk, namaProduk, harga, stok, expired, jenisKulit, areaPenggunaan));
                        }
                            
                        System.out.println("Produk berhasil ditambahkan. (Total Produk: " + daftarProduk.size() + ")");
                    
                        System.out.print("Tekan Enter untuk melanjutkan...");
                        scanner.nextLine();
                    
                        break;
                    case 2:
                        System.out.println("\n Daftar Produk Farmasi ");
                        if (daftarProduk.isEmpty()) {
                            System.out.println("Belum ada produk yang ditambahkan");
                        } else {
                            for (int i = 0; i < daftarProduk.size(); i++) {
                                System.out.print((i + 1) + ". ");
                                daftarProduk.get(i).tampilkanInfo();
                                simulasiSimpan(daftarProduk.get(i));
                            
                                daftarProduk.get(i).prosedurAuditFisik();
                                if (daftarProduk.get(i) instanceof DapatDiretur) {
                                    DapatDiretur barangRetur = (DapatDiretur) daftarProduk.get(i);
                                    barangRetur.prosedurReturSupplier();
                                }
                                if (daftarProduk.get(i) instanceof RegulasiKetat) {
                                    RegulasiKetat barangRegulasi = (RegulasiKetat) daftarProduk.get(i);
                                    barangRegulasi.buatLaporanBPOM();
                                }
                            
                                System.out.println();
                            }
                            
                            System.out.println("\nTotal Produk Farmasi yang Terdaftar: " + ProdukFarmasi.totalProdukDitambahkan);
                        }
                    
                        System.out.print("Tekan Enter untuk melanjutkan...");
                        scanner.nextLine();
                    
                        break;
                    case 3:
                        System.out.println("\n Cari Produk ");
                        System.out.print("Masukkan Nama Produk: ");
                        String kataKunci= scanner.nextLine();
                        
                        try {
                            cariProduk(kataKunci, daftarProduk);
                        } catch (ProdukTidakDitemukanException e) {
                            System.out.println("Peringatan: " + e.getMessage());
                        } finally {
                            System.out.println("-> Sesi pencarian selesai dieksekusi.");
                        }
                        
                        System.out.print("Tekan Enter untuk melanjutkan...");
                        scanner.nextLine();
                    
                        break;
                        
                    case 4: 
                        System.out.println("\n  Kelola Apoteker  ");
                        System.out.println("1. Tambah Apoteker Baru");
                        System.out.println("2. Cari Apoteker via STRA");
                        System.out.println("3. Tampilkan Semua Apoteker");
                        System.out.print("Pilih: ");
                        int menuApoteker = scanner.nextInt();
                        scanner.nextLine();
                        
                        if (menuApoteker == 1) {
                            System.out.print("Masukkan STRA (Sebagai Key): ");
                            String stra = scanner.nextLine();
                            System.out.print("Masukkan Nama Lengkap (Sebagai Value): ");
                            String nama = scanner.nextLine();
                            
                            dataApoteker.put(stra, nama);
                            System.out.println("Berhasil menambahkan apoteker!");
                        } else if (menuApoteker == 2) {
                            System.out.print("Masukkan STRA yang dicari: ");
                            String searchSTRA = scanner.nextLine();
                            
                            if (dataApoteker.containsKey(searchSTRA)) {
                                System.out.println("Ditemukan! Nama: " + dataApoteker.get(searchSTRA));
                            } else {
                                System.out.println("Apoteker dengan STRA tersebut tidak terdaftar.]");
                            }
                        } else if (menuApoteker == 3) {
                            System.out.println("Total Apoteker Terdaftar: " + dataApoteker.size());
                            for (String keySTRA : dataApoteker.keySet()) {
                                System.out.println("- STRA: " + keySTRA + " | Nama: " + dataApoteker.get(keySTRA));
                            }
                        }
                        
                        System.out.print("Tekan Enter untuk melanjutkan...");
                        scanner.nextLine();
                        break;
                    case 5:
                        System.out.println("\n  Update Stok  ");
                        
                        if (daftarProduk.size() == 0) {
                            System.out.println("Belum ada produk yang tersimpan.");
                        } else {
                            System.out.print("Masukkan nama produk yang akan di-update: ");
                            String namaUpdate = scanner.nextLine();
                            boolean namaDitemukan = false;
                        
                            for (int i = 0; i < daftarProduk.size(); i++) {
                                if (daftarProduk.get(i).getNamaProduk().equalsIgnoreCase(namaUpdate)) {
                                    namaDitemukan = true;
                                    System.out.println("Produk ditemukan: " + daftarProduk.get(i).getNamaProduk() + " | Stok saat ini: " + daftarProduk.get(i).getStok());
                                    System.out.println("1. Tambah Stok");
                                    System.out.println("2. Kurangi Stok (Terjual/Kedaluwarsa/Rusak)");
                                    System.out.print("Pilih (1/2): ");
                                    
                                    int tipeUpdate = scanner.nextInt();
                                    scanner.nextLine();
                                    
                                    if (tipeUpdate == 1) {
                                        System.out.print("Masukkan jumlah stok yang ditambahkan: ");
                                        int jumlah = scanner.nextInt();
                                        scanner.nextLine();
                                        daftarProduk.get(i).updateStok(jumlah);
                                    } else if (tipeUpdate == 2) {
                                        System.out.print("Masukkan jumlah stok dikurangi: ");
                                        int jumlah = scanner.nextInt();
                                        scanner.nextLine();
                                        
                                        System.out.print("Masukkan alasan (terjual/kedaluwarsa/rusak): ");
                                        String alasan = scanner.nextLine();
                                        
                                        daftarProduk.get(i).updateStok(jumlah, alasan);
                                    } else {
                                        System.out.println("Pilihan tidak valid.");
                                    }
                                }
                            }
                        }
                        break;
                    case 6:
                        System.out.println("Terima kasih telah menggunakan Sistem Pengelolaan Persediaan Farmasi.");
                        isRunning = false;
                        break;
                    default:
                        System.out.println("Pilihan tidak valid. Silahkan masukkan angka 1-5.");
                        scanner.nextLine();
                        break;
                }
            } 
            catch (InputMismatchException e) {
                System.out.println("\n[FATAL ERROR] Input tidak valid! Anda harus memasukkan angka.");
                scanner.nextLine();
            }
            catch (Exception e) {
                System.out.println("\n[ERROR SISTEM] Terjadi kegagalan: " + e.getMessage());
            }
        }
    }
}
