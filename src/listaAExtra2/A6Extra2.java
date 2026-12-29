package listaAExtra2;

import java.util.Scanner;

public class A6Extra2 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double saldo, pix1, pix2, pix3;
		
		saldo = 3000;
		System.out.println("Faça 3 pix que não ultrapassem de R$3000");
		System.out.println("Digite o valor do 1º pix");
		pix1 = leia.nextDouble();
		System.out.println("Digite o valor do 2º pix");
		pix2 = leia.nextDouble();
		System.out.println("Digite o valor do 3º pix");
		pix3 = leia.nextDouble();
		
		saldo = (saldo - pix1 - pix2 - pix3);
		
		System.out.println("Saldo inicial: R$3000");
		System.out.println("Saldo final: R$" + saldo);
	}

}
