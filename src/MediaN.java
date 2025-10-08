import java.util.Scanner;

public class MediaN {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int somaP = 0;
        int somaI = 0;
        int contadorP = 0;
        int contadorI = 0;

        System.out.print("Informe um número inteiro: ");
        int n = sc.nextInt();

        System.out.print("Números pares: ");
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                contadorP++;
                somaP += i;
                System.out.print("[ "+i+" ] ");
            }
        }
        System.out.println();
        System.out.print("Números Ímpares: ");
        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                contadorI++;
                somaI += i;
                System.out.print("[ "+i+" ] ");
            }
        }
        if (contadorP > 0) {
            double mediaP = (double) somaP / contadorP;

        if (contadorI > 0) {
            double mediaI = (double) somaI / contadorI;

            double dif = mediaP - mediaI;

            System.out.println("\nMédia dos pares: " + mediaP);
            System.out.println("Média dos ímpares: " + mediaI);
            System.out.println("Diferença: " + Math.abs(dif));

            if (mediaP > mediaI) {
                System.out.println("A média maior é dos PARES!");
            } else if (mediaI > mediaP) {
                System.out.println("A média maior é dos ÍMPARES!");
            }
        } else {
            System.out.println("\nNão há números ímpares para calcular a média.");
        }
        } else {
            System.out.println("\nNão há números pares para calcular a média.");
        }
        sc.close();
    }
}
