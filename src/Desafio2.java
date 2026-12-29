package churrasco;

import javax.swing.JOptionPane;

public class Desafio2 {

	public static void main(String[] args) {
		int i = 0, esc, quant = 0;
		int usado[] = new int[5], estoque[] = {4, 2, 2, 1, 5};
		String nome;
		String comida[] = {"Carne Bovina", "Tulipa", "Linguiça de Frango", "Farofa", "Refrigerante"};
		String nomes[] = new String[5], leva[] = new String[5];
		
		while(i < 7) {
			
			JOptionPane.showMessageDialog(null, "Bem Vindo ao Churrasco da galera!!!", "Super Xurras", JOptionPane.INFORMATION_MESSAGE);
			
			nome = JOptionPane.showInputDialog(null, "Digite o seu Nome:", "Super Xurras", JOptionPane.QUESTION_MESSAGE);
			System.out.println(nome);
			
			while(quant < 2) {
				esc = JOptionPane.showOptionDialog(null, "Escolha o que você vai levar.", "Super Xurras", 0, JOptionPane.QUESTION_MESSAGE, null, comida, comida[0]);
				System.out.println(comida[esc]);
				
				if(esc == -1) {
					JOptionPane.showMessageDialog(null, "Você precisa escolher alguma das opções!!", "Xurras da Galera", JOptionPane.WARNING_MESSAGE);
				}else if(estoque[esc] == 0) {
					JOptionPane.showInternalMessageDialog(null, "Este item já acabou!\nEscolha outro", "Xurras da Galera", JOptionPane.WARNING_MESSAGE);
				}else {
					estoque[esc]--;
					
					if(quant == 0) {
						leva[i] = comida[esc];
					}else {
						leva[i] = leva[i] + " e " + comida[esc];
					}
					quant++;
			}
			}
			nomes[i] = nome;
			i++;
		}
		
	}

}
