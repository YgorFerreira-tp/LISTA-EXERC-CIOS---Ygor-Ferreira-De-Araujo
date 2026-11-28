package YgorFerreiraDeAraujo;

import java.util.Scanner;

/**
 * Exercício 11 - Operação matemática
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex11_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        double a = lerNumero(entrada);
        System.out.print("Digite o segundo número: ");
        double b = lerNumero(entrada);
        System.out.print("Escolha a operação (+, -, *, /): ");
        char operacao = entrada.next().charAt(0);

        switch (operacao) {
            case '+':
                System.out.println(a + " + " + b + " = " + (a + b));
                break;
            case '-':
                System.out.println(a + " - " + b + " = " + (a - b));
                break;
            case '*':
                System.out.println(a + " * " + b + " = " + (a * b));
                break;
            case '/':
                if (b == 0) {
                    System.out.println("Erro: não é possível dividir por zero.");
                } else {
                    System.out.println(a + " / " + b + " = " + (a / b));
                }
                break;
            default:
                System.out.println("Operação inválida! Use +, -, * ou /.");
        }

        entrada.close();
    }

    // lê um número, troca vírgula por ponto e converte para double
    static double lerNumero(Scanner leitor) {
        String texto = leitor.next().replace(',', '.');
        return Double.parseDouble(texto);
    }
}
