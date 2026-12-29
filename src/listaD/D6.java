package listaD;

import java.util.Scanner;

public class D6 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int num;
		System.out.println("Digite algum número de 0 a 10: ");
		num = leia.nextInt();
		
		if(num == 0) {
			System.out.println("Zero");
		}
		if(num == 1) {
			System.out.println("Um");
		}
		if(num == 2) {
			System.out.println("Dois");
		}
		if(num == 3) {
			System.out.println("Tres");
		}
		if(num == 4) {
			System.out.println("Quatro");
		}
		if(num == 5) {
			System.out.println("Cinco");
		}
		if(num == 6) {
			System.out.println("Seis");
		}
		if(num == 7) {
			System.out.println("Sete");
		}
		if(num == 8) {
			System.out.println("Oito");
		}
		if(num == 9) {
			System.out.println("Nove");
		}
		if(num == 10) {
			System.out.println("Dez");
		}
		
	}

}
