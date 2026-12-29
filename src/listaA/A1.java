package listaA;

import java.util.Scanner;

public class A1 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double num1, num2, num3, num4, res;
		
		System.out.println("insira o 1º valor:");
		num1 = leia.nextDouble();
		System.out.println("insira o 2º valor:");
		num2 = leia.nextDouble();
		System.out.println("insira o 3º valor:");
		num3 = leia.nextDouble();
		System.out.println("insira o 4º valor:");
		num4 = leia.nextDouble();
		
		res = ((num1 + num2 + num3 + num4) / 4);
		
		System.out.println("Media dos valores:" + res);
	}

}
