package listaAExtra2;

import java.util.Scanner;

public class A1Extra2 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double larg, comp, area, valM, valorT;
		System.out.println("Digite a largura do terreno: ");
		larg = leia.nextDouble();
		System.out.println("Digite o comprimento do terreno: ");
		comp = leia.nextDouble();
		System.out.println("Digite o valor do metro quadrado: ");
		valM = leia.nextDouble();
				
		area = (larg * comp);
		valorT = ( valM * area);
		
		System.out.println("Área da casa:" + area);
		System.out.println("Valor da casa:" + valorT);
	}

}