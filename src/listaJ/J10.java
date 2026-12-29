package listaJ;

import java.util.Scanner;

public class J10{
    public static void main(String[] args){
        Scanner leia = new Scanner(System.in);
        int resp, esc;
		double totalP, corsa, palio, gol;
		
		totalP = 0;
		corsa = 0;
		palio = 0;
		gol = 0;

		while(true){
			System.out.println("<--- VOTAÇÃO CARRO --->");

			System.out.println("Escolha algum desses carros que você acha melhor:");
			System.out.println("[1]Corsa");
			System.out.println("[2]Palio");
			System.out.println("[3]Gol");
			esc = leia.nextInt();


			if(esc == 1){
				corsa++;
			}else if(esc == 2){
				palio++;
			}else if(esc == 3){
				gol++;
			}

			totalP++;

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
		
		if(corsa > palio){
			if(palio > gol){
				System.out.println("1º Corsa" + ((corsa / totalP) * 100) + "%");
				System.out.println("2º Palio" + ((palio / totalP) * 100) + "%");
				System.out.println("3º Gol" + ((gol / totalP) * 100) + "%");
			}else {
				System.out.println("1º Corsa" + ((corsa / totalP) * 100) + "%");
				System.out.println("2º Gol" + ((gol / totalP) * 100) + "%");
				System.out.println("3º Palio" + ((palio / totalP) * 100) + "%");
			}
		}else if(palio > corsa){
			if(corsa > gol){
				System.out.println("1º Palio" + ((palio / totalP) * 100) + "%");
				System.out.println("2º Corsa" + ((corsa / totalP) * 100) + "%");
				System.out.println("3º Gol" + ((gol / totalP) * 100) + "%");
			}else{
				System.out.println("1º Palio" + ((palio / totalP) * 100) + "%");
				System.out.println("2º Gol" + ((gol / totalP) * 100) + "%");
				System.out.println("3º Corsa" + ((corsa / totalP) * 100) + "%");
			}
		}else if(gol > corsa){
			if(corsa > palio){
				System.out.println("1º Gol" + ((gol / totalP) * 100) + "%");
				System.out.println("2º Corsa" + ((corsa / totalP) * 100) + "%");
				System.out.println("3º Palio" + ((palio / totalP) * 100) + "%");
			}else{
				System.out.println("1º Gol" + ((gol / totalP) * 100) + "%");
				System.out.println("2º Palio" + ((palio / totalP) * 100) + "%");
				System.out.println("3º Corsa" + ((corsa / totalP) * 100) + "%");
			
			}
		}else if(corsa == palio){
			if(gol > corsa){
				System.out.println("1º Gol" + ((gol / totalP) * 100) + "%");
				System.out.println("2º Corsa" + ((corsa / totalP) * 100) + "%");
				System.out.println("2º Palio" + ((palio / totalP) * 100) + "%");	
			}else{
				System.out.println("1º Corsa" + ((corsa / totalP) * 100) + "%");
				System.out.println("1º Palio" + ((palio / totalP) * 100) + "%");
				System.out.println("2º Gol" + ((gol / totalP) * 100) + "%");
			}
		}else if(corsa == gol){
			if(palio > corsa){
				System.out.println("1º Palio" + ((palio / totalP) * 100) + "%");
				System.out.println("2º Corsa" + ((corsa / totalP) * 100) + "%");
				System.out.println("2º Gol" + ((gol / totalP) * 100) + "%");
			}else{
				System.out.println("1º Corsa" + ((corsa / totalP) * 100) + "%");
				System.out.println("1º Gol" + ((gol / totalP) * 100) + "%");
				System.out.println("2º Palio" + ((palio / totalP) * 100) + "%");
			}
		}else if(gol == palio){
			if(corsa > palio){
				System.out.println("1º Corsa" + ((corsa / totalP) * 100) + "%");
				System.out.println("2º Palio" + ((palio / totalP) * 100) + "%");
				System.out.println("2º Gol" + ((gol / totalP) * 100) + "%");
			}else{
				System.out.println("1º Gol" + ((gol / totalP) * 100) + "%");
				System.out.println("1º Palio" + ((palio / totalP) * 100) + "%");
				System.out.println("2º Corsa" + ((corsa / totalP) * 100) + "%");
			}
		}else{
			System.out.println("Empatou!!!");
		
			System.out.println("1º Corsa" + ((corsa / totalP) * 100) + "%");
			System.out.println("1º Palio" + ((palio / totalP) * 100) + "%");
			System.out.println("1º Gol" + ((gol / totalP) * 100) + "%");
		}
    }
}