package a07;

public class U03_2_A07 {
    public static void main(String[] args) {
        int multiplicar = 1;
        final int NUMERO = 7;
        
        for (int a = 7; a < 100; multiplicar++){ 
            System.out.println(a);
            a = NUMERO * multiplicar; 
        }
    }
}
