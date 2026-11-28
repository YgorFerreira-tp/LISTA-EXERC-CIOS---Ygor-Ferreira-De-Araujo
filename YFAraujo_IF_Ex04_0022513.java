package YgorFerreiraDeAraujo;

import java.util.Scanner;

/**
 * Exercício 04 - Verificar número par
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex04_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numero = entrada.nextInt();

        int resto = numero % 2;               // resto da divisão por 2

        if (resto == 0) {
            System.out.println(numero + " é um número PAR.");
        } else {
            System.out.println(numero + " é um número ÍMPAR.");
        }

        entrada.close();
    }
}
