package a06;

import java.util.Scanner;

public class U03_2_A06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero = 0;
        System.out.println("Hasta donde quieres contar: ");
        numero = sc.nextInt();
        
        for (int a = 1; a < (numero + 1); ++a){
            System.out.println(a);
        }
    }
}
