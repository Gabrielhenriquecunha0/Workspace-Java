package listaD;

import java.util.Scanner;

public class D1 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double num1, num2;
		System.out.println("Digite o 1° número: ");
		num1 = leia.nextDouble();
		System.out.println("Digite o 2° número: ");
		num2 = leia.nextDouble();
		System.out.println("Primeiro número: " + num1);
		System.out.println("Segundo número: " + num2);
		
		if(num1 == num2) {
			System.out.println("Os dois números são iguais");
		}
		if(num1 > num2) {
			System.out.println("O primeiro número é maior que o segundo");
		}
		if(num1 < num2) {
			System.out.println("O segundo número é maior que o primeiro");
		}
		
	}

}
