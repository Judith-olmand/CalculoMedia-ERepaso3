import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contador = 0;
        int suma = 0;
        int[] valores = new int[5];

        do {
            try {
                System.out.println("Escriba un número");
                int numero = sc.nextInt();
                sc.nextLine();
                valores[contador] = numero;
                contador++;
            } catch (InputMismatchException e) {
                System.out.println("Error. Ha de ser un número entero.");
                sc.nextLine();
            }
        }while (contador < 5);

        for (int i = 0; i < valores.length; i++) {
            System.out.println(valores[i]);
            suma = suma + valores[i];
        }


        int media = suma / valores.length;
        System.out.println("La suma es: " + suma);
        System.out.println("La media es: " + media);
    }
}