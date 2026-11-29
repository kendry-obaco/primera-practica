import java.util.Scanner;

public class Ejercicio8 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String contrasenaIngresada;
            String contrasenaCorrecta = "java2026";
            
            do {
                System.out.print("Ingrese la contraseña: ");
                contrasenaIngresada = sc.nextLine();
                
                if (!contrasenaIngresada.equals(contrasenaCorrecta)) {
                    System.out.println("Contraseña incorrecta. Intente de nuevo.");
                }
            } while (!contrasenaIngresada.equals(contrasenaCorrecta));
            
            System.out.println("Acceso concedido.");
        }
    }
}