package YgorFerreiraDeAraujo;

/**
 * Exercício 13 - Números de 1 a 10
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex13_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        int numero = 1;                         // valor inicial

        while (numero <= 10) {                  // condição testada ANTES do bloco
            System.out.println("Número: " + numero);
            numero++;                           // atualização: evita laço infinito
        }
    }
}
