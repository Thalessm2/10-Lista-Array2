package atividades.lista10;

import java.util.Scanner;

public class atv2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] n = new int[15];
        System.out.println("Escreva 15 numeros");
        for (int i = 0; i < 15; i++) {
            n[i] = sc.nextInt();
        }
        int menor = n[0];
        int maior = n[0];
        int valorMenor = 0;
        int valorMaior = 0;

        for (int i = 0; i < n.length; i++) {
            if (n[i] > maior) {
                maior = n[i];
                valorMaior = i;
            }
            if (n[i] < menor) {
                menor = n[i];
                valorMenor = i;
            }
        }
        System.out.println("O maior é o " +maior+ " na posição " + (valorMaior + 1));
        System.out.println("menor é o " +menor+ " na posição " + (valorMenor + 1));
        sc.close();
    }
}

