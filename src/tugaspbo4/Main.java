/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugaspbo4;

/**
 *
 * @author musti
 */
public class Main {
    public static void main(String[] args) {
        BangunRuang balok = new Balok(4, 3, 2);
        BangunRuang kubus = new Kubus(5);

        System.out.println("=== BALOK ===");
        System.out.println("Volume: " + balok.hitungVolume());
        System.out.println("Luas Permukaan: " + balok.hitungLuasPermukaan());

        System.out.println("\n=== KUBUS ===");
        System.out.println("Volume: " + kubus.hitungVolume());
        System.out.println("Luas Permukaan: " + kubus.hitungLuasPermukaan());
    }
    
}
