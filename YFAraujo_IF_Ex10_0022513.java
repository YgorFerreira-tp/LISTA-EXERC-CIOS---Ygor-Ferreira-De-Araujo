package YgorFerreiraDeAraujo;

import java.util.Scanner;

/**
 * Exercício 10 - Turno de estudo
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex10_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        Scanner entrada = new Scanner(System.in);

        System.out.print("Turno (M = Matutino, V = Vespertino, N = Noturno): ");
        char letra = entrada.next().charAt(0);        // primeira letra digitada
        letra = Character.toUpperCase(letra);          // aceita minúscula e maiúscula

        switch (letra) {
            case 'M':
                System.out.println("Turno MATUTINO (manhã).");
                break;
            case 'V':
                System.out.println("Turno VESPERTINO (tarde).");
                break;
            case 'N':
                System.out.println("Turno NOTURNO (noite).");
                break;
            default:
                System.out.println("Turno inválido! Use M, V ou N.");
        }

        entrada.close();
    }
}
