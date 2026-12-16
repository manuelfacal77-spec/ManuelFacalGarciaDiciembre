import java.util.Random;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int tamano;
        do {
            System.out.print("¿Cuántos números quieres generar? ");
            tamano = sc.nextInt();
        } while (tamano < 5 || tamano > 15);
        int[] num = new int[tamano];
        for (int i = 0; i < num.length; i++) {
            num[i] = random.nextInt(100) + 1;
        }

        System.out.print("Números: ");
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i] + " ");
        }
        System.out.println();


        int pares = 0;
        int impares = 0;
        int mayor = num[0];
        int menor = num[0];
        int suma = 0;
        for (int i = 0; i < num.length; i++) {
            if (num[i] % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
            if (num[i] > mayor) {
                mayor = num[i];
            }
            if (num[i] < menor) {
                menor = num[i];
            }
            suma += num[i];
        }
        double media = (double) suma / num.length;

        System.out.println("Pares: " + pares);
        System.out.println("Impares: " + impares);
        System.out.println("mayor: " +  mayor);
        System.out.println("menor: " + menor);
        System.out.println("suma: " + suma);
    }
}


