package a11;

import java.util.Scanner;

public class U03_2_A11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int fact = 1;
        
        System.out.println("Dame un numero: ");
        int num = sc.nextInt();
        
        for (int contador = num; contador > 0; --contador){
            fact *= contador;
        }
        
        System.out.println("El factorial de su numero es: " + fact);
    }
}
