package listaD;

import java.util.Scanner;

public class D8 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int num1, num2, div;
		System.out.println("Digite o 1° número:");
		num1 = leia.nextInt();
		System.out.println("Digite o 2° número:");
		num2 = leia.nextInt();
		
		if(num1 > num2) {
			div = num1 / num2;
		}
		if(num1 < num2) {
			div = num2 / num1;
		}
		if(num1 == num2) {
			div = num1 / num2;
		}
		
	}

}
