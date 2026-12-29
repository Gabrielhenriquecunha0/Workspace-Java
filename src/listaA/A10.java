package listaA;

import java.util.Scanner;

public class A10 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double a, b, c;
		System.out.println("Digite o 1º valor");
		a = leia.nextDouble();
		System.out.println("digite o 2º valor");
		b = leia.nextDouble();
		System.out.println("Valor A :" + a);
		System.out.println("Valor B:" + b);
		System.out.println("Fazendo a troca...");
		c = (a);
		a = (b);
		b = (c);
		System.out.println("Valor A :" + a);
		System.out.println("Valor B:" + b);
		
	}

}
