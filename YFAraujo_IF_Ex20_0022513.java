package YgorFerreiraDeAraujo;

/**
 * Exercício 20 - Ímpares de 1 a 19
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex20_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        int impar = 1;
        System.out.println("Números ímpares de 1 a 19:");

        do {
            System.out.print(impar + " ");
            impar += 2;                         // 1, 3, 5, 7...
        } while (impar <= 19);

        System.out.println();
    }
}
