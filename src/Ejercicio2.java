import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Escribe una frase de 10 letras minimo: ");
        String frase =sc.nextLine();

        System.out.println(frase.toUpperCase());

        int espacios = 0;
        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) == ' ') {
                espacios++;
            }
        }
        System.out.println("Espacios: " + espacios);

        String invertida = "";
        for (int i = 0; i < frase.length(); i++) {
            invertida = frase.charAt(i) + invertida;
        }
        System.out.println("Invertida: " + invertida);

    }
}
