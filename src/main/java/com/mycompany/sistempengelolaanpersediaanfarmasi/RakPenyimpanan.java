/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi;

/**
 *
 * @author Talitha Reva Nabila
 */
public class RakPenyimpanan {
    private String kodeRak;
    private int kapasitasRak;
    
    public RakPenyimpanan(String kodeRak, int kapasitasRak) {
        this.kodeRak = kodeRak;
        this.kapasitasRak = kapasitasRak;
    }
    
    public void statusRak() {
        System.out.println("[Rak " + kodeRak + "] tersedia. Kapasitas: " + kapasitasRak);
    }
}
