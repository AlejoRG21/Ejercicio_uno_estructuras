import java.util.Scanner;

public class Main5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese número " + (i+1) + ": ");
            numeros[i] = sc.nextInt();
        }

        int menor = numeros[0];
        int mayor = numeros[0];

        for (int n : numeros) {
            if (n < menor) menor = n;
            if (n > mayor) mayor = n;
        }

        System.out.println("Número menor = " + menor);
        System.out.println("Número mayor = " + mayor);

        sc.close();
    }
}