/**
 * @author Kendry Mathias Obaco Romero
 */
import java.util.Scanner;

public class Ejercicio4 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String textoNota;
            double nota;
            
            System.out.print("Ingrese la nota del estudiante: ");
            textoNota = sc.nextLine().replace(",", ".");
            nota = Double.parseDouble(textoNota);
            
            if (nota >= 7) {
                System.out.println("Aprobado");
            } else {
                System.out.println("Reprobado");
            }
        }
    }
}