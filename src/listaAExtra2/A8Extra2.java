package listaAExtra2;

import java.util.Scanner;

public class A8Extra2 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double numP, parcP, valorP, totalP, salD;
		System.out.println("Digite o numero de prestações: ");
		numP = leia.nextDouble();
		System.out.println("Digite o numero de prestações pagas: ");
		parcP = leia.nextDouble();
		System.out.println("Digite o valor da parcela: ");
		valorP = leia.nextDouble();
		
		totalP = (parcP * valorP);
		salD = (numP - parcP) * valorP;
		
		System.out.println("Total pago:" + totalP);
		System.out.println("Saldo devedor:" + salD);
			
	}

}
