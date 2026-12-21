/**
 * Ejercicio 07: "El primer ciclo paralelo C, cuenta con 24 estudiantes, de
 * los cuales al finalizar el ciclo, la Dirección de la carrera de Computación
 * a solicitado las siguientes estadísticas en función a los promedios obtenidos
 * del ciclo por estudiantes (use 1 arreglo, no matrices, y para el promedio por
 * estudiante, no ingrese el valor, si se debe autogenerar).
Promedio del ciclo, del paralelo C.
Listado de estudiantes con su nota por encima del promedio.
Listado de estudiantes con su nota por debajo del promedio.
Estudiante con la mejor calificación.
Estudiante con la calificación mas baja."
 * @author Sofia Pineda, Noelia Gonzalez
 * @version 1.0
 */
public class Ejercicio07_ParaleloC {
    public static void main(String[] args) {
        double[] notas = new double[24];
        double suma = 0, promedio;
        double mayor, menor;
        int posMayor = 0, posMenor = 0;
        for (int i = 0; i < notas.length; i++) {
            notas[i] = Math.round(Math.random() * 100) / 10.0;
            suma = suma + notas[i];
        }
        promedio = suma / notas.length;
        mayor = notas[0];
        menor = notas[0];
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > mayor) {
                mayor = notas[i];
                posMayor = i;
            }

            if (notas[i] < menor) {
                menor = notas[i];
                posMenor = i;
            }
        }
        System.out.println("Promedio del paralelo C: " + promedio);
        System.out.println("Estudiantes por encima del promedio:");
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > promedio)
                System.out.println("Estudiante " + (i + 1) + ": " + notas[i]);
        }
        System.out.println("Estudiantes por debajo del promedio:");
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] < promedio)
                System.out.println("Estudiante " + (i + 1) + ": " + notas[i]);
        }
        System.out.println("Mejor calificacion:");
        System.out.println("Estudiante " + (posMayor + 1) + ": " + mayor);

        System.out.println("Calificacion mas baja:");
        System.out.println("Estudiante " + (posMenor + 1) + ": " + menor);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * Promedio del paralelo C: 4.195833333333333
Estudiantes por encima del promedio:
Estudiante 4: 6.6
Estudiante 5: 4.7
Estudiante 11: 8.0
Estudiante 12: 9.6
Estudiante 14: 9.3
Estudiante 15: 9.6
Estudiante 16: 5.7
Estudiante 19: 6.1
Estudiante 21: 5.3
Estudiante 22: 6.1
Estudiante 23: 4.9
Estudiantes por debajo del promedio:
Estudiante 1: 0.6
Estudiante 2: 1.6
Estudiante 3: 2.1
Estudiante 6: 0.1
Estudiante 7: 4.0
Estudiante 8: 2.0
Estudiante 9: 3.7
Estudiante 10: 0.9
Estudiante 13: 0.5
Estudiante 17: 0.5
Estudiante 18: 1.7
Estudiante 20: 3.8
Estudiante 24: 3.3
Mejor calificacion:
Estudiante 12: 9.6
Calificacion mas baja:
Estudiante 6: 0.1
 */