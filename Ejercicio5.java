/**
 * @author Kendry Mathias Obaco Romero
 */
import java.util.Scanner;

public class Ejercicio5 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String textoCalificacion;
            double calificacion;
            
            System.out.print("Ingrese una calificacion entre 0 y 10: ");
            textoCalificacion = sc.nextLine().replace(",", ".");
            calificacion = Double.parseDouble(textoCalificacion);
            
            if (calificacion < 0 || calificacion > 10) {
                System.out.println("Calificacion fuera de rango. Debe estar entre 0 y 10.");
            } else if (calificacion >= 9) {
                System.out.println("Excelente");
            } else if (calificacion >= 8) {
                System.out.println("Muy Bueno");
            } else if (calificacion >= 7) {
                System.out.println("Bueno");
            } else if (calificacion >= 5) {
                System.out.println("Regular");
            } else {
                System.out.println("Deficiente");
            }
        }
    }
}
