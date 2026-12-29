package listaG;

import java.util.Scanner;

public class G5 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int idade;
		System.out.println("Digite a sua idade:");
		idade = leia.nextInt();
		
		switch(idade) {
		case 6:
		case 7:
		case 8:
			System.out.println("Categoria: Dente de leite.");
			break;
		case 9:
		case 10:
		case 11:
			System.out.println("Categoria: Pré-Mirim.");
			break;
		case 12:
		case 13:
			System.out.println("Categoria: Mirim.");
			break;
		case 14:
		case 15:
			System.out.println("Categoria: Infantil.");
			break;
		case 16:
		case 17:
			System.out.println("Categoria: Juvenil.");
			break;
		case 18:
		case 19:
		case 20:
			System.out.println("Categoria: Juveniores.");
			break;
		default:
			System.out.println("Idade não permitida para a nossa escolinha.");
			
		}
		
		
	}

}
