package YgorFerreiraDeAraujo;

import java.util.Scanner;

/**
 * Exercício 12 - Conceito escolar
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex12_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o conceito do aluno (A, B, C ou D): ");
        char conceito = Character.toUpperCase(entrada.next().charAt(0));

        switch (conceito) {
            case 'A':
                System.out.println("Conceito A: Excelente (notas de 9,0 a 10,0).");
                break;
            case 'B':
                System.out.println("Conceito B: Bom (notas de 7,0 a 8,9).");
                break;
            case 'C':
                System.out.println("Conceito C: Regular (notas de 5,0 a 6,9).");
                break;
            case 'D':
                System.out.println("Conceito D: Insuficiente (notas abaixo de 5,0).");
                break;
            default:
                System.out.println("Conceito inválido! Use A, B, C ou D.");
        }

        entrada.close();
    }
}
