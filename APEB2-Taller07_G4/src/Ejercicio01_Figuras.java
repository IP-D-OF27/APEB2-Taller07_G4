
import java.util.Scanner;

/**
 * Ejercicio 01: "Con el objetivo de practicar el uso del ciclo repetitivo para
 * , se propone que dado un límite, se presentan las siguientes figuras.
 * Por ejemplo, si el límite es 4 :
 * "
 * @author Noelia, Sofia
 * @version 1.0
 */

public class Ejercicio01_Figuras {
    public static void main(String[] args) {
        int lim;
        Scanner tcl = new Scanner(System.in);
        System.out.println("Deme lim: ");
        lim = tcl.nextInt();
        for (int i = 1; i <= lim; i++) {
            for (int j = 0; j <= i; j++) {
            System.out.println("*");    
            }
            System.out.println("");       
        }
    }  
}

/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */