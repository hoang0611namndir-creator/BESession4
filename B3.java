/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package b3;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class B3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.println("nhap bound");
        int bound = Integer.parseInt(sc.nextLine());
        int[] arr = new int[bound];
        Random rd = new Random();
        System.out.println("Nhap so can tim");
        int tim = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < bound-1; i++) {
            arr[i] = rd.nextInt(10);
        }
        System.out.println("Mang");
        System.out.println(Arrays.toString(arr));
        
        for (int i = 0; i < bound -1; i++) {
            int min = i;
            for (int j = i; j < bound -1; j++) {
                if(arr[min] > arr[j]){
                    min = j;
                }
            }
            int temp = arr[min];
            arr[min] = arr[i] ;
            arr[i] = temp;
        }
        System.out.println("Mang da sap xep");
        System.out.println(Arrays.toString(arr));
        
        int left = 0;
        int right = bound -1 ;
        boolean a = false;
        while(left < right){
            int mid = (left + right)/2;
            if(arr[mid] == tim){
                System.out.println("So can tim o index "+ mid);a = true;break;
            }
            else{
                if(arr[mid] > tim){
                    right = mid-1;
                }
                else{
                    left = mid + 1;
                }
            }
        }
        if(!a ){
            System.out.println("khong tim thay");
        }
        a = false;
        for (int i = 0; i < bound - 1; i++) {
            if(arr[i] == tim ){
                System.out.println("So can tim o index" + i);a =  true ; break;
            }
        }
        if(!a ){
            System.out.println("khong tim thay");
        }
       
    }
    
}
