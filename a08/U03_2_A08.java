package a08;

import java.util.Scanner;

public class U03_2_A08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 0;
        int suma = 0;
        int media = 0;
        
        for (int a = 0; a != 10; ++a){
            System.out.println("Dame un numero");
            num = sc.nextInt();
            suma = suma + num;  //suma += num;
        }
        
        media = suma/10;
        System.out.println(media);
    }
}
