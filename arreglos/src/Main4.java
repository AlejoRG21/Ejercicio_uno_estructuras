import java.util.Arrays;
import java.util.Scanner;

public class Main4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] edades = new int[10];
        int suma = 0;

        // Leer 10 edades
        for (int i = 0; i < edades.length; i++) {
            System.out.print("Ingrese la edad del estudiante " + (i+1) + ": ");
            edades[i] = sc.nextInt();
            suma += edades[i];
        }

        // a) Promedio
        double promedio = (double) suma / edades.length;
        System.out.println("Promedio de edades = " + promedio);

        // b) Mediana
        Arrays.sort(edades); // ordenamos las edades
        double mediana;
        // si es par, promedio de los dos del centro
        int mid1 = edades.length/2 - 1;
        int mid2 = edades.length/2;
        mediana = (edades[mid1] + edades[mid2]) / 2.0;
        System.out.println("Mediana de edades = " + mediana);

        sc.close();
    }
}