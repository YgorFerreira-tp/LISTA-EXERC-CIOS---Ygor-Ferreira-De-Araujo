package YgorFerreiraDeAraujo;

import java.util.Scanner;

/**
 * Exercício 29 - Fatorial
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex29_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite um número inteiro não negativo: ");
        int n = entrada.nextInt();

        if (n < 0) {
            System.out.println("Erro: o fatorial não existe para números negativos.");
        } else {
            long fatorial = 1;                   // elemento neutro da multiplicação
            String conta = "";

            for (int i = n; i >= 1; i--) {
                fatorial *= i;                   // acumula o produto
                conta += i;
                if (i > 1) {
                    conta += " x ";
                }
            }

            if (n == 0) {
                conta = "1";                     // caso especial: 0! = 1
            }
            System.out.println(n + "! = " + conta + " = " + fatorial);
        }

        entrada.close();
    }
}
