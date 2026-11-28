package YgorFerreiraDeAraujo;

import java.util.Scanner;

/**
 * Exercício 09 - Menu de opções
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex09_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        Scanner entrada = new Scanner(System.in);

        System.out.println("=========== MENU ===========");
        System.out.println("  1 - Cadastrar");
        System.out.println("  2 - Consultar");
        System.out.println("  3 - Sair");
        System.out.println("============================");
        System.out.print("Escolha uma opção: ");
        int opcao = entrada.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("Você escolheu CADASTRAR um novo registro.");
                break;
            case 2:
                System.out.println("Você escolheu CONSULTAR os registros.");
                break;
            case 3:
                System.out.println("Encerrando o sistema. Até logo!");
                break;
            default:
                System.out.println("Opção inválida! Escolha 1, 2 ou 3.");
        }

        entrada.close();
    }
}
