package YgorFerreiraDeAraujo;

import java.util.Scanner;

/**
 * Exercício 02 - Verificar número positivo
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex02_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int valor = entrada.nextInt();

        if (valor > 0) {
            System.out.println(valor + " é POSITIVO.");
        } else if (valor < 0) {
            System.out.println(valor + " é NEGATIVO.");
        } else {
            System.out.println("O valor digitado é ZERO (nem positivo, nem negativo).");
        }

        entrada.close();
    }
}
