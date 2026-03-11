package a03;

import java.util.Scanner;
import java.util.Random;

public class U03_2_A03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int num = 0;
        int secreto = random.nextInt(99) + 1;
        
        while (num != secreto && num != -1){
            System.out.println("Introduce un numero: ");
            num = sc.nextInt();
            
            if (num > secreto){
                System.out.println("Tu número es mayor que el secreto");
            }
            
            if (num < secreto){
                System.out.println("Tu número es menor que el secreto");
            } 
        }
        
        if (num == secreto){
            System.out.println("Has acertado!!!" + secreto);
        } else {
            System.out.println("Te has rendido, el numero era: " + secreto);
        }
    }
}
