package YgorFerreiraDeAraujo;

/**
 * Exercício 16 - Soma dos números de 1 a 100
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex16_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        int numero = 1;
        int soma = 0;                           // acumulador começa em zero

        while (numero <= 100) {
            soma += numero;                     // acumula o valor atual
            numero++;
        }

        System.out.println("A soma dos números de 1 a 100 é: " + soma);
    }
}
