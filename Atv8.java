package Lista10;

import java.util.Scanner;

public class Atv8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] ns = new int[12];
        for (int i = 0; i < ns.length; i++) {
            System.out.println("Posição " + (i+1) + ": ");
            ns[i] = sc.nextInt();
        }
        for (int i=0;i<6;i++){
            int temp =ns[i];
            ns[i]=ns[i+6];
            ns[i+6]=temp;
        }
        System.out.println("\nVetor Resultante: ");
        for (int num : ns) System.out.print(num + " ");
        sc.close();
    }
}
