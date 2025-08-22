
package proyecto01_clase02;

import java.util.Scanner;

public class proyecto01_clase02 {
    public static void main(String[] args) {
        // TODO code application logic here
        int n1, n2, n3,  suma;
        Scanner lectura = new Scanner(System.in);

        // entrada
        System.out.print("Ingresar número 1: ");
        n1 = lectura.nextInt();

        System.out.print("Ingresar número 2: ");
        n2 = lectura.nextInt();
        
        System.out.print("Ingresar número 3: ");
        n3 = lectura.nextInt();

        // proceso
        suma = n1 + n2 + n3;

        // salida
        System.out.println("La suma de los números es: " + suma);
    }
}
