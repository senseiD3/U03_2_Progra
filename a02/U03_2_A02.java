package a02;

import java.util.Scanner;

public class U03_2_A02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int edad = 1;
        int suma = 0;
        int conteo = 0;
        int mayores = 0;
        
        while (edad > 0){
            System.out.println("Introduce una edad: ");
            edad = sc.nextInt();
            //mayores de edad
            mayores = edad > 17 ? ++mayores : mayores;
            if (edad > 0){
                suma += edad;
                ++conteo;
                int media = suma/conteo;

                System.out.println("Media: " + media + " Numero de alumnos: " + conteo + " Mayores de edad: " + mayores);
            }
        }
    }
}
