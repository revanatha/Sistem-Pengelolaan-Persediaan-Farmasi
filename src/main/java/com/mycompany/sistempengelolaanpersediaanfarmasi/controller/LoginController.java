/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengelolaanpersediaanfarmasi.controller;


import java.util.function.Consumer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/**
 * Controller halaman login petugas.
 *
 * @author Talitha Reva Nabila
 */
 
public class LoginController {
    private static final String USERNAME_PETUGAS = "admin";
    private static final String PASSWORD_PETUGAS = "1234";
    private static final String TIPS_AWAL = "Tips: Tekan Enter untuk masuk, atau ESC untuk reset form.";
    private static final String STYLE_INFO = "-fx-font-size: 11px; -fx-text-fill: #666666;";
    private static final String STYLE_ERROR = "-fx-font-size: 11px; -fx-text-fill: #dc2626;";
    private static final String STYLE_SHORTCUT = "-fx-font-size: 11px; -fx-text-fill: #0284c7;";
    
    @FXML private TextField tfUsername;
    @FXML private PasswordField pfPassword;
    @FXML private Label lblInfoLogin;
    
    private Consumer<String> onLoginSuccess;
    
    public void setOnLoginSuccess(Consumer<String> onLoginSuccess) {
        this.onLoginSuccess = onLoginSuccess;
    }
    
    @FXML
    private void handleLogin(ActionEvent event) {
        String user = tfUsername.getText().trim();
        String pass = pfPassword.getText();
        
        if (USERNAME_PETUGAS.equalsIgnoreCase(user) && PASSWORD_PETUGAS.equals(pass)) {
            bersihkanForm();
            tampilkanInfo(TIPS_AWAL, STYLE_INFO);
            if (onLoginSuccess != null) {
                onLoginSuccess.accept(user);
            }
        } else {
            tampilkanInfo("Login gagal! Gunakan username '" + USERNAME_PETUGAS
                    + "' dan password '" + PASSWORD_PETUGAS + "'.", STYLE_ERROR);
        }
    }
    
    @FXML
    private void handleReset(ActionEvent event) {
        bersihkanForm();
        tampilkanInfo("Form login telah dibersihkan.", STYLE_INFO);
    }
    

    public void handleShortcutReset() {
        bersihkanForm();
        tampilkanInfo("Shortcut [ESC] ditekan: Form direset.", STYLE_SHORTCUT);
    }
    
    private void bersihkanForm() {
        tfUsername.clear();
        pfPassword.clear();
    }
    
    private void tampilkanInfo(String pesan, String style) {
        lblInfoLogin.setText(pesan);
        lblInfoLogin.setStyle(style);
    }
}
