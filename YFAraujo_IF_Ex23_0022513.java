package YgorFerreiraDeAraujo;

import java.util.Scanner;

/**
 * Exercício 23 - Menu até sair
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex23_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        Scanner entrada = new Scanner(System.in);
        int opcao;

        do {
            System.out.println();
            System.out.println("------ MENU ------");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Consultar");
            System.out.println("3 - Sair");
            System.out.print("Opção: ");
            opcao = entrada.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Cadastro realizado.");
                    break;
                case 2:
                    System.out.println("Consulta realizada.");
                    break;
                case 3:
                    System.out.println("Saindo do programa...");
                    break;
                default:
                    System.out.println("Opção inválida, tente de novo.");
            }
        } while (opcao != 3);                   // repete até escolher sair

        entrada.close();
    }
}
