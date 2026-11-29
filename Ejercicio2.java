/**
 * @author Kendry Mathias Obaco Romero
 */
import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int num1;
            int num2;
            int suma;
            int resta;
            int multiplicacion;
            double division;
            int residuo;
            
            System.out.print("Ingrese el primer numero entero: ");
            num1 = sc.nextInt();
            
            System.out.print("Ingrese el segundo numero entero: ");
            num2 = sc.nextInt();
            
            suma = num1 + num2;
            resta = num1 - num2;
            multiplicacion = num1 * num2;
            
            System.out.println("Suma: " + suma);
            System.out.println("Resta: " + resta);
            System.out.println("Multiplicacion: " + multiplicacion);
            
            if (num2 != 0) {
                division = (double) num1 / num2;
                residuo = num1 % num2;
                System.out.println("Division: " + division);
                System.out.println("Residuo: " + residuo);
            } else {
                System.out.println("Division: no se puede dividir entre cero");
                System.out.println("Residuo: no se puede calcular entre cero");
            }
        }
    }
}