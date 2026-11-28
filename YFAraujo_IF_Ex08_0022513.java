package YgorFerreiraDeAraujo;

import java.util.Scanner;

/**
 * Exercício 08 - Nome do mês
 * Aluno: Ygor Ferreira de Araujo - RA: 0022513
 */
public class YFAraujo_IF_Ex08_0022513 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Ygor Ferreira de Araujo - RA: 0022513");

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o número do mês (1 a 12): ");
        int mes = entrada.nextInt();

        String nome;
        switch (mes) {
            case 1:  nome = "Janeiro";   break;
            case 2:  nome = "Fevereiro"; break;
            case 3:  nome = "Março";     break;
            case 4:  nome = "Abril";     break;
            case 5:  nome = "Maio";      break;
            case 6:  nome = "Junho";     break;
            case 7:  nome = "Julho";     break;
            case 8:  nome = "Agosto";    break;
            case 9:  nome = "Setembro";  break;
            case 10: nome = "Outubro";   break;
            case 11: nome = "Novembro";  break;
            case 12: nome = "Dezembro";  break;
            default: nome = null;
        }

        if (nome == null) {
            System.out.println("Mês inválido! Digite um valor entre 1 e 12.");
        } else {
            // cases agrupados: vários valores compartilham o mesmo resultado
            int dias;
            switch (mes) {
                case 4:
                case 6:
                case 9:
                case 11:
                    dias = 30;
                    break;
                case 2:
                    dias = 28;      // 29 em ano bissexto
                    break;
                default:
                    dias = 31;
            }
            System.out.println("Mês " + mes + ": " + nome + " (" + dias + " dias)");
        }

        entrada.close();
    }
}
