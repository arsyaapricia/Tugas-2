/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package LatihanTampilkanNilai2;

/**
 *
 * @author User
 */
public class Latihan2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int w,x,y,z;
        x = 5; 
        w = 5;
        y = 8 - x++;
        z = 8 - ++w;
        
        System.out.println(" ---Hasil Penambahan2--- ");
        System.out.println(" x: " + x);
        System.out.println(" w: " + w);
        System.out.println(" y: " + y);
        System.out.println(" z: " + z);
        
        x = 5;
        w = 5;
        y = 8 - x--;
        z = 8 - --w;
        
        System.out.println(" ");
        System.out.println(" ---Hasil Pengurangan2--- ");
        System.out.println(" x: " + x);
        System.out.println(" w: " + w);
        System.out.println(" y: " + y);
        System.out.println(" z: " + z);
       
    }
    
}
