package a09;

import java.util.Scanner;

public class U03_2_A09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame un numero del 1 al 10: ");
        int num = sc.nextInt();
        int resultado = num;
        
        if (num > 0 && num < 11){
            for (int multiplicar = 2; resultado <= 100; ++multiplicar){  
                System.out.println(resultado);
                resultado = num * multiplicar;
            }
        } else {
            System.out.println("El numero no es valido");
        }
    }
}