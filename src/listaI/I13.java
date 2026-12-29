package listaI;

import java.util.Scanner;

public class I13 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int i;
		double somaI, multI, somaP, multP;
		somaI = 0;
		multI = 1;
		somaP = 0;
		multP = 1;
		for(i = 1; i <= 20; i++) {
			if(i % 2 != 0) {
				somaI += i;
				multI *= i;
			}
			if(i % 2 == 0) {
				somaP += i;
				multP *= i;
			}
		}
		
		System.out.println("Soma dos numeros Impares: " + somaI);
		System.out.println("Multiplicação dos numeros Impares: " + multI + "\n");
		System.out.println("Soma dos numeros Pares: " + somaP);
		System.out.println("Multiplicação dos numeros Pares:" + multP);
		
	}

}
