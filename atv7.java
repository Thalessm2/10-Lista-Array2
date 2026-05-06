package atividades.lista10;

import java.util.Scanner;

public class atv7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] g = {"A","B","B","C","E","E","C","A","E","B"};
        String[] n = new String[10];
        String[] x = new String[10];
        int cont = 0;

        for (int i = 0;i<10;i++){
            System.out.println("Digite a RESPOSTA da questao em CAPSLOCK ["+(i+1)+"]: ");
            n[i]= sc.next();
        }
        for (int i = 0;i<10;i++){
            System.out.println(g[i]+" || "+ n[i]);
            if (n[i].equals(g[i])){
                cont+=1;
            }
        }
        System.out.println("Numeros de acertos:"+cont);
        sc.close();
    }
}
