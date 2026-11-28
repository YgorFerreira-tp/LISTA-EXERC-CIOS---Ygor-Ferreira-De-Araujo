package YgorFerreiraDeAraujo;

/**
 * Exercício 25 - Números de 1 a 100
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex25_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        for (int i = 1; i <= 100; i++) {        // inicialização; condição; atualização
            System.out.printf("%3d ", i);
            if (i % 10 == 0) {                  // quebra a linha a cada 10 números
                System.out.println();
            }
        }
    }
}
