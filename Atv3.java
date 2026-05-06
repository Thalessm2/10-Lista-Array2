package Lista10;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class Atv3 {
    public static void main(String[] args) {
        int[] ns = new int[20];
        Random random = new Random();
        int[] pares = new int[20];
        int cont = 0;
        System.out.println("irei mostra os numeros pares aleatorios de 0 a 20");
        for (int i = 0; i < 20; i++) {
            ns[i] = random.nextInt(20) + 1;
            if (ns[i] % 2 == 0) {
                pares[cont] = ns[i];
                cont++;
            }
        }
        System.out.print("\n\nVetor de Pares: ");
        for (int i = 0; i < cont; i++) {
            System.out.print(pares[i] + " ");

        }
    }
}
