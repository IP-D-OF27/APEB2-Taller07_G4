import java.util.Scanner;
/**
 * Ejercicio 02: "Escriba un programa que permita presentar la siguiente serie:
 * 1/2, 1/3, 2/5, 3/7, 5/11, 8/13, . . . fibonaccis / primos "
 * @author Sofia Pineda,Noelia González
 * @version 1.0
 */
public class Ejercicio02 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingrese el límite de términos: ");
        int limite = entrada.nextInt();
        int[] primos = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47};
        int fib1 = 1;
        int fib2 = 1;
        String cadena = "";
        for (int i = 0; i < limite; i++) {
            cadena = cadena + fib1 + "/" + primos[i];
            if (i < limite - 1) {
                cadena = cadena + ", ";
            }
            int siguienteFib = fib1 + fib2;
            fib1 = fib2;
            fib2 = siguienteFib;
        }
        System.out.println(cadena);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * 1/2, 1/3, 2/5, 3/7, 5/11, 8/13, 13/17, 21/19, 34/23, 55/29
 */