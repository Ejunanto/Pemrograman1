/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Latihan;

/**
 *
 * @author ejuna
 */
import java.util.Scanner;
public class Latihan1 {
    
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int pilihan;
        
        System.out.println("Input Pilihan: ");
        System.out.println("1. Pilihan Satu");
        System.out.println("2. Pilihan Dua");
        System.out.println("Pilihan: ");
        
        pilihan = input.nextInt();
        
        if(pilihan == 1){
            System.out.println("Ayam Geprek");
        }else if(pilihan == 2) {
            System.out.println("Mie Geprek");
        }else{
            System.out.println("Pilihan Salah");
        }
    }
}
