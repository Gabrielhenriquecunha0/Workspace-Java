package listaA;

import java.util.Scanner;

public class A5 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double prodb, prodd, desc;
		System.out.println("Digite o valor bruto do produto:");
		prodb = leia.nextDouble();
		prodd = (prodb - prodb * 0.10);
		desc = (prodb * 0.10);
		System.out.println("Valor total do produto:" + prodb);
		System.out.println("Valor do desconto:" + desc);
		System.out.println("Valor do produto com desconto:" + prodd);
		

	}

}
