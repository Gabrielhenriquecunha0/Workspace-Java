package listaAExtra2;

import java.util.Scanner;

public class A7Extra2 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double vendaT, salF, com;
		System.out.println("Digite o valor total das vendas: ");
		vendaT = leia.nextDouble();
		
		com = (vendaT * 0.15);
		salF = (1700 + com);
		
		System.out.println("Comissão ganha:" + com);
		System.out.println("Sálario final:" + salF);
		
	}

}
