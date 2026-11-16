/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi;

import java.io.Serializable;

/**
 *
 * @author Talitha Reva Nabila
 */
public class Supplier implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String idSupplier;
    private String namaSupplier;
    private String noKontak;
    
    public Supplier(String idSupplier, String namaSupplier, String noKontak) {
        this.idSupplier = idSupplier;
        this.namaSupplier = namaSupplier;
        this.noKontak = noKontak;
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
