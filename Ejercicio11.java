import java.util.Scanner;

public class Ejercicio11 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String textoNumero;
            double numero;
            double mayor = 0;
            double menor = 0;
            
            for (int i = 1; i <= 10; i++) {
                System.out.print("Ingrese el numero " + i + ": ");
                textoNumero = sc.nextLine().replace(",", ".");
                numero = Double.parseDouble(textoNumero);
                
                if (i == 1) {
                    mayor = numero;
                    menor = numero;
                } else {
                    if (numero > mayor) {
                        mayor = numero;
                    }
                    if (numero < menor) {
                        menor = numero;
                    }
                }
            }
            
            System.out.println("Numero mayor: " + mayor);
            System.out.println("Numero menor: " + menor);
        }
    }
}
