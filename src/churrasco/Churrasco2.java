package churrasco;

import javax.swing.JOptionPane;

public class Churrasco2 {

	public static void main(String[] args) {
		int i = 0, esc, quant = 0;
		int estoque[] = {4, 2, 2, 1, 5};
		String nome, resumo = "";
		
		String nomes[] = new String[7], leva[] = new String[7];
		
		JOptionPane.showMessageDialog(null, "Bem Vindo ao Churrasco da galera!!!", "Super Xurras", JOptionPane.INFORMATION_MESSAGE);
		
		while(i < 7) {
			
			nome = JOptionPane.showInputDialog(null, "Digite o seu Nome:", "Super Xurras", JOptionPane.QUESTION_MESSAGE);
			System.out.println(nome);
			
			while(quant < 2) {
				String comida[] = {"500g Carne Bovina (" + estoque[0] + ")",
				"500g Tulipa (" + estoque[1] + ")",
				"500g Linguiça de Frango (" + estoque[2] + ")",
				"1Kg Farofa (" + estoque[3] + ")",
				"1L Refrigerante (" +  + estoque[4] + ")"
				};
				
				
				esc = JOptionPane.showOptionDialog(null, "Escolha o que você vai levar.", "Super Xurras", 0, JOptionPane.QUESTION_MESSAGE, null, comida, comida[0]);
				
				
				if(esc == -1) {
					JOptionPane.showMessageDialog(null, "Você precisa escolher alguma das opções!!", "Xurras da Galera", JOptionPane.WARNING_MESSAGE);
				}else if(estoque[esc] == 0) {
					JOptionPane.showInternalMessageDialog(null, "Este item já acabou!\nEscolha outro", "Xurras da Galera", JOptionPane.WARNING_MESSAGE);
				}else {
					estoque[esc] = estoque[esc] - 1;
					System.out.println(comida[esc]);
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
			quant = 0;
			
			
		}
		
		for(i = 0; i < 7; i++){
			resumo += nomes[i] + " - " + leva[i] + "\n";
		}
		JOptionPane.showMessageDialog(null, resumo + "\n", "Xurras da Galera", JOptionPane.INFORMATION_MESSAGE);
		
	}
	
}
