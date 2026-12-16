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

    }
}