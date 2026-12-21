
import java.util.Scanner;

/**
 * Ejercicio 06: "Analice el siguiente código
Scanner entrada = new Scanner(System.in);
String[] estudiantes = {"Kimberly", "Hogan", "Teresa", "Luis", "Mark", 
* "Jennifer", "Alcides"};
String inicial;
boolean bandera = true;
while(bandera){
    System.out.println("Ingrese una letra");
    inicial = entrada.nextLine();
 }
Modifique el ciclo repetitivo para que salga del mismo, cuando el usuario 
* ingrese por teclado una letra que coincida con la primera letra de los 
* "nombres" contenidos en el arreglo estudiantes . Debe usar un ciclo repetitivo
* para recorrer el arreglo estudiantes , y no quemar de forma constante dichos 
* iniciales, imagine que los estudiantes podrían contener millones de nombres,
* por lo que fijar iniciales, es ineficiente."
 * @author Noelia, Sofia
 * @version 1.0
 */

public class Ejercicio06{
    public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
String[] estudiantes = {"Kimberly", "Hogan", "Teresa", "Luis", "Mark", "Jennifer", "Alcides"};
String inicial = null;
boolean bandera = true;
while(bandera){
    System.out.print("Ingrese una letra: ");
    inicial = entrada.nextLine();   
    if (inicial.length() > 0) {
        char letra = Character.toLowerCase(inicial.charAt(0));
        for (int i = 0; i < estudiantes.length; i++) {
            char primera = Character.toLowerCase(estudiantes[i].charAt(0));
            if (letra == primera) {
                System.out.print("Coincide con: " + estudiantes[i]);
                bandera = false;
                break;
                    }   
                }    
            }       
        }
    }
}
/** EVIDENCIA DEL RUN: Ingrese una letra: k
 * Coincide con: Kimberly
Ingrese una letra: E
Ingrese una letra: A
Coincide con: Alcides
