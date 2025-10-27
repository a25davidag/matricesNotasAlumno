import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        int[][] notas = {
                {7, 6, 9, 8},
                {4, 5, 3, 2},
                {5, 2, 4, 3},
        };
        //-------------------------------------------------------
        System.out.println(Arrays.toString(mediaAlumno(notas)));
        //-------------------------------------------------------
        System.out.println(Arrays.toString(mediaAsignatura(notas)));
        //-------------------------------------------------------
        System.out.println(Arrays.toString(porcentajeAprobado(notas)));
        //-------------------------------------------------------
        System.out.println(Arrays.toString(ordenarMedia(notas)));
    }

    //Ejercicio 1. Calcular la nota media de cada alumno:
    //Escribe una función que reciba el array bidimensional de notas y devuelva un array de enteros que represente la nota media de cada alumno.
    //mediaAlumnos(int[][] array): int[]
    public static int[] mediaAlumno(int[][] notas) {
        int[] media = new int[notas.length];
        for (int i = 0; i < notas.length; i++) {
            int acumulador = 0;
            for (int j = 0; j < notas[0].length; j++) {
                acumulador = acumulador + notas[i][j];
            }
            media[i] = acumulador / notas.length;
        }

        return media;
    }

    //2. Calcular la nota media de cada asignatura:
    //Implementa una función que tome el array bidimensional de notas y retorne un array de enteros que represente la nota media de cada asignatura.
    //mediasAsignaturas(int[][] array): int[]
    public static int[] mediaAsignatura(int[][] asignatura) {
        int[] mediasAsignaturas = new int[asignatura[0].length];
        for (int i = 0; i < asignatura[0].length; i++) {
            int acumulador = 0;
            for (int j = 0; j < asignatura.length; j++) {
                acumulador = acumulador + asignatura[j][i];
            }
            mediasAsignaturas[i] = acumulador / asignatura.length;
        }
        return mediasAsignaturas;
    }

    //3. Calcular el porcentaje de alumnos aprobados en cada asignatura:
    //Desarrolla una función que reciba el array bidimensional de notas y devuelva un array de enteros que represente el porcentaje de alumnos aprobados en cada asignatura.
    //Para calcular el porcentaje de alumnos aprobados en una asignatura, considera que un alumno se considera aprobado si su nota es igual o mayor a 5.
    //porcentajeAprobados(int[][] array): int[]
    public static double[] porcentajeAprobado(int[][] porcentaje) {
        double[] porcentajeAprobado = new double[porcentaje[0].length];
        for (int i = 0; i < porcentaje[0].length; i++) {
            double aprobado = 0;
            for (int j = 0; j < porcentaje.length; j++) {
                if (porcentaje[j][i] >= 5) {
                    aprobado++;
                }
            }
            porcentajeAprobado[i] = (aprobado / porcentaje.length) * 100;
        }
        return porcentajeAprobado;
    }
    //4. Reordenar el array bidimensional según la media total de cada alumno: Crea una función que tome el array bidimensional de notas y lo reordene de menor a mayor según
    // la nota media total de cada alumno. El resultado debe ser un nuevo array bidimensional donde los alumnos estén ordenados por su nota media total de menor a mayor.
    //ordenSegunMedia(int[][] array): int[][]

    public static int [] ordenarMedia(int[][] notas) {

        int[] orden = new int[notas.length];


        return orden;
    }
}

