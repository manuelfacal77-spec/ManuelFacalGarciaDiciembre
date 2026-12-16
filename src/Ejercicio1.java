import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 0;
        System.out.println("¿Cuantos numeros quieres generar? ");
        int tamano = sc.nextInt();
        System.out.print("Números: ");
        int[] num = new int[tamano];

        for (i = 0; i == tamano-1 ; i++){
            System.out.println("Número: ");
            num[i] = sc.nextInt();
        }

        System.out.println(num[0]);
    }
}
