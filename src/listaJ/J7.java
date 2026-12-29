package listaJ;

import java.util.Scanner;

public class J7 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int resp, esc, matrix = 0, sdosAneis = 0;
		
		
		
		
		while(true) {
			System.out.println("<---PESQUISA MELHOR FILME--->");
			System.out.println("Qual filme indicado deve ganhar o prêmio:");
			System.out.println("[1] Matrix");
			System.out.println("[2] Senhor dos Anéis");
			esc = leia.nextInt();
			System.out.println("=============================");
			
			if(esc == 1) {
				matrix++;
			}else if(esc == 2){
				sdosAneis++;
			}else {
				System.out.println("Escolha inválida!!!\nAnulando o Voto...");
			}
			
			System.out.println("Deseja continuar a pesquisa?");
			System.out.println("[1] Sim");
			System.out.println("[2] Não");
			resp = leia.nextInt();
			
			if(resp == 2) {
				break;
			}else if(resp > 2 || resp < 1) {
				System.out.println("Digito inválido!!!\nInterrompendo pesquisa...");
				break;
			}
			
		}
		System.out.println("Votos Matrix:" + matrix);
			System.out.println("Votos Senhor dos Anéis: " + sdosAneis);
			
			if(matrix > sdosAneis){
				System.out.println("Matrix ganhou o prêmio!!!");
			}else if(sdosAneis > matrix){
				System.out.println("Senhor dos Anéis ganhou o prêmio!!!");
			}else{
				System.out.println("Empatou!!!");
			}
			
	}

}
