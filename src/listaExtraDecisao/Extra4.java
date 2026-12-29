package listaExtraDecisao;

import java.util.Scanner;

public class Extra4 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double numC, saldo, deb, cred, saldoT;
		System.out.println("Digite o número da conta: ");
		numC = leia.nextDouble();
		System.out.println("Digite o seu saldo: ");
		saldo = leia.nextDouble();
		System.out.println("Digite o seu debito: ");
		deb = leia.nextDouble();
		System.out.println("Digite o seu credito: ");
		cred = leia.nextDouble();
		
		saldoT = saldo - deb + cred;
		
		System.out.println("Saldo Atual: " + saldoT);
		if(saldoT > 0) {
			System.out.println("Saldo Positivo.");
		}else {
			System.out.println("Saldo Negativo.");
		}

	}

}
