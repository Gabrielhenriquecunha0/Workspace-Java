package listaAExtra2;

import java.util.Scanner;

public class A9Extra2 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double valor, prestacao, taxa, diasA;
		System.out.println("Digite o valor da prestação: ");
		valor = leia.nextDouble();
		System.out.println("Digite o valor da taxa imposta pelo banco: ");
		taxa = leia.nextDouble();
		System.out.println("Digite os dias de atraso: ");
		diasA = leia.nextDouble();

		prestacao = (valor + (valor * (taxa/100) * diasA));
		
		System.out.println("Valor da prestação: " + prestacao);		
	}

}
