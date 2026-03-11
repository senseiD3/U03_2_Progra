package a04;

import java.util.Scanner;

public class U03_2_A04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double altura = 0;
        int contador = 0;
        double maxAltura = 0;
        int arbol = 0;
        
        while (altura != -1){
            System.out.println("Introduzca la altura en cm: ");
            altura = sc.nextDouble();
            
            System.out.println("Altura del árbol " + contador + " es: " + altura);
            
            ++contador;
            
            if (altura > maxAltura){
                maxAltura = altura;
            }
            
            arbol = altura == maxAltura ? contador : arbol;
        }
        
        System.out.println("La altura mas alta es " + maxAltura + " y el arbol mas grande es: " + arbol);
    }
}
