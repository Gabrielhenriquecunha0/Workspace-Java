package listaK;

import java.util.Scanner;

public class K2 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int resp = 1, esc, sx;
		double totalP = 0.0, fem = 0.0, masc = 0.0, sim = 0.0, nao = 0.0;
		double femN = 0.0, mascS = 0.0;
		
		do{
			System.out.println("Insira o seu gênero:");
			System.out.println("[1]Masculino");
			System.out.println("[2]Feminino");
			sx = leia.nextInt();
			if(sx > 2 || sx < 1	) {
				System.out.println("Gênero inválido!!!\nInsira novamente:");
				System.out.println("[1]Masculino");
				System.out.println("[2]Feminino");
				sx = leia.nextInt();
				if(sx > 2 || sx < 1	) {
					System.out.println("Gênero inválido!!!\nInterrompendo a pesquisa...");
					break;
				}
			}
			
			System.out.println("Você gostou do novo produto lançado?");
			System.out.println("[1]Sim");
			System.out.println("[2]Não");
			esc = leia.nextInt();
			
			if(esc > 2 || esc < 1	) {
				System.out.println("Escolha inválida!!!\nInsira novamente:");
				System.out.println("[1]Sim");
				System.out.println("[2]Não");
				esc = leia.nextInt();
				if(esc > 2 || esc < 1	) {
					System.out.println("Escolha inválida!!!\nInterrompendo a pesquisa...");
					break;
				}
			}
			
			if(sx == 1) {
				masc++;
				if(esc == 1) {
					sim++;
					mascS++;
				}else {
					nao++;
				}
			}else {
				fem++;
				if(esc == 1) {
					sim++;
				}else {
					nao++;
					femN++;
				}
			}
			
			totalP++;
			
			System.out.println("Deseja continuar a pesquisa:");
			System.out.println("[1]Sim");
			System.out.println("[2]Não");
			resp = leia.nextInt();
			System.out.println("<=====================================>");
		}while(resp == 1);
		
		System.out.println("<--- RESULTADO --->");
		
		System.out.println("Total de pessoas que responderam Sim: " + sim);
		System.out.println("Total de pessoas entrevistadas: " + totalP);
		System.out.println("Percentual de mulheres que responderam Não: " + (femN / fem * 100) + "%");
		System.out.println("Percentual de homens que responderam Sim: " + (mascS / masc * 100) + "%");
	}

}
