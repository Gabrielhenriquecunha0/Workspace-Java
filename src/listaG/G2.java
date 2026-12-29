package listaG;

import java.util.Scanner;

public class G2 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int cod;
		System.out.println("Digite o seu codigo de departamento:");
		cod = leia.nextInt();
		
		switch(cod) {
		case 10:
			System.out.println("Departamento expedição.");
			break;
		case 20:
			System.out.println("Departamento Recursos Humanos.");
			break;
		case 30:
			System.out.println("Departamento Logística.");
			break;
		case 40:
			System.out.println("Departamento Contabilidade.");
			break;
		case 50:
			System.out.println("Departamento Departamento Pessoal.");
			break;
		case 60:
			System.out.println("Departamento Informática.");
			break;
		default:
			System.out.println("Código iválido!!!");
		}
		
	}

}
