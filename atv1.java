package atividades.lista10;

import java.util.Arrays;
import java.util.Scanner;

public class atv1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite 10 numeros");
        double[] n = new double[10];
        double soma = 0;
        for (int i = 0; i < 10; i++) {
            n[i] = sc.nextDouble();
            soma += n[i];
        }
        double media = soma / n.length;
        System.out.println("a soma de todos é de " + soma);
        System.out.println("a media é de " + media);
        sc.close();
    }
}