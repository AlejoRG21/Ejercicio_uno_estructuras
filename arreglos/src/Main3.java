import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] numeros = new double[5];
        double suma = 0;

        // Leer 5 números desde teclado
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese número real: ");
            numeros[i] = sc.nextDouble();
            suma += numeros[i];
        }

        // a) Imprimir los valores leídos
        System.out.print("Valores ingresados: ");
        for (double n : numeros) {
            System.out.print(n + " ");
        }
        System.out.println();

        // b) Calcular el promedio
        double promedio = suma / numeros.length;
        System.out.println("Promedio = " + promedio);

        // c) Calcular la sumatoria
        System.out.println("Sumatoria = " + suma);

        sc.close();
    }
}