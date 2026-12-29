package listaAExtra;

import java.util.Scanner;

public class A6Extra {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double valorP, valorN, etapa1, etapa2; 
		System.out.println("Digite a quantida pedida pela(tonelada): ");
		valorP = leia.nextDouble();
		
		etapa1 = (valorP * 0.02);
		etapa2 = (etapa1 * 0.03);
		valorN = (valorP + etapa1 + etapa2);
		
		System.out.println("Valor necessário a ser retirado:" + valorN);
	}

}
