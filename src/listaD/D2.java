package listaD;

import java.util.Scanner;

public class D2 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double num;
		System.out.println("Digite algum valor: ");
		num = leia.nextDouble();
		
		if(num == 100) {
			System.out.println("O número é igual a 100");
		}
		if(num > 100) {
			System.out.println("O número é maior que 100");
		}
		if(num < 100) {
			System.out.println("O número é menor que 100");
		}
	}

}
