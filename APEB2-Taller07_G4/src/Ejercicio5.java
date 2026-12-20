/**
 * Ejercicio 05: "Dado el arreglo; determinar cuantos elementos están arriba de
 * la media aritmética y cuantos están por debajo de la medía aritmética."
 * @author Sofia, Noelia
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
                " Promedio" + promediosCualitativos[j]);
        }
      
    }
}

/***
 * EVIDENCIA DEL RUN:
 *Kimberly Gonzalez Promedio 10.0 Promedio Sobresaliente
Mark Hogan Promedio 10.0 Promedio Sobresaliente
Teresa Martinez Promedio 9.1 Promedio Sobresaliente
Julia Johnson Promedio 7.0 Promedio Bueno
Mark Cook Promedio 6.1 Promedio Bueno
Jennifer Manning Promedio 4.0 Promedio Regular
Juan Vasquez Promedio 8.0 Promedio Bueno
 */