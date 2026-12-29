package listaD;

import java.util.Scanner;

public class D3 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int cod;
		System.out.println("Digite o seu código: ");
		cod = leia.nextInt();
		if(cod > 4) {
			System.out.println("Código inválido!!!");
		}
		if(cod < 1) {
			System.out.println("Código inválido!!!");
		}
		if(cod == 1) {
			System.out.println("Seu departamento é Expedição");
		}
		if(cod == 2) {
			System.out.println("Seu departamento é Recursos Humanos");
		}
		if(cod == 3) {
			System.out.println("Seu departamento é Logística");
		}
		if(cod == 4) {
			System.out.println("Seu departamento é Contabilidade");
		}
			
	
	}

}
