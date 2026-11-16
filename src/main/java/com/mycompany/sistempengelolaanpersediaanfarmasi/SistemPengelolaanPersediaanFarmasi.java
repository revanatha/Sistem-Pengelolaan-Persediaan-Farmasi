/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistempengelolaanpersediaanfarmasi;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Talitha Reva Nabila
 */

public class SistemPengelolaanPersediaanFarmasi {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        Apotek apotek = new Apotek("Apotek Sehat Sentosa");
            
        System.out.println("==============================================");
        System.out.println("    SISTEM PENGELOLAAN PERSEDIAAN FARMASI!    ");
        System.out.println("==============================================");  
        
        apotek.inisialisasiSistem();
        
        apotek.muatDataDariFile();
        
        boolean isRunning = true;
        
            
        while(isRunning) {
            System.out.println("\nMenu Utama:");
            System.out.println("1. Tambah Produk Farmasi");
            System.out.println("2. Lihat Daftar Produk");
            System.out.println("3. Cari Produk");
            System.out.println("4. Manajemen Supplier");
            System.out.println("5. Proses Restock");
            System.out.println("6. Baca File Log Restock");
            System.out.println("7. Simpan & Keluar");
            System.out.print("Pilih Menu (1-7): ");
            
            try {
                int pilihan = scanner.nextInt();
                scanner.nextLine();
                
                switch(pilihan) {
                    case 1 :
                        System.out.println("\n--- Pilih Kategori Produk ---");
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
                            
                            apotek.tambahProduk(new Obat(idProduk, namaProduk, harga, stok, expired, dosis, jenis));
                        } else if (kategori == 2) {
                            System.out.print("Masukkan Kategori Alat: ");
                            String kategoriAlat = scanner.nextLine();
                            
                            apotek.tambahProduk(new AlatKesehatan(idProduk, namaProduk, harga, stok, expired, kategoriAlat));
                        } else if (kategori == 3) {
                            System.out.print("Masukkan Jenis Kulit: ");
                            String jenisKulit = scanner.nextLine();
                            
                            System.out.print("Masukkan Area Penggunaan: ");
                            String areaPenggunaan = scanner.nextLine();
                            
                            apotek.tambahProduk(new Kosmetik(idProduk, namaProduk, harga, stok, expired, jenisKulit, areaPenggunaan));
                        }
                            
                        System.out.println("Produk berhasil ditambahkan.");
                        System.out.print("Tekan Enter untuk melanjutkan...");
                        scanner.nextLine();
                    
                        break;
                    case 2:
                        System.out.println("\n--- Daftar Produk Farmasi ---");
                        apotek.lihatSemuaProduk();
                    
                        System.out.print("Tekan Enter untuk melanjutkan...");
                        scanner.nextLine();
                    
                        break;
                    case 3:
                        System.out.println("\n--- Cari Produk ---");
                        System.out.print("Masukkan Nama Produk: ");
                        String kataKunci= scanner.nextLine();
                        
                        try {
                            apotek.cariProduk(kataKunci);
                        } catch (ProdukTidakDitemukanException e) {
                            System.out.println("Peringatan: " + e.getMessage());
                        } finally {
                            System.out.println("-> Sesi pencarian selesai dieksekusi.");
                        }
                        
                        System.out.print("Tekan Enter untuk melanjutkan...");
                        scanner.nextLine();
                    
                        break;
                        
                    case 4: 
                        System.out.println("\n--- Kelola Supplier ---");
                        System.out.println("1. Tambah Supplier Baru");
                        System.out.println("2. Cari Supplier via ID");
                        System.out.println("3. Tampilkan Semua Supplier");
                        System.out.print("Pilih: ");
                        int menuSupplier = scanner.nextInt();
                        scanner.nextLine();
                        
                        if (menuSupplier == 1) {
                            System.out.print("Masukkan ID Supplier: ");
                            String id = scanner.nextLine();
                            System.out.print("Masukkan Nama Supplier: ");
                            String nama = scanner.nextLine();
                            System.out.print("Masukkan Kontak: ");
                            String kontak = scanner.nextLine();
                            apotek.tambahSupplier(new Supplier(id, nama, kontak));
                        } else if (menuSupplier == 2) {
                            System.out.print("Masukkan ID Supplier yang dicari: ");
                            apotek.cariSupplier(scanner.nextLine());
                        } else if (menuSupplier == 3) {
                            apotek.lihatSemuaSupplier();
                        }
                        
                        System.out.print("Tekan Enter untuk melanjutkan...");
                        scanner.nextLine();
                        break;
                    case 5:
                        System.out.println("\n--- Fitur Proses Restock Persediaan (Association) ---");
                        System.out.print("Masukkan ID Supplier: ");
                        String idSupplier = scanner.nextLine();
                        Supplier supplier = apotek.getSupplier(idSupplier);

                        if (supplier == null) {
                            System.out.println("Gagal: Supplier tidak terdaftar di sistem!");
                        } else if (apotek.getJumlahProduk() == 0) {
                            System.out.println("Gagal: Belum ada produk terdaftar untuk di-restock.");
                        } else {
                            apotek.lihatSemuaProduk();
                            System.out.print("\nPilih Nomor Urut Produk yang ingin di-restock: ");
                            int noProduk = scanner.nextInt() - 1; 
                            System.out.print("Masukkan Jumlah Barang Masuk: ");
                            int jumlahMasuk = scanner.nextInt();
                            scanner.nextLine();

                            if (noProduk >= 0 && noProduk < apotek.getJumlahProduk()) {
                                ProdukFarmasi produk = apotek.getProdukByIndex(noProduk);
                                ProsesRestock.eksekusiRestock(supplier, produk, jumlahMasuk);
                            } else {
                                System.out.println("Nomor produk tidak valid!");
                            }
                        }
                        System.out.print("Tekan Enter untuk melanjutkan...");
                        scanner.nextLine();
                        break;
                    case 6:
                        apotek.bacaLogRestock();
                    case 7:
                        System.out.println("Menyimpan sesi ke database internal...");
                        apotek.simpanDataKeFile();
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
