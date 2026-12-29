package listaD;

import java.util.Scanner;

public class D7 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int num;
		System.out.println("Digite algum número de 0 a 10: ");
		num = leia.nextInt();
		
		if(num > 4) {
			if(num < 11) {
				System.out.println("O numero está entre 5 e 10");
			}
		}
		if(num < 5) {
			System.out.println("O número é menor que 5");
		}
		if(num > 10) {
			System.out.println("O número é maior que 10");
		}
		
		
	}

}
