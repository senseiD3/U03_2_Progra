package a13;

import java.util.Scanner;

public class U03_2_A13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame un numero: ");
        
        for (int num = sc.nextInt(); num > 0; --num){
            for (int contador = num; contador > 0; --contador){
                System.out.print("*");
            }
            System.out.println("");
        }
    }
}