import java.util.Scanner;

public class HolaMundo {
    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[] arreglo = {2, 6, 11, 19, 24, 33, 41, 57, 68, 80};

        System.out.print("Ingrese un número a buscar en el arreglo: ");
        int numero = entrada.nextInt();

        int inicio = 0;
        int fin = arreglo.length - 1;
        int posicion = -1;

        while (inicio <= fin) {

            int mitad = (inicio + fin) / 2;

            if (arreglo[mitad] == numero) {
                posicion = mitad;
                break;
            }
            
            if (numero > arreglo[mitad]) {
                inicio = mitad + 1;
            } else {
                fin = mitad - 1;
            }
        }

        if (posicion >= 0) {
            System.out.println("El número " + numero + " fue encontrado en la posición " + posicion);
        } else {
            System.out.println("El número " + numero + " no se encuentra en el arreglo.");
        }

        entrada.close();
    }
}