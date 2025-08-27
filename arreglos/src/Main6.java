import java.util.Scanner;
import java.util.Arrays;

public class Main6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos números va a ingresar? ");
        int total = sc.nextInt();
        int[] numeros = new int[total];

        for (int i = 0; i < total; i++) {
            System.out.print("Ingrese número " + (i+1) + ": ");
            numeros[i] = sc.nextInt();
        }

        System.out.println("Arreglo original: " + Arrays.toString(numeros));

        for (int i = 0; i < total/2; i++) {
            int temp = numeros[i];
            numeros[i] = numeros[total - 1 - i];
            numeros[total - 1 - i] = temp;
        }


        System.out.println("Arreglo invertido: " + Arrays.toString(numeros));

        sc.close();
    }
}
