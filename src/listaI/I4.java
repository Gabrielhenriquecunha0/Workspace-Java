package listaI;

import java.util.Scanner;

public class I4 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int i, a;
		System.out.println("Digite o número que você quer saber a tabuada: ");
		a = leia.nextInt();
		for(i = 0; i < 11; i++) {
			System.out.println(a + " * " + i + " = " + (a * i));
		}

	}

}
