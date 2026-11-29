/**
 * @author Kendry Mathias Obaco Romero
 */
import java.util.Scanner;

public class Ejercicio9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;
        long resultado;

        System.out.print("Ingrese un numero entero: ");
        numero = sc.nextInt();

        for (int i = 1; i <= 12; i++) {
            resultado = (long) numero * i;
            System.out.println(numero + "x" + i + "=" + resultado);
        }

        sc.close();
    }
}