package YgorFerreiraDeAraujo;

/**
 * Exercício 14 - Pares de 2 a 20
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex14_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        int par = 2;
        System.out.println("Números pares de 2 a 20:");

        while (par <= 20) {
            System.out.print(par + " ");
            par = par + 2;                      // salta de dois em dois
        }
        System.out.println();
    }
}
