package YgorFerreiraDeAraujo;

import java.util.Scanner;

/**
 * Exercício 07 - Dia da semana
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex07_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite um número de 1 a 7: ");
        int numero = entrada.nextInt();

        String dia;
        String tipo;

        switch (numero) {
            case 1:
                dia = "Domingo";
                tipo = "fim de semana";
                break;
            case 2:
                dia = "Segunda-feira";
                tipo = "dia útil";
                break;
            case 3:
                dia = "Terça-feira";
                tipo = "dia útil";
                break;
            case 4:
                dia = "Quarta-feira";
                tipo = "dia útil";
                break;
            case 5:
                dia = "Quinta-feira";
                tipo = "dia útil";
                break;
            case 6:
                dia = "Sexta-feira";
                tipo = "dia útil";
                break;
            case 7:
                dia = "Sábado";
                tipo = "fim de semana";
                break;
            default:
                dia = null;
                tipo = null;
        }

        if (dia == null) {
            System.out.println("Número inválido! Digite um valor entre 1 e 7.");
        } else {
            System.out.println("Dia " + numero + ": " + dia + " (" + tipo + ")");
        }

        entrada.close();
    }
}
