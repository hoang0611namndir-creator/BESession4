import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static void inMaTran(int[][] arr){
        for (int[] row : arr) {
            for (int x : row) {
                System.out.print(x + "  ");
            }
            System.out.println();
        }
    }

    static void inDuongCheo(int[][] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i][i]);
            for (int j = 0; j <= i ; j++) {
                System.out.print("   ");
            }
        }
        System.out.println();
    }
    static void inDuongBien(int[][] arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                if(i == 0 || j == 0 || i == arr.length -1 || j == arr.length -1 ){
                    System.out.print("  " + arr[i][j]);
                }
                else{
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Random rd = new Random();
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[5][5];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                arr[i][j] = rd.nextInt(10);
            }
        }
        do{
            System.out.println("---------Menu---------");
            System.out.println("1. In ma tran");
            System.out.println("2. Tim duong cheo chinh");
            System.out.println("3. In ra duong bien");
            System.out.println("4. thoat");
            int choice;
            try{
                choice = Integer.parseInt(sc.nextLine());
            }catch (Exception e){
                System.out.println("chi duoc nhap so"); continue;
            }
            switch (choice){
                case 1: inMaTran(arr);break;
                case 2: inDuongCheo(arr); break;
                case 3: inDuongBien(arr); break;
                case 4:
                    System.out.println("Exit Success!!!"); return;
                default:
                    System.out.println("chon tu 1-4");
            }

        }while(true);
    }
}