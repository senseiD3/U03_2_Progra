package a01;

import java.util.Scanner;

public class U03_2_A01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 1;
        
        while (num > 0 || num < 0) {
            System.out.println("Introduce un número: ");
            num = sc.nextInt();

            boolean positivo = num > 0;
            boolean par = num % 2 == 0;
            int cuadrado = num * num;

            System.out.println("Su numero es positivo?: " + positivo + " Su numero es par?: " + par + " El cuadrado de su numero es: " + cuadrado);
        }
    }
}
