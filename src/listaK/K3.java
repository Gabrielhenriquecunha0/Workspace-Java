package listaK;

import java.util.Scanner;

public class K3 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		
		int resp = 1, sx, esc;
		double hEng = 0, masc = 0, fem = 0, totalMed = 0, mPsi = 0, mAdm = 0;
		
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
			
			System.out.println("Digite o código do curso que você pretende fazer:");
			System.out.println("[1]- Engênharia da Computação");
			System.out.println("[2]- Administração");
			System.out.println("[3]- Medicina");
			System.out.println("[4]- Psicologia");
			esc = leia.nextInt();
			
			if(esc > 4 || esc < 1) {
				System.out.println("Código inválido!!!\nInsira novamente:");
				System.out.println("[1]- Engênharia da Computação");
				System.out.println("[2]- Administração");
				System.out.println("[3]- Medicina");
				System.out.println("[4]- Psicologia");
				esc = leia.nextInt();
				if(esc > 4 || esc < 1	) {
					System.out.println("Código inválido!!!\nInterrompendo a pesquisa...");
					break;
				}
			}
			
			if(sx == 1) {
				masc++;
				if(esc == 1) {
					hEng++;
				}else if(esc == 3) {
					totalMed++;
				}
			}else {
				fem++;
				if(esc == 2) {
					mAdm++;
				}else if(esc == 3) {
					totalMed++;
				}else if(esc == 4) {
					mPsi++;
				}
				
			}
			
			System.out.println("Deseja continuar a pesquisa?");
			System.out.println("[1]Sim");
			System.out.println("[2]Não");
			resp = leia.nextInt();
		}while(resp == 1);
		
		if(masc > 0) {
			System.out.println("Percentual de homens que pretendem cursar Engenharia da Computação:" + (hEng / masc * 100) + "%");
		}else {
			System.out.println("Percentual de homens que pretendem cursar Engenharia da Computação: 0%");
		}
		if(fem > 0) {
			System.out.println("Percentual de mulheres que pretendem cursar Psicologia: " + (mPsi / fem * 100) + "%");
		}else {
			System.out.println("Percentual de mulheres que pretendem cursar Psicologia: 0%");
		}
		System.out.println("Total de pessoas que pretendem cursar Medicina: " + totalMed);
		System.out.println("Total de mulheres que pretendem cursar Administração: " + mAdm);
	}

}
