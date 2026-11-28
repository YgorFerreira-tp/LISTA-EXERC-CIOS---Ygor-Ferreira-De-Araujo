package YgorFerreiraDeAraujo;

import java.util.Scanner;

/**
 * Exercício 17 - Tabuada com while
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex17_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o número da tabuada: ");
        int base = entrada.nextInt();

        int fator = 1;
        System.out.println("Tabuada do " + base + ":");

        while (fator <= 10) {
            System.out.println(base + " x " + fator + " = " + (base * fator));
            fator++;
        }

        entrada.close();
    }
}
