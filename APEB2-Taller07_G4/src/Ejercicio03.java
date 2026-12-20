
import java.util.Arrays;
import java.util.Scanner;


/**
 * Ejercicio 03: "Genera una aplicación que permita ingresar valores a un arreglo 
 * de cadenas. El arreglo almacena el número de elementos que el usuario lo
 * disponga. Se puede plantear el escenario que se ingresen nombres de marcas
 * de vehículos.
Por ejemplo, si el usuario decide ingresar 5 marcas; el arreglo solo debe
* permitir ingresar ese número de elementos.
Considerar las siguientes excepciones, no se contabilizan dentro del número de
* elementos, marcas que empiecen con las letras A, C, T."
 * @author SofiaPineda
>>>>>>> a30394c0604565d0e16096effaea4ca961329e7b
 * @version 1.0
 */
public class Ejercicio03 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int tamanio = 0;
        String marca;

        System.out.print("Dame tamanio: ");
        tamanio = tcl.nextInt();
        String marcas[] = new String[tamanio];
        for (int i = 0; i < marcas.length; i++) {
           while(true) {
               System.out.println("Deme marca: ");
               marca = tcl.next();
               char inicia = marca.charAt(0);
               if (inicia != 'A' && inicia != 'C' && inicia != 'T')
                   break;
               else
                   System.out.print("Error marca ");
           }
           marcas[i] = marca;
        }
        System.out.println("MARCAS VALIDAS: " + Arrays.toString(marcas));
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run: Dame tamanio: 5
Deme marca: 
KIA
Deme marca: 
TOYOTA
Error marca Deme marca: 
BMW
Deme marca: 
TESLA
Error marca Deme marca: 
FERRARI
Deme marca: 
MAZDA
Deme marca: 
MERCEDES
MARCAS VALIDAS: [KIA, BMW, FERRARI, MAZDA, MERCEDES]

 */
