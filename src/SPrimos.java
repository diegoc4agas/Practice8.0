import java.util.Scanner;

public class SPrimos {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int numP = 2;
        int somaP = 0;
        int contadorP = 0;

        System.out.print("Informe quantos números primos deseja: ");
        int n = sc.nextInt();

        System.out.print("\nOs "+n+" primeiros primos são: ");

        while (contadorP < n) {
            boolean primo = true;

            for (int j = 2; j <= numP -1; j++) {
                if (numP % j == 0) {
                    primo = false;
                    break;
                }
            }
            if (primo) {
                contadorP++;
                somaP += numP;
                System.out.print("[ "+numP+" ]");
            }
            numP++;
        }
        System.out.println();
        System.out.println("\nA soma dos "+n+" primeiros primos são: "+somaP);

        sc.close();
    }
}
