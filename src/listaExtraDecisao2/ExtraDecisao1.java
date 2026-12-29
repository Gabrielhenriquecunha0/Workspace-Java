package listaExtraDecisao2;

import java.util.Scanner;

public class ExtraDecisao1{
    public static void main(String[] args){
        Scanner leia = new Scanner(System.in);
        double prodV, prodD = 0, desc;
        int escolha;

        System.out.println("Digite o valor do produto:");
        prodV = leia.nextDouble();

        System.out.println("[1]Venda a vista - 10% Desconto.");
        System.out.println("[2]Venda a prazo 30 dias - 3% Acréscimo.");
        System.out.println("[3]Venda a prazo de 60 dias - 6% acréscimo.");
        System.out.println("[4]Venda com prazo de 90 dias - 9% acréscimo.");
        System.out.println("[5]Venda com cartão de débito - preço normal.");
        System.out.println("[6]Venda com cartão de crédito - 1,5% acréscimo.");
        escolha = leia.nextInt();


        switch(escolha){
            case 1:
                desc = prodV * 0.10;
                prodD = prodV - desc;
                break;
            case 2:
                desc = prodV * 0.03;
                prodD = prodV + desc;
                break;
            case 3:
                desc = prodV * 0.06;
                prodD = prodV + desc;
                break;
            case 4:
                desc = prodV * 0.09;
                prodD = prodV + desc;
                break;
            case 5:
                prodD = prodV;
                desc = 0;
                break;
            case 6:
                desc = prodV * 0.015;
                prodD = prodV + desc;
                break;
            default:
                System.out.println("Código Invalido");
        }

        System.out.println("=== Nota Fiscal ===");

        System.out.println("Valor total do produto: R$" + prodV);
        switch(escolha){
            case 1:
                System.out.println("Forma de Pagamento: Venda a vista");
                System.out.println("Percentual do Desconto: 10%");
                break;
            case 2:
                System.out.println("Forma de Pagamento: Venda a prazo 30 dias");
                System.out.println("Percentual do Acréscimo: 3%");
                break;
            case 3:
                System.out.println("Forma de Pagamento: Venda a prazo de 60 dias");
                System.out.println("Percentual do Acréscimo: 6%");
                break;
            case 4:
                System.out.println("Forma de Pagamento: Venda com prazo de 90 dias");
                System.out.println("Percentual do Acréscimo: 9%");
                break;
            case 5:
                System.out.println("Forma de Pagamento: Venda com cartão de débito");
                System.out.println("Percentual do Desconto: 0%");
                break;
            case 6:
                System.out.println("Forma de Pagamento: Venda com cartão de crédito");
                System.out.println("Percentual do Acréscimo: 1,5%");
                break;
            default:
                System.out.println("Forma de Pagamento: ---");
        }
        System.out.println("Valor do Produto Final: R$" + prodD);

    }
}