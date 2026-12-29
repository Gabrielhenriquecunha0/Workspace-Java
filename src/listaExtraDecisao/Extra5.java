package listaExtraDecisao;

import java.util.Scanner;

public class Extra5 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double qAtual, qMaxima, qMinima, qMedia;
		System.out.println("Digite a quantidade atual do estoque: ");
		qAtual = leia.nextDouble();
		System.out.println("Digite a quantidade Maxima do estoque: ");
		qMaxima = leia.nextDouble();
		System.out.println("Digite a quantidade minima do estoque:  ");
		qMinima = leia.nextDouble();
		
		qMedia = (qMaxima + qMinima) / 2;
		
		if(qAtual >= qMedia) {
			System.out.println("Não efetuar compra!!!");
		}else {
			System.out.println("Efetuar compra!");
		}
		
		
		
	}

}
