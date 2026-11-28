package YgorFerreiraDeAraujo;

/**
 * Exercício 34 - Maior elemento
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex34_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        int[] valores = {34, 8, 71, 19, 56, 90, 43};

        int maior = valores[0];                  // supõe que o primeiro é o maior
        int posicao = 0;

        for (int i = 1; i < valores.length; i++) {
            if (valores[i] > maior) {            // encontrou um valor maior
                maior = valores[i];
                posicao = i;
            }
        }

        System.out.println("Maior elemento: " + maior + " (posição " + posicao + ")");
    }
}
