/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aplikasihotel;

import hotel.view.FormLogin;

public class AplikasiHotel{
    public static void main(String[] args) {
        System.out.println("Aplikasi dimulai..."); // Cek apakah ini muncul di Output NetBeans
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                FormLogin login = new FormLogin();
                login.setVisible(true);
                System.out.println("Form Login seharusnya muncul sekarang.");
            }
        });
    }
}
