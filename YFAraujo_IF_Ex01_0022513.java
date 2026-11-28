package YgorFerreiraDeAraujo;

import java.util.Scanner;

/**
 * Exercício 01 - Verificar maioridade
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex01_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        Scanner entrada = new Scanner(System.in);

        System.out.print("Informe a sua idade: ");
        int idade = entrada.nextInt();

        boolean maiorDeIdade = idade >= 18;   // resultado true ou false

        if (maiorDeIdade) {
            System.out.println("Com " + idade + " anos, a pessoa é MAIOR de idade.");
        } else {
            System.out.println("Com " + idade + " anos, a pessoa é MENOR de idade.");
        }

        entrada.close();
    }
}
