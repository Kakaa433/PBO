/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package OverloadingDanOverriding;

/**
 *
 * @author WINDOWS
 */
class Dosen extends Manusia {
    @Override
    void makan() {
        System.out.println("Dosen makan di kantin kampus");
    }

    void lembur() {
        System.out.println("Dosen lembur mengajar");
    }
}
