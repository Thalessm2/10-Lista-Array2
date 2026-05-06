package atividades.lista10;

import java.util.Scanner;

public class atv5{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] n = {1,2,3,4,5,6,7,8,9,10};
        int busca = sc.nextInt();
        boolean check = false;
        for (int i=0;i<n.length;i++) {
            if (n[i]== busca){
                System.out.println("Numero encontrado seu safado, no indice:"+ (i+1));
                check = true;
                break;
            }

        }
        if (!check) System.out.println("Nao achou");
        sc.close();
    }
}
