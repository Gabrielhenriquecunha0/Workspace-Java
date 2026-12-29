package listaAExtra2;

import java.util.Scanner;

public class A2Extra2 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double precU, qnt, dinP, precT, troco;
		
		System.out.println("Digite o valor do produto: ");
		precU = leia.nextDouble();
		System.out.println("Digite a quantidade comprada do produto: ");
		qnt = leia.nextDouble();		
		System.out.println("Digite o valor pago em dinheiro pelo cliente: ");
		dinP = leia.nextDouble();
		
		precT = (precU * qnt);
		troco = (dinP - precT);
		
		System.out.println("Valor do troco:" + troco);
			
	}

}
