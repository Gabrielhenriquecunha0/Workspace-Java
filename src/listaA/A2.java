package listaA;

import java.util.Scanner;

public class A2 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double lado1, lado2, area;
		System.out.println("Digite o primeiro lado:");
		lado1 = leia.nextDouble();
		System.out.println("Digite o segundo lado:");
		lado2 = leia.nextDouble();
		area = (lado1 * lado2);
		System.out.println("O resultado da area do retangulo é " + area);
				

	}

}
