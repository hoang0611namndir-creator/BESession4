/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package b4;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class B4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap bound");
        int bound = Integer.parseInt(sc.nextLine());
        int[] arr = new int[bound];
        for (int i = 0; i < bound ; i++) {
            System.out.println("nhap phan tu " + i);
            arr[i] = Integer.parseInt(sc.nextLine());
        }
        if(arr.length == 0){
            System.out.println("mang rong");
        }
        int ind = 0;
        int[] arr2 = new int[bound];
        for (int i = 0; i < bound ; i++) {
            if(arr[i] %2 == 0){
                arr2[ind] = arr[i];
                ind++;
            }
        }
        for (int i = 0; i < bound ; i++) {
            if(arr[i] %2 != 0){
                arr2[ind] = arr[i];
                ind++;
            }
        }
        System.out.println(Arrays.toString(arr2));
    }
    
}
