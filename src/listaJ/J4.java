package listaJ;

import java.util.Scanner;

public class J4 {
	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int cod, perg;
		double totalP, engH, medM, admH, med, psiM;
		String sexo;
		
		totalP = 0;
		engH = 0;
		psiM = 0;
		medM = 0;
		admH = 0;
		med = 0;
		
		while(true) {
			System.out.println("Digite o seu sexo: ");
			System.out.println("Masculino = m; Feminino = f");
			sexo = leia.next();
			
			
			System.out.println("Digite o codigo do curso que deseja fazer:");
			System.out.println("[1]Engenharia da Computação.");
			System.out.println("[2]Administração.");
			System.out.println("[3]Medicina.");
			System.out.println("[4]Psicologia.");
			cod = leia.nextInt();
			
			if(sexo.equals("m") && cod == 1) {
				engH++;
			}
			if(sexo.equals("f") && cod == 3) {
				medM++;
			}
			if(sexo.equals("m") && cod == 2) {
				admH++;
			}
			if(sexo.equals("f") && cod == 4) {
				psiM++;
			}
			if(cod == 3) {
				med++;
			}
			
			totalP++;
			
			System.out.println("\nVocê deseja continuar com a pesquisa?");
			System.out.println("[1]Sim");
			System.out.println("[2]Não");
			perg = leia.nextInt();
			
			if (perg == 2) {
				break;
			}
		}
		
		System.out.println("Total de homens que desejam cursar Engenharia da Computação: " + engH);
		System.out.println("Total de mulheres que desejam cursar Psicologia: " + psiM);
		System.out.println("Percentual de pessoas que pretendem cursar Medicina: " + (med / totalP) * 100 + "%");
		System.out.println("Percentual de homens que pretendem cursar Administação: " + (admH / totalP) * 100 + "%");
		System.out.println("Percentual de mulheres que pretendem cursar Medicina: " + (medM / totalP) * 100 + "%");
				
		
	}
}
