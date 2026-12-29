package listaI;

import java.util.Scanner;

public class I10 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int i, n;
		double maior, menor, numero;
		maior = 0;
		menor = 99999999;
		System.out.println("Quantos numero voce quer checar? ");
		n = leia.nextInt();
		
		for(i = 1; i <= n; i++) {
			System.out.println("Digite o " + i + "° numero:");
			numero = leia.nextDouble();
			
			if(numero > maior) {
				maior = numero;
			}
			if(numero < menor) {
				menor = numero;
			}
		}
		
		System.out.println("Maior número: " + maior);
		System.out.println("Menor número: " + menor);
		
	}

}
