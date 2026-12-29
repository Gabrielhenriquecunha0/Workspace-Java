package listaF;

import java.util.Scanner;

public class F9 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int valor;
		System.out.println("Digite um valor inteiro:");
		valor = leia.nextInt();
		
		if(valor % 4 != 0) {
			System.out.println("Esse numero não é divisivel por 4.");
		}else if(valor % 5 == 0){
			System.out.println("Esse numero é divisivel por 4 e por 5.");
		}
		if(valor % 5 != 0) {
			System.out.println("Esse numero não é divisivel por 5.");
		}
		
	}
}
