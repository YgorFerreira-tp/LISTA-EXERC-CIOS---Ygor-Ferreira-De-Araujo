package YgorFerreiraDeAraujo;

import java.util.Scanner;

/**
 * Exercício 03 - Aluno aprovado com nota 7 ou mais
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex03_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite a nota do aluno (0 a 10): ");
        // troca vírgula por ponto para converter em qualquer idioma do sistema
        String texto = entrada.nextLine().trim().replace(',', '.');
        double nota = Double.parseDouble(texto);

        if (nota >= 7.0) {
            System.out.println("Nota " + nota + ": aluno APROVADO.");
        } else {
            System.out.println("Nota " + nota + ": aluno REPROVADO.");
        }

        entrada.close();
    }
}
