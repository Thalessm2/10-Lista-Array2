package Lista10;

import java.util.Scanner;
public class Atv4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nomes = new String[10];
        for (int i = 0; i < 10; i++) {
            System.out.print("Nome do aluno " + (i + 1) + ": ");
            nomes[i] = sc.nextLine();
        }
        System.out.println("\nLista na ordem inversa:");
        for (int i = 9; i >= 0; i--) {
            System.out.println("nome dos alunos em ordem inversa é: "+ nomes[i]);
        }
        sc.close();
    }
}
