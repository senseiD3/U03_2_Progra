package a10;

public class U03_2_A10 {
    public static void main(String[] args) {
        int contador = 0;
        int suma = 0;
        
        for (int a = 1; contador < 10; ++a){
            if (a % 2 != 0){
                ++contador;
                suma += a;
            }  
        }
        System.out.println(suma);
    }
}
