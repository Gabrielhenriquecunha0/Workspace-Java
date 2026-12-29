package listaJ;

import java.util.Scanner;

public class J8 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int resp, esc;
		double cand1 = 0, cand2 = 0, total = 0;
		while(true) {
			System.out.println("<---Eleição Para Gerência--->");
			System.out.println("Escolha o candidato que você deseja eleger:");
			System.out.println("[22] Fujiro NaKombi");
			System.out.println("[13] Takaro Né");
			esc = leia.nextInt();
			
			if(esc == 22) {
				cand1++;
			}else if(esc == 13) {
				cand2++;
			}else {
				System.out.println("Voto nulo!!!");
			}
			
			total++;
			
			System.out.println("Deseja continuar a pesquisa?");
			System.out.println("[1]Sim");
			System.out.println("[2]Não");
			resp = leia.nextInt();
			if(resp == 2) {
				break;
			}else if(resp > 2 || resp < 1) {
				System.out.println("Digito inválido!!!\nInterrompendo pesquisa...");
				break;
			}
			
		}
		System.out.println("<---APURAÇÃO DOS VOTOS--->");
			System.out.println("Votos do candidato Fujiro NaKombi: " + cand1);
			System.out.println("Percentual de votos ganhos:" + (cand1 / total * 100) + "%\n");
			System.out.println("Votos do candidato Takaro Né: " + cand2);
			System.out.println("Percentual de votos ganhos:" + (cand2 / total * 100) + "%\n");
			
			if(cand1 > cand2) {
				System.out.println("O novo Gerente da empresa é o Fujiro NaKombi");
			}else if(cand2 > cand1) {
				System.out.println("O novo Gerente da empresa é o Takaro Né");
			}else if(cand1 == cand2) {
				System.out.println("Empate!!!\nVoto de desempate:");
				System.out.println("[22] Fujiro NaKombi");
				System.out.println("[13] Takaro Né");
				esc = leia.nextInt();
				if(esc == 22) {
					System.out.println("O novo Gerente da empresa é o Fujiro NaKombi");
				}else if(esc == 13) {
					System.out.println("O novo Gerente da empresa é o Takaro Né");
				}
				
			}
	}

}
