import java.util.Scanner;

public class NPrimos {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int contadorP = 0, somaP = 0, maiorP = -1;

        System.out.print("Informe um número inteiro: ");
        int n = sc.nextInt();

        for (int i = 2; i <= n; i++) {
            boolean primo = true;

// Mas dá pra otimizar checando só até a raiz quadrada de i,
// porque se i tem um divisor maior que sua raiz, o outro divisor já foi encontrado antes.
// Assim o programa roda mais rápido em números grandes: Isso já corta muitos cálculos.
            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0) {
                    primo = false;
                    break;
                }
            }
            if (primo) {
                somaP += i;
                maiorP = i;
                contadorP++;
                System.out.print("[ "+i+" ]");
            }
        }
        System.out.println();
        System.out.println("\nQuantidade de números primos: "+contadorP);

//Você chamou de Quantidade total, mas na real é a soma dos primos.
// Se quiser mais legível, pode ajustar o texto do println.
        System.out.println("Soma dos primos: "+somaP);

//Hoje você inicializou maiorP = -1, o que é uma boa prática.
// Talvez só colocar uma saída específica se nenhum primo for encontrado:
        if (maiorP == -1) {
            System.out.println("Não há números primos até "+n);
        } else {
            System.out.println("O maior número primo é: "+maiorP);
        }
        sc.close();
    }
}
