package YgorFerreiraDeAraujo;

import java.util.Scanner;

/**
 * Exercício 24 - Número positivo válido
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex24_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        Scanner entrada = new Scanner(System.in);
        int numero;

        do {
            System.out.print("Digite um número positivo: ");
            numero = entrada.nextInt();

            if (numero <= 0) {
                System.out.println("Valor inválido! Digite um número maior que zero.");
            }
        } while (numero <= 0);                  // repete enquanto for inválido

        System.out.println("Número válido recebido: " + numero);

        entrada.close();
    }
}
