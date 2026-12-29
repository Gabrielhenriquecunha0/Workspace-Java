package listaAExtra;

import java.util.Scanner;

public class A5Extra {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double salF, comF, carV, vendaT, valorT, comT, salT ;
		System.out.println("Digite o valor do salário fixo do funcionário: ");
		salF = leia.nextDouble();
		System.out.println("Digite a comissão ganha por carro: ");
		comF = leia.nextDouble();
		System.out.println("Digite quantos carros o funcionário vendeu: ");
		carV = leia.nextDouble();
		System.out.println("Digite o valor total de vendas deste funcionário: ");
		vendaT = leia.nextDouble();
		
		valorT = (vendaT * 0.05);
		comT = (comF * carV);
		salT = (salF + comT + valorT);
		
		System.out.println("Salário fixo:" + salF);
		System.out.println("Comissão total:" + comT);
		System.out.println("Ganho extra:" + valorT);
		System.out.println("Carros vendidos:" + carV);
		System.out.println("Sálario total:" + salT);
		
	}

}
