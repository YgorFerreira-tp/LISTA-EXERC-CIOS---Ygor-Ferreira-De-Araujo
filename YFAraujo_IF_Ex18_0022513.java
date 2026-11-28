package YgorFerreiraDeAraujo;

import java.util.Scanner;

/**
 * Exercício 18 - Senha até acertar
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex18_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        Scanner entrada = new Scanner(System.in);

        String senhaCorreta = "ygor@2026";
        String tentativa = "";
        int tentativas = 0;

        while (!tentativa.equals(senhaCorreta)) {   // repete enquanto estiver ERRADA
            System.out.print("Digite a senha: ");
            tentativa = entrada.nextLine();
            tentativas++;

            if (!tentativa.equals(senhaCorreta)) {
                System.out.println("Senha incorreta! Tente novamente.");
            }
        }

        System.out.println("Senha correta! Tentativas realizadas: " + tentativas);

        entrada.close();
    }
}
