package listaA;

import java.util.Scanner;

public class A6 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double hrst, vh, pd, salb, sall, td;
		System.out.println("Digite as horas trabalhadas do funcionário");
		hrst = leia.nextDouble();
		System.out.println("Digite o valor da hora trabalhada");
		vh = leia.nextDouble();
		System.out.println("Digite o percentual de desconto");
		pd = leia.nextDouble();
		salb = (hrst * vh);
		td = (pd / 100 * salb);
		sall = (salb - td);
		System.out.println("Salario bruto:" + salb);
		System.out.println("Valor total do desconto:" + td);
		System.out.println("Salario líquido:" + sall);
	}

}
