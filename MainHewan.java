/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Pratikum26042026;

/**
 *
 * @author acer
 */
public class MainHewan {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     Hewan hewanku= new Hewan("Makhluk Hidup");
     Kucing kucingku=new Kucing("Boby");
     Anjing anjingku=new Anjing("Helly");
     
     System.out.println("Tampilkan akses super class hewan");
     hewanku.tampilkanNama();
     hewanku.bersuara();
     
     System.out.println("Tampilkan akses sub class kucing");
     kucingku.tampilkanNama();
     kucingku.bersuara();
     
     System.out.println("Tampilkan akses sub anjing");
     anjingku.tampilkanNama();
     anjingku.bersuara();
    }
    
}
