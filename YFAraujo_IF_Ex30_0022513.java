package YgorFerreiraDeAraujo;

/**
 * Exercício 30 - Soma dos pares de 1 a 100
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex30_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        int soma = 0;

        for (int par = 2; par <= 100; par += 2) {   // somente números pares
            soma += par;
        }

        System.out.println("A soma dos números pares de 1 a 100 é: " + soma);
    }
}
