/**
 * @author Kendry Mathias Obaco Romero
 */
import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String nombre;
            int edad;
            String carrera;
            String textoEstatura;
            double estatura;
            
            System.out.print("Ingrese su nombre: ");
            nombre = sc.nextLine();
            
            System.out.print("Ingrese su edad: ");
            edad = sc.nextInt();
            
            sc.nextLine();
            
            System.out.print("Ingrese su carrera: ");
            carrera = sc.nextLine();
            
            System.out.print("Ingrese su estatura: ");
            textoEstatura = sc.nextLine().replace(",", ".");
            estatura = Double.parseDouble(textoEstatura);
            
            System.out.println("DATOS INGRESADOS:");
            System.out.println("Nombre: " + nombre);
            System.out.println("Edad: " + edad);
            System.out.println("Carrera: " + carrera);
            System.out.println("Estatura: " + estatura);
        }
    }
}