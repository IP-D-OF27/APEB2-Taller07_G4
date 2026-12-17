/**
 * Ejercicio 05: "Dado el arreglo; determinar cuantos elementos están arriba de
 * la media aritmética y cuantos están por debajo de la medía aritmética."
 * @author SofiaPineda
 * @version 1.0
 */
public class Ejercicio5 {
    public static void main(String[] args) {
        double[] promedios = {10, 10, 9.1, 7, 6.1, 4, 8};
String[] estudiantes = {"Kimberly Gonzalez", "Mark Hogan", "Teresa Martinez", 
    "Julia Johnson", "Mark Cook", "Jennifer Manning", "Juan Vasquez"};
String[] promediosCualitativos = new String[7];
        for (int j = 0; j < promediosCualitativos.length; j++) {
          if (promedios[j] >= 0 && promedios[j] <= 5.9)
                promediosCualitativos[j] = " Regular";
          else if (promedios[j] >= 6 && promedios[j] <= 8.9)
                 promediosCualitativos[j] = " Bueno";
          else
                promediosCualitativos[j] = " Sobresaliente";
            System.out.println(estudiantes[j] + " Promedio " + promedios[j] + 
                " Promedio Cualitativo" + promediosCualitativos[j]);
        }
      
    }
    
   
}

/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */