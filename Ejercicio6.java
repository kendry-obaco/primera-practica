/**
 * @author Kendry Mathias Obaco Romero
 */
import java.util.Scanner;

public class Ejercicio6 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int dia;
            
            System.out.print("Ingrese un numero entre 1 y 7: ");
            dia = sc.nextInt();
            
            switch (dia) {
                case 1 -> System.out.println("Lunes");
                case 2 -> System.out.println("Martes");
                case 3 -> System.out.println("Miercoles");
                case 4 -> System.out.println("Jueves");
                case 5 -> System.out.println("Viernes");
                case 6 -> System.out.println("Sabado");
                case 7 -> System.out.println("Domingo");
                default -> System.out.println("Numero invalido. Debe estar entre 1 y 7.");
            }
        }
    }
}
