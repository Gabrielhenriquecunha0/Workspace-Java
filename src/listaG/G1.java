package listaG;

import java.util.Scanner;

public class G1 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int cod;
		System.out.println("Digite o seu código: ");
		cod = leia.nextInt();
		
		switch(cod) {
		case 1:
			System.out.println("Identificador inválido!!");
			break;
		case 2:
			System.out.println("Esperando número inteiro!!");
			break;
		case 3:
			System.out.println("Tipo de dado indefinido!!");
			break;
		case 4:
			System.out.println("parâmetro incorreto!!");
			break;
		case 5:
			System.out.println("Memória insuficiente!!");
			break;
		default:
			System.out.println("ERROR!!!!");
		}
		

	}

}
