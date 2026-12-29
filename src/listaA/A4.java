package listaA;

import java.util.Scanner;

public class A4 {

	public static void main(String[] args) {
		Scanner leia = new Scanner (System.in);
		double raio, alt, vol;
		System.out.println("Digite o raio:");
		raio = leia.nextDouble();
		System.out.println("Digite o altura:");
		alt = leia.nextDouble();
		vol = (3.14 * (raio * raio) * alt);
		System.out.println("O valor do volume é:" + vol);

	}

}
