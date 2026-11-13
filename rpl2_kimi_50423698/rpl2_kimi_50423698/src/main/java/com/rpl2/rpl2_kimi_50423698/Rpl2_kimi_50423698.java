/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.rpl2.rpl2_kimi_50423698;

/**
 *
 * @author user
 */
import Controller.ControllerMahasiswa;
import View.ViewMahasiswa;

public class Rpl2_kimi_50423698 {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            ViewMahasiswa view = new ViewMahasiswa();
            new ControllerMahasiswa(view);
            view.tampilkan();
        });
    }
}