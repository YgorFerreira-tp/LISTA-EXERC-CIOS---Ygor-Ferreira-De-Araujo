package YgorFerreiraDeAraujo;

import java.util.Scanner;

/**
 * Exercício 28 - Tabuada com for
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex28_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o número da tabuada: ");
        int base = entrada.nextInt();

        System.out.println("Tabuada do " + base + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(base + " x " + i + " = " + (base * i));
        }

        entrada.close();
    }
}
