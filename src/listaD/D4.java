package listaD;

import java.util.Scanner;

public class D4 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double num1, num2, dif;
		System.out.println("Digite o 1° número:");
		num1 = leia.nextDouble();
		System.out.println("Digite o 2° número:");
		num2 = leia.nextDouble();
		
		if(num1 > num2) {
			dif = num1 - num2;
			System.out.println("A diferença do maior numero para o menor: " + dif);
		}
		if(num1 < num2) {
			dif = num2 - num1;
			System.out.println("A diferença do maior numero para o menor: " + dif);
		}
		if(num1 == num2) {
			System.out.println("Os dois números são iguais!");
		}
		
	}

}
