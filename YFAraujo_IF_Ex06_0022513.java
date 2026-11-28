package YgorFerreiraDeAraujo;

import java.util.Scanner;

/**
 * Exercício 06 - Conferir senha
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex06_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        Scanner entrada = new Scanner(System.in);

        String senhaCadastrada = "ygor@2026";   // senha guardada no sistema

        System.out.print("Digite a senha: ");
        String senhaDigitada = entrada.nextLine();

        if (senhaCadastrada.equals(senhaDigitada)) {
            System.out.println("Senha correta. Acesso liberado!");
        } else {
            System.out.println("Senha incorreta. Acesso negado!");
        }

        entrada.close();
    }
}
