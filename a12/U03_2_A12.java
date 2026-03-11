package a12;

public class U03_2_A12 {
    public static void main(String[] args) {
        
        for (int num = 1; num < 11; ++num){
            System.out.println("Tabla de multiplicar del " + num);
            for (int contador = 1; contador < 11; ++contador){ 
                 System.out.println(num * contador);
            }
        }
    }
}