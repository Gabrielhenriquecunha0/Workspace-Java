package listaF;

import java.util.Scanner;

public class F2 {

	public static void main(String[] args) {
			Scanner leia = new Scanner(System.in);
			int idade;
			System.out.println("Digite a sua idade: ");
			idade = leia.nextInt();
			
			if (idade < 6 ) {
				System.out.println("Você não pode jogar futebol ainda!");
			}else if (idade <= 8) {
				System.out.println("Categoria: Dente de leite.");
			}else if(idade <= 11) {
				System.out.println("Categoria: Pré-Mirim.");
			}else if(idade <= 13) {
				System.out.println("Categoria: Mirim.");
			}else if(idade <= 15) {
				System.out.println("Categoria: Infantil.");
			}else if(idade <= 17) {
				System.out.println("Categoria: Juvenil.");
			}else if(idade <= 20) {
				System.out.println("Categoria: Juniores.");
			}else {
				System.out.println("Você está muito(a) velho(a) para jogar na nossa escolinha.");
			}
				
	}

}