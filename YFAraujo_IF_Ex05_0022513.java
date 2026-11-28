package YgorFerreiraDeAraujo;

import java.util.Scanner;

/**
 * Exercício 05 - Idade para votar
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex05_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        Scanner entrada = new Scanner(System.in);

        System.out.print("Informe a sua idade: ");
        int idade = entrada.nextInt();

        if (idade < 16) {
            System.out.println("Ainda não é possível votar (idade mínima: 16 anos).");
        } else if (idade >= 18 && idade < 70) {
            System.out.println("Pode votar e o voto é OBRIGATÓRIO.");
        } else {
            // sobraram 16 e 17 anos e também 70 anos ou mais
            System.out.println("Pode votar e o voto é FACULTATIVO.");
        }

        entrada.close();
    }
}
