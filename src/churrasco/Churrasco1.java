package churrasco;

import javax.swing.JOptionPane;

public class Churrasco1 {

	public static void main(String[] args) {
			String nome, resumo = "";
		    int i = 0, escolha;
		    String comida[] = {"1kg Carne Bovina", "1kg Tulipa", "1kg Linguiça de Frango", "1kg Farofa", "2L Refrigerante"};
		    String nomes[] = new String[5], leva[] = new String[5];
		    
		    int usada[] = new int[5];

		    JOptionPane.showMessageDialog(null, "Bem vindo ao Xurras\nEscolha o que você vai levar", "Xurras da Galera", JOptionPane.INFORMATION_MESSAGE);

		    while(i < 5){
		        nome = JOptionPane.showInputDialog(null, "Digite o seu nome:", "Xurras da Galera", JOptionPane.QUESTION_MESSAGE);
		        System.out.println(nome);


		        escolha = JOptionPane.showOptionDialog(null, "Escolha o que você irá levar", "Xurras da Galera", 0, JOptionPane.QUESTION_MESSAGE, null, comida, comida[0]);
		        System.out.println(escolha);

		        if(escolha == -1){
		            JOptionPane.showMessageDialog(null, "Você precisa escolher alguma das opções!!", "Xurras da Galera", JOptionPane.WARNING_MESSAGE);
		        }else if(usada[escolha] == 1){
		            JOptionPane.showMessageDialog(null, "Essa opção já foi escolhida!!!", "Xurras da Galera", JOptionPane.WARNING_MESSAGE);
		        }else{
		            usada[escolha] = 1;
		            nomes[i] = nome;
		            leva[i] = comida[escolha];
		            i++;
		        }
		    }

		    for(i = 0; i < 5; i++){
		    	resumo += nomes[i] + " - " + leva[i] + "\n";
		        System.out.println(nomes[i] + " Vai levar " + leva[i]);
		    }
		    JOptionPane.showMessageDialog(null, resumo, "Xurras da Galera", JOptionPane.INFORMATION_MESSAGE);

	}

}




