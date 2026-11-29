import java.util.Scanner;

public class Ejercicio10 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int numero;
            long suma = 0;
            double promedio;
            
            for (int i = 1; i <= 10; i++) {
                System.out.print("Ingrese el numero entero " + i + ": ");
                numero = sc.nextInt();
                suma += numero;
            }
            
            promedio = (double) suma / 10;
            
            System.out.println("Suma: " + suma);
            System.out.println("Promedio: " + promedio);
        }
    }
}