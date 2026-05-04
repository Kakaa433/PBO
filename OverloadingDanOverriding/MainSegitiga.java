/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package OverloadingDanOverriding;

/**
 *
 * @author WINDOWS
 */
public class MainSegitiga {
    public static void main(String[] args) {
        Segitiga s = new Segitiga();

        System.out.println("Total Sudut (1): " + s.totalSudut(60));
        System.out.println("Total Sudut (2): " + s.totalSudut(60, 50));
        System.out.println("Keliling 3 sisi: " + s.keliling(3, 4, 5));
        System.out.println("Keliling 2 sisi: " + s.keliling(3, 4));
    }
}
