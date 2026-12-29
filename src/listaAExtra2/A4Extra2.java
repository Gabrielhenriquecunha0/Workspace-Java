package listaAExtra2;

import java.util.Scanner;

public class A4Extra2 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double custoF, imp, rev, valorT;
		System.out.println("Digite o custo de fabrica do automovel(R$): ");
		custoF = leia.nextDouble();
		
		rev = (custoF * 0.25);
		imp = (custoF * 0.45);
		valorT = (custoF + rev + imp);
		
		System.out.println("Custo de fabrica:" + custoF);
		System.out.println("Porcentagens de custo:" + (rev + imp));
		System.out.println("Valor total ao consumidor:" + valorT);
	}

}
