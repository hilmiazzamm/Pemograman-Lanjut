/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inheritance;

/**
 *
 * @author Hilmiazzam
 */
//SuperClass
 abstract class bidangDuaDimensi {
    protected String nama;
    //Constructor
    public bidangDuaDimensi(String nama) {
        this.nama = nama;
    }
    //MethodInfo untuk nama
    public void info() {
        System.out.println("nama :" + nama);
    }
    //Method luas
    public abstract double luas();
}
//SubClass bujurSangkar
class bujurSangkar extends bidangDuaDimensi {
    private int sisi;
    public bujurSangkar (String nama, int sisi) {
        super(nama);
        this.sisi = sisi;
    }
    //Method luas 
    public double luas() {
        return sisi*sisi;
    }
}
//subClass Lingkaran
class Lingkaran extends bidangDuaDimensi {
    private double jariJari;
    //constructor
    public Lingkaran(String nama, double jariJari) {
        super(nama);
        this.jariJari = jariJari;
    }
    //mthod luas
    public double luas() {
        return Math.PI * jariJari * jariJari;
    }
}

public class LatihanInheritance {
    public static void main(String[] args) {
        bujurSangkar bujursangkar = new bujurSangkar("Bujur Sangkar", 5);
        bujursangkar.info();
        System.out.println("Luas: " + bujursangkar.luas());
        System.out.println("");
        
        Lingkaran lingkaran = new Lingkaran("Lingkaran", 7);
        lingkaran.info();
        System.out.println("Luas: " + lingkaran.luas());
    }
}
