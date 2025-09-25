/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package LatihanTampilkanNilai1;

/**
 *
 * @author User
 */
public class Latihan1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int x,y,z;
        x = 42;
        y = x++;
        
        System.out.println(" ---Hasil Penambahan--- ");
        System.out.println(" x: " + x);
        System.out.println(" y: " + y);
        
        z = ++x;
        
        System.out.println(" x: " + x);
        System.out.println(" z: " + z);
        
        x = 42;
        y = x--;
        
        System.out.println(" ");
        System.out.println("---Hasil Pengurangan--- ");
        System.out.println(" x: " + x);
        System.out.println(" y: " + y);
        
        z = --x;
        System.out.println(" x: " + x);
        System.out.println(" z: " + z);
                
    }
    
}
