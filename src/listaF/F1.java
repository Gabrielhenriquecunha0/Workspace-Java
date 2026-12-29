package listaF;

import java.util.Scanner;

public class F1 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int cod;
		System.out.println("Digite o código do seu departamento.");
		cod = leia.nextInt();
		
		if(cod == 10){
			System.out.println("Seu departamento é contabilidade.");
		}
		else if(cod == 12) {
			System.out.println("Seu departamento é almoxarifado");
		}else if(cod == 14) {
			System.out.println("Seu dertamento é Informática");
		}else {
				System.out.println("Código inválido!");
		}
	}

}
