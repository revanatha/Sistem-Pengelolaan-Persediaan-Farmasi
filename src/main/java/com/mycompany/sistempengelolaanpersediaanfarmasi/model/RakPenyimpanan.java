/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi.model;

import java.io.Serializable;

/**
 *
 * @author Talitha Reva Nabila
 */
public class RakPenyimpanan implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String kodeRak;
    private int kapasitasRak;
    
    public RakPenyimpanan(String kodeRak, int kapasitasRak) {
        this.kodeRak = kodeRak;
        this.kapasitasRak = kapasitasRak;
    }
    
    public void statusRak() {
        System.out.println("[" + kodeRak + "] tersedia. Kapasitas: " + kapasitasRak);
    }
}
