package listaAExtra;

import java.util.Scanner;

public class A3Extra {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double anos, meses, dias, diasT;
		System.out.println("Digite sua idade em anos: ");
		anos = leia.nextDouble();
		System.out.println("Agora digite os meses: ");
		meses = leia.nextDouble();
		System.out.println("Agora digite os dias: ");
		dias = leia.nextDouble();
		diasT = ((anos * 365) + (meses * 30) + dias);
		System.out.println("Sua idade total em dias é de " + diasT + "Dias");
	}

}