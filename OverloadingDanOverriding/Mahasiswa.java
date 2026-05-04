/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package OverloadingDanOverriding;

/**
 *
 * @author WINDOWS
 */
class Mahasiswa extends Manusia {
    @Override
    void makan() {
        System.out.println("Mahasiswa makan di warung");
    }

    void tidur() {
        System.out.println("Mahasiswa tidur di kos");
    }
}
