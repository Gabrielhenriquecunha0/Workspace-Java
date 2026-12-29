package listaK;

import java.util.Scanner;

public class K4 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int resp = 1, sx, esc;
		double totalM = 0, totalF = 0;
		double femS = 0, mascN = 0, femN = 0, mascS = 0;
		double sim = 0, nao = 0;
		
		do {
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
			
			System.out.println("Você gostou do produto apresentado?");
			System.out.println("[1]- Sim");
			System.out.println("[2]- Não");
			esc = leia.nextInt();
			
			if(esc > 4 || esc < 1) {
				System.out.println("Escolha inválida!!!\nInsira novamente:");
				System.out.println("[1]- Sim");
				System.out.println("[2]- Não");
				esc = leia.nextInt();
				if(esc > 4 || esc < 1	) {
					System.out.println("Escolha inválida!!!\nInterrompendo a pesquisa...");
					break;
				}
			}
			
			if(sx == 1) {
				totalM++;
				if(esc == 1) {
					mascS++;
					sim++;
				}else {
					mascN++;
					nao++;
				}
			}else {
				totalF++;
				if(esc == 1) {
					femS++;
					sim++;
				}else {
					femN++;
					nao++;
				}
			}
			
			System.out.println("Deseja continuar a pesquisa?");
			System.out.println("[1]- Sim");
			System.out.println("[2]- Não");
			resp = leia.nextInt();
		}while(resp == 1);
		
		System.out.println("<--- RESULTADO --->\n");
		
		System.out.println("Número de mulheres que responderam Sim: " + femS);
		System.out.println("Número de homens que responderam Não:" + mascN);
		if(totalF > 0) {
			System.out.println("Porcentagem de  mulheres que responderam Não: " + (femN / totalF * 100) + "%");
		}else {
			System.out.println("Porcentagem de  mulheres que responderam Não: 0%");
		}
		if(totalM > 0) {
			System.out.println("Porcentagem de  homens que responderam Sim: " + (mascS / totalM * 100) + "%");
		}else {
			System.out.println("Porcentagem de  homens que responderam Sim: 0%");
		}
		
	}

}
