package listaJ;

import java.util.Scanner;

public class J9 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int resp, esc;
		double totalP, cc, dt, lt;
		
		totalP = 0;
		cc = 0;
		dt = 0;
		lt = 0;

		while(true){
			System.out.println("<--- PESQUISA DE CURSOS --->");

			System.out.println("Escolha algum desses cursos que você acha melhor:");
			System.out.println("[1]Ciências da Computação");
			System.out.println("[2]Direito");
			System.out.println("[3]Letras");
			esc = leia.nextInt();


			if(esc == 1){
				cc++;
			}else if(esc == 2){
				dt++;
			}else if(esc == 3){
				lt++;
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
		
		if(cc > dt){
			if(dt > lt){
				System.out.println("1º Ciência da Computação" + ((cc / totalP) * 100) + "%");
				System.out.println("2º Direito" + ((dt / totalP) * 100) + "%");
				System.out.println("3º Letras" + ((lt / totalP) * 100) + "%");
			}else {
				System.out.println("1º Ciência da Computação" + ((cc / totalP) * 100) + "%");
				System.out.println("2º Letras" + ((lt / totalP) * 100) + "%");
				System.out.println("3º Direito" + ((dt / totalP) * 100) + "%");
			}
		}else if(dt > cc){
			if(cc > lt){
				System.out.println("1º Direito" + ((dt / totalP) * 100) + "%");
				System.out.println("2º Ciência da Computação" + ((cc / totalP) * 100) + "%");
				System.out.println("3º Letras" + ((lt / totalP) * 100) + "%");
			}else{
				System.out.println("1º Direito" + ((dt / totalP) * 100) + "%");
				System.out.println("2º Letras" + ((lt / totalP) * 100) + "%");
				System.out.println("3º Ciência da Computação" + ((cc / totalP) * 100) + "%");
			}
		}else if(lt > cc){
			if(cc > dt){
				System.out.println("1º Letras" + ((lt / totalP) * 100) + "%");
				System.out.println("2º Ciência da Computação" + ((cc / totalP) * 100) + "%");
				System.out.println("3º Direito" + ((dt / totalP) * 100) + "%");
			}else{
				System.out.println("1º Letras" + ((lt / totalP) * 100) + "%");
				System.out.println("2º Direito" + ((dt / totalP) * 100) + "%");
				System.out.println("3º Ciência da Computação" + ((cc / totalP) * 100) + "%");
			
			}
		}else if(cc == dt){
			if(lt > cc){
				System.out.println("1º Letras" + ((lt / totalP) * 100) + "%");
				System.out.println("2º Ciência da Computação" + ((cc / totalP) * 100) + "%");
				System.out.println("2º Direito" + ((dt / totalP) * 100) + "%");	
			}else{
				System.out.println("1º Ciência da Computação" + ((cc / totalP) * 100) + "%");
				System.out.println("1º Direito" + ((dt / totalP) * 100) + "%");
				System.out.println("2º Letras" + ((lt / totalP) * 100) + "%");
			}
		}else if(cc == lt){
			if(dt > cc){
				System.out.println("1º Direito" + ((dt / totalP) * 100) + "%");
				System.out.println("2º Ciência da Computação" + ((cc / totalP) * 100) + "%");
				System.out.println("2º Letras" + ((lt / totalP) * 100) + "%");
			}else{
				System.out.println("1º Ciência da Computação" + ((cc / totalP) * 100) + "%");
				System.out.println("1º Letras" + ((lt / totalP) * 100) + "%");
				System.out.println("2º Direito" + ((dt / totalP) * 100) + "%");
			}
		}else if(lt == dt){
			if(cc > dt){
				System.out.println("1º Ciência da Computação" + ((cc / totalP) * 100) + "%");
				System.out.println("2º Direito" + ((dt / totalP) * 100) + "%");
				System.out.println("2º Letras" + ((lt / totalP) * 100) + "%");
			}else{
				System.out.println("1º Letras" + ((lt / totalP) * 100) + "%");
				System.out.println("1º Direito" + ((dt / totalP) * 100) + "%");
				System.out.println("2º Ciência da Computação" + ((cc / totalP) * 100) + "%");
			}
		}else{
			System.out.println("Empatou!!!");
		
			System.out.println("1º Ciência da Computação" + ((cc / totalP) * 100) + "%");
			System.out.println("1º Direito" + ((dt / totalP) * 100) + "%");
			System.out.println("1º Letras" + ((lt / totalP) * 100) + "%");
		}
		
	}

}
