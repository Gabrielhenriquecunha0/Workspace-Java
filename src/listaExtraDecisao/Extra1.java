package listaExtraDecisao;

import java.util.Scanner;

public class Extra1 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double valorP, quantP, valorT, desc, valorF;
		System.out.println("Digite o valor do produto: ");
		valorP = leia.nextDouble();
		System.out.println("Digite a quantidade comprada desta produto");
		quantP = leia.nextDouble();
		
		valorT = valorP * quantP;
		
		if(quantP > 10) {
			desc = valorT * 0.10;
		}else {
			desc = valorT * 0.06;
		}
		
		valorF = valorT - desc;
				
		System.out.println("<--- NOTINHA FISCAL --->");
		System.out.println("Valor do produto: " + valorP);
		System.out.println("Quantidade comprada: " + quantP);
		System.out.println("Valor total da compra: " + valorT);
		if(quantP >= 10) {
			System.out.println("Percentual de desconto: 10%");
		}else {
			System.out.println("Percentual de desconto: 6%");
		}
		System.out.println("Desconco da compra: " + desc + "\n");
		System.out.println("Valor Final a ser pago: " + valorF);
	}	

}
