package inicial;

import java.util.Scanner;

public class ExemploF {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double n1, n2, media;
		System.out.println("Digite a 1° nota: ");
		n1 = leia.nextDouble();
		System.out.println("Digite a 2° nota: ");
		n2 = leia.nextDouble();
		
		media = ((n1 + n2) / 2);
		
		System.out.println("Sua média foi: " + media);
		
		if (media >=6 ) {
			System.out.println("Aprovado parabéns!!!");
		} else {
			System.out.println("Reprovado!!!!!!!!!!!");
		}
		
	}

}
