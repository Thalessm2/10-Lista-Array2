package atividades.lista10;

import java.util.Arrays;
import java.util.Scanner;

public class atv10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v= new int[10];
        int[] s= new int[10];

        for (int i =0;i<10;i++){
            System.out.println("Digite um numero para a lista ["+(i+1)+"]: ");
            v[i]= sc.nextInt();
        }

        for (int i=0;i<10;i++){
            s[i]= v[i]+i;
        }
        System.out.println(Arrays.toString(s));
        sc.close();
    }
}
