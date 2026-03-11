package a05;

import java.util.Scanner;
import java.util.Random;

public class U03_2_A05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int num1 = 0;
        int num2 = 0;
        int suma = 0;
        int resultado = 0;
        
        do{
            num1 = random.nextInt(99) + 1;
            num2 = random.nextInt(99) + 1;
            suma = num1 + num2;
            System.out.println("Los numeros introducidos son: " + num1 + " y " + num2);
            System.out.println("Introduzca el resultado: ");
            resultado = sc.nextInt();
            
            if (resultado == suma){
                System.out.println("CORRECTO!!!");
            }
            
        } while (resultado == suma);
        
        System.out.println("INCORRECTO!!!");
    }
}
