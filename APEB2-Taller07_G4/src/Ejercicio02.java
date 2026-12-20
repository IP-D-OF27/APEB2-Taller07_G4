import java.util.Scanner;
/**
 * Ejercicio 02: "Escriba un programa que permita presentar la siguiente serie:
 * 1/2, 1/3, 2/5, 3/7, 5/11, 8/13, . . . fibonaccis / primos "
 * @author Sofia Pineda,Noelia González
 * @version 1.0
 */
public class Ejercicio02 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int Lim, a = 0, b = 1, fib = 1, numrs = 2, contP = 1;
        boolean esPrimo = true;
        System.out.print("Deme lim: ");
        Lim = tcl.nextInt();
        for (int i = 0; i <= Lim; i++) {
            System.out.print(fib);
            fib = a + b;
            a = b;
            b = fib; 
        }
        System.out.println("");
        while (contP <= Lim){
            for (int i = 2; i <= numrs; i++) {
                if (numrs % i != 0){
                    esPrimo = false;
                    break;
                }
                }
            if(esPrimo == true){
                    System.out.println(numrs + ", ");
                    contP++;
            }
            numrs ++;
            esPrimo = true;
        }
    }
}

/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */