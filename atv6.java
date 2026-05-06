package atividades.lista10;

import java.util.Scanner;

public class atv6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vetorA = new int[10];
        int[] vetorB = new int[10];

        for (int i=0; i < vetorA.length; i++)
        {
            System.out.println("VetorA["+ i + "]: ");
            vetorA[i] = sc.nextInt();
        }
        System.out.println("Digite o multiplicador");
        int x = sc.nextInt();
         for (int i=0;i<10;i++){
             vetorB[i]=vetorA[i] * x;
             System.out.println(vetorB[i]+ " ");
         }
         sc.close();
    }
}
