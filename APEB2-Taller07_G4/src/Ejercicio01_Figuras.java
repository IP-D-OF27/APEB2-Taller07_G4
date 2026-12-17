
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
        int lim = 0;
        Scanner tcl = new Scanner(System.in);
        System.out.print("Deme lim: ");
        lim = tcl.nextInt();
        for (int i = 1; i <= lim; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println(); 
        }
        for (int i = 1; i <= lim; i++) {
            int espacios = lim - i;
            int asteriscos = 2 * i - 1;
            for (int j = 1; j <= espacios; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= asteriscos; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = 1; i <= lim; i++) {
            for (int e = 1; e <= lim - i; e++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = lim - 1; i >= 1; i--) {
            for (int e = 1; e <= lim - i; e++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        tcl.close();
    }
}       

/***
 * EVIDENCIA DEL RUN:
 * Deme lim: 4
*
**
***
****
   *
  ***
 *****
*******
   *
  ***
 *****
*******
 *****
  ***
   *
 */