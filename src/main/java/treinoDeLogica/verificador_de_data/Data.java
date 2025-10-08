package treinoDeLogica.verificador_de_data;

import java.util.Scanner;

public class Data {
    public static void main(String[] args) {

        int diasDoMes[] = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        Scanner input = new Scanner(System.in);
        boolean testeAno = false;

        System.out.print("Dia: ");
        int dia = input.nextInt();
        System.out.print("Mês: ");
        int mes = input.nextInt();
        System.out.print("Ano: ");
        int ano = input.nextInt();

        // Verificação de ano bissexto
        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
            diasDoMes[2] = 29; // fevereiro tem 29 dias
            testeAno = true;
            if (dia > diasDoMes[mes]) {
                dia = 1;
                mes++;
                if (mes > 12) {
                    mes = 1;
                    ano++;
                }
            }

            System.out.printf("%d/%d/%d", dia, mes, ano);

            if (testeAno) {
                System.out.println(" --> Ano é bissexto");
            } else {
                System.out.println(" --> Ano não é bissexto");
            }
        }
    }
}
