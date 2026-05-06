package atividades.lista10;

import java.util.Scanner;

public class atv9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] caractere = new String[15];
        String vogais = "AEIOUaeiou";
        System.out.println("Digite 15 caracteres");
        int cont = 0;
        for (int i = 0; i < caractere.length; i++) {
            caractere[i] = sc.next();
           if (vogais.indexOf(caractere[i]) != -1) {
                cont++;
            }
            System.out.println("foram digitadas " +cont+ " vogais");
        }
        sc.close();
    }
}
