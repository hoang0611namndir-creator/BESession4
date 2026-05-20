/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package b2;

import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class B2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        int a,b;
        System.out.println("Nhap kich thuoc");
        a = Integer.parseInt(sc.nextLine());
        b = Integer.parseInt(sc.nextLine());
        int sumc = 0, suml = 0;
        int[][] arr = new int[a][b];
        for (int i = 0; i < a; i++) {
            for (int j = 0; j < b; j++) {
                System.out.println("Nhap");
                arr[i][j] = Integer.parseInt(sc.nextLine());      
            }
        }
        
        for (int i = 0; i < a; i++) {
            for (int j = 0; j < b; j++) {
                if(arr[i][j] % 2 == 0){
                    sumc += arr[i][j];
                }
                else{
                    suml += arr[i][j];
                }
            }
        }
        System.out.println("Sum le");
        System.out.println(suml);
        System.out.println("Sum chan");
        System.out.println(sumc);
    }
    
            
    
}
