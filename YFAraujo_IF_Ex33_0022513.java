package YgorFerreiraDeAraujo;

import java.util.Locale;

/**
 * Exercício 33 - Média de seis notas
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex33_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        double[] notas = {8.0, 6.5, 7.0, 9.5, 5.5, 10.0};
        double soma = 0;

        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];                    // acumula cada nota
        }
        double media = soma / notas.length;      // média = soma / quantidade

        Locale brasil = Locale.forLanguageTag("pt-BR");
        System.out.println(String.format(brasil, "Soma das notas: %.1f", soma));
        System.out.println(String.format(brasil, "Média das notas: %.2f", media));
    }
}
