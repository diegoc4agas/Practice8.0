import java.util.Scanner;

public class DiferencaN {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int somaP = 0;
        int somaI = 0;

        System.out.print("Informe um número inteiro: ");
        int n = sc.nextInt();

        System.out.print("Números pares: ");
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                somaP += i;
                System.out.print("[ "+i+" ] ");
            }
        }

        System.out.println();
        System.out.print("Números ímpares: ");
        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                somaI += i;
                System.out.print("[ "+i+" ] ");
            }
        }

        int dif = somaP - somaI;
        System.out.println("\nTotal pares: "+somaP);
        System.out.println("Total ímpares: "+somaI);
        System.out.println("Diferença: "+Math.abs(dif));

        sc.close();
    }
}
