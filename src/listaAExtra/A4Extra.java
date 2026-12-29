package listaAExtra;

import java.util.Scanner;

public class A4Extra {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double custoF, precoT, precoImp, precoD;
		System.out.println("Custo de fabrica do carro: ");
		custoF = leia.nextDouble();
		precoImp = (custoF * 0.45);
		precoD = (custoF * 0.28);
		precoT = (custoF + precoImp + precoD);
		System.out.println("Custo de fabrica do veiculo: " + custoF);
		System.out.println("Imposto acrescido ao veiculo: " + precoImp);
		System.out.println("percentual do distribuidor: " + precoD);
		System.out.println("Valor final do veiculo: " + precoT);	
	}

}
