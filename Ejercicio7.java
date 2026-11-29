/**
 * @author Kendry Mathias Obaco Romero
 */
import java.util.Scanner;

public class Ejercicio7 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int numero;
            int cantidadNumeros = 0;
            long sumaTotal = 0;
            
            System.out.print("Ingrese un numero positivo (negativo para terminar): ");
            numero = sc.nextInt();
            
            while (numero >= 0) {
                cantidadNumeros++;
                sumaTotal += numero;
                
                System.out.print("Ingrese un numero positivo (negativo para terminar): ");
                numero = sc.nextInt();
            }
            
            System.out.println("Cantidad de numeros ingresados: " + cantidadNumeros);
            System.out.println("Suma total: " + sumaTotal);
        }
    }
}