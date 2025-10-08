package treinoDeLogica.verificador_de_peso_ideal;

import java.util.Scanner;

public class PesoIdeal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        float altura;
        int genero;
        double pesoIdeal;
        double alturaHomens = 0,alturaMulheres = 0;
        double quantidadeDeHomens =0,quantidadeDeMulheres = 0;


        int num;
        do {
            System.out.println("QUAL O PESO IDEAL PARA A SUA ALTURA?");
            System.out.println("Digite seu gênero:\n1 - Homem \n2 - Mulher");
            genero = input.nextInt();
            System.out.println("Digite sua altura (1,70 por exemplo):");
            altura = input.nextFloat();

            if (genero == 1) { //homem
                pesoIdeal = (77.7 * altura) - 58;
                alturaHomens += altura;
                quantidadeDeHomens++;
                System.out.printf("Peso ideal: %.2f", pesoIdeal);

            }
            else if (genero == 2) { //mulher
                pesoIdeal = (62.1 * altura) - 44.7;
                alturaMulheres += altura;
                quantidadeDeMulheres++;
                System.out.printf("Peso ideal: %.2f\n", pesoIdeal);
            }
            else {
                System.out.println("Numero invalido");
            }

            System.out.println("\n===============");
            System.out.println("     Menu      ");
            System.out.println("0 - Para sair ");
            System.out.println("1 - Para seguir ");
            System.out.println("===============");
            num = input.nextInt();

        }while(num!=0);
        System.out.println("-----Media-----");
        System.out.printf("Homens: %.2f\n",alturaHomens/quantidadeDeHomens);
        System.out.printf("Mulheres: %.2f",alturaMulheres/quantidadeDeMulheres);
    }
}
