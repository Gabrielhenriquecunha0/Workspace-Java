package inicial;

import java.util.Scanner;

public class DesafioWhile2 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int totalP = 0, esc = 0, perg;
		double time1 = 0, time2 = 0;
		double placar1 = 0, placar2 = 0, placar3 = 0, placar4 = 0;
		int placar = 0;
		
		
		while(true) {
			while(esc < 1 || esc > 2) {
				System.out.println("\n=====PALPITE-LIBERTADORES=====");
				System.out.println("Qual time será campeão?");
				System.out.println("[1]Estudiantes");
				System.out.println("[2]Palmeiras");
				esc = leia.nextInt();
				if(esc < 1 || esc > 2) {
					System.out.println("Escolha inválida!!!\nEscolha Novamente.");
				}
			}
			if(esc == 1) {
				time1++;
			}else {
				time2++;
			}
			
			System.out.println("\n====PALPITE-DO-PLACAR====");
			System.out.println("[1] 1x1(5x4 Penaltis)");
			System.out.println("[2] 2x1");
			System.out.println("[3] 4x1");
			System.out.println("[4]Outros placares");
			placar = leia.nextInt();
			
			if(placar == 1) {
				placar1++;
			}else if(placar == 2) {
				placar2++;
			}else if(placar == 3) {
				placar3++;
			}else{
				placar4++;
			}
			
			
			totalP++;
			esc = 0;
			
			System.out.println("Pressione qualquer tecla numérica para continuar.");
			System.out.println("Para encerrar clique no botão 0.");
			perg = leia.nextInt();
			if(perg == 0) {
				System.out.println("Encerrando...");
				break;
			}
		}
		
		System.out.println("\nRESULTADO:");
		System.out.println("Total de pessoas que participaram: " + totalP);
		if(time1 > time2) {
			System.out.println("Time campeão: Estudiantes");
			System.out.println("Votos para o Estudiantes: " + (time1 / totalP * 100) + "%");
			System.out.println("Votos para o Palmeiras: " + (time2 / totalP * 100) + "%");
		}else if(time1 < time2) {
			System.out.println("Time campeão: Palmeiras");
			System.out.println("Votos para o Estudiantes: " + (time1 / totalP * 100) + "%");
			System.out.println("Votos para o Palmeiras: " + (time2 / totalP * 100) + "%");
		}else {
			System.out.println("Time campeão: Empate");
			System.out.println("Votos para o Estudiantes: " + (time1 / totalP * 100) + "%");
			System.out.println("Votos para o Palmeiras: " + (time2 / totalP * 100) + "%");
		}
		System.out.println("Placar mais votado:");
		if(placar1 >= placar2 && placar1 >= placar3 && placar1 >= placar4 && placar1 > 0) {
			System.out.println("1x1(5x4 Penaltis): " + placar1 + " Votos");
		}else if(placar2 >= placar1 && placar2 >= placar3 && placar2 >= placar4 && placar2 > 0) {
			System.out.println("2x1: " + placar2 + " Votos");
		}else if(placar3 >= placar1 && placar3 >= placar2 && placar3 >= placar4 && placar3 > 0) {
			System.out.println("4x1: " + placar3 + " Votos");
		}else if(placar4 > 0){
			System.out.println("Outros placares: " + placar4 + " Votos");
		} else {
			System.out.println("Nenhum voto registrado para placares.");
		}
	}
				
}


