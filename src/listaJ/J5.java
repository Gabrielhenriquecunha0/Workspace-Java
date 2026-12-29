package listaJ;

import java.util.Scanner;

public class J5 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int resp, perg, sx, hN, mS, s, n;
		
		hN = 0;
		mS = 0;
		s = 0;
		n = 0;
		
		while(true) {
			System.out.println("<---PESQUISA PRODUTO--->\n");
			System.out.println("Informe o seu genêro:");
			System.out.println("[1]Masculino");
			System.out.println("[2]Feminino");
			sx = leia.nextInt();
			
			System.out.println("");
			
			System.out.println("Você gostou do produto apresentado?");
			System.out.println("[1]Sim");
			System.out.println("[2]Não");
			perg = leia.nextInt();
			
			if(perg == 1) {
				s++;
				if(sx == 2) {
					mS++;
				}
			}else if(perg == 2){
				n++;
				if(sx == 2) {
					hN++;
				}
			}
			
			System.out.println("Deseja continuar com a pesquisa?");
			System.out.println("[1]Sim");
			System.out.println("[2]Não");
			resp = leia.nextInt();
			
			if(resp == 2) {
				break;
			}else if(resp > 2 || resp < 1) {
				System.out.println("Digito inválido!!!\nInterrompendo pesquisa...");
				hN = 0;
				mS = 0;
				s = 0;
				n = 0;
				break;
			}
		}
		System.out.println("Numero de pessoas que responderam Sim: " + s);
		System.out.println("Numero de pessoas que responderam Não " + n);
		System.out.println("Numero de mulheres que responderam Sim " + mS);
		System.out.println("Numero de homens que responderam Sim " + hN);
		
		
	}

}
