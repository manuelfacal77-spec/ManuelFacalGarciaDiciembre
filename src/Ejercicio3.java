import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] productos = {"Teclado", "Raton", "Monitor", "Impresora", "Altavoces"};
        double[] precios = {25.5, 15.0, 180.0, 95.0, 40.0};

        int caro = 0;
        double suma = 0;
        for (int i = 0; i < 5; i++) {
            System.out.println(productos[i] + ": " + precios[i] + " €");
            suma += precios[i];
            if (precios[i] > precios[caro]) {
                caro = i;
            }
        }

        System.out.print("Introduce un producto: ");
        String buscado = sc.nextLine();
        for (int i = 0; i < 5; i++) {
            if (productos[i].equalsIgnoreCase(buscado)) {
                System.out.println("Precio: " + precios[i] + " €");
                System.out.println("Producto más caro: " + productos[caro]);
                System.out.println("Suma de precios: " + suma + " €");
            }
        }
    }
}
