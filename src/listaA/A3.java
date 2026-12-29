package listaA;

import java.util.Scanner;

public class A3 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double cent, far;
		System.out.println("Insira a temperatura em graus centigrados:");
		cent = leia.nextDouble();
		far = ((9 * cent + 160) / 5);
		System.out.println("A conversão para Farenheint: " + far + "F");
		

	}

}
