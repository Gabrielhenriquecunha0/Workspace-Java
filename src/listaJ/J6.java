package listaJ;

import java.util.Scanner;

public class J6 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
        int perg, esc, sx, idade;

        double totalP = 0.0, totalM = 0.0, totalF = 0.0;
        double totalN = 0.0, totalS = 0.0, totalL = 0.0, totalO = 0.0, totalC = 0.0;

        double totalMN = 0.0, totalMS = 0.0, totalML = 0.0, totalMO = 0.0, totalMC = 0.0;
        double totalFN = 0.0, totalFS = 0.0, totalFL = 0.0, totalFO = 0.0, totalFC = 0.0;

        double m18MenosL = 0.0, f18MaisS = 0.0;

        while(true){
            System.out.println("<--- CENSO SÃO PAULO --->");
            
            System.out.println("Informe sua idade:");
            idade = leia.nextInt();
            if(idade < 0) {
            	System.out.println("Idade inválida!!!");
            	System.out.println("Informe sua idade novamente:");
                idade = leia.nextInt();
                if(idade < 0) {
                	System.out.println("Idade inválida!!!\nInterrompendo a pesquisa...");
                	break;
                }
            }

            System.out.println("Informe seu gênero");
            System.out.println("[1] Masculono");
            System.out.println("[2] Feminino");
            sx = leia.nextInt();

            System.out.println("Informe a região onde você reside:");
            System.out.println("[1] Norte");
            System.out.println("[2] Sul");
            System.out.println("[3] Leste");
            System.out.println("[4] Oeste");
            System.out.println("[5] Centro");
            System.out.println("[0] Não sei - Ver mapa de São Paulo");
            esc = leia.nextInt();

            if(esc == 0){
                System.out.println("---------------------------------------");
                System.out.println("------------ MAPA SÃO PAULO ------------");
                System.out.println("----------------------------------------");
                System.out.println("            ===     ====                ");
                System.out.println("          ==    ===      ===            ");
                System.out.println("       ===       (N)        =           ");
                System.out.println("     ==   (O)                ====   =   ");
                System.out.println("    =====        (C)        (L)   ==    ");
                System.out.println("        ==           ========           ");
                System.out.println("           ====   (S)===                ");
                System.out.println("                =======                 ");
                System.out.println("----------------------------------------\n");

                System.out.println("Informe a região onde você reside:");
                System.out.println("[1] Norte");
                System.out.println("[2] Sul");
                System.out.println("[3] Leste");
                System.out.println("[4] Oeste");
                System.out.println("[5] Centro");
                esc = leia.nextInt();
            }


            if(idade < 0){
                System.out.println("Idade inválida!!!\nInterrompendo pesquisa...");
                break;
            }else if(idade >= 18){
                if(sx == 1){
                    totalM++;
                    if(esc == 1){
                        totalN++;
                        totalMN++;
                    }else if(esc == 2){
                        totalS++;
                        totalMS++;
                    }else if(esc == 3){
                        totalL++;
                        totalML++;
                    }else if(esc == 4){
                        totalO++;
                        totalMO++;
                    }else if(esc == 5){
                        totalC++;
                        totalMC++;
                    }else{
                        System.out.println("Região inválida!\nInterrompendo pesquisa...");
                        break;
                    }

                }else if(sx == 2){
                    totalF++;
                    if(esc == 1){
                        totalN++;
                        totalFN++;
                    }else if(esc == 2){
                        totalS++;
                        totalFS++;
                        f18MaisS++;
                    }else if(esc == 3){
                        totalL++;
                        totalFL++;
                    }else if(esc == 4){
                        totalO++;
                        totalFO++;
                    }else if(esc == 5){
                        totalC++;
                        totalFC++;
                    }else{
                        System.out.println("Região inválida!\nInterrompendo pesquisa...");
                    }
                }else{
                    System.out.println("Gênero inválido!!!\nInterrompendo pesquisa...");
                    break;
                }
            }else if(idade < 18){
                if(sx == 1){
                    totalM++;
                    if(esc == 1){
                        totalN++;
                        totalMN++;
                    }else if(esc == 2){
                        totalS++;
                        totalMS++;
                    }else if(esc == 3){
                        totalL++;
                        totalML++;
                        m18MenosL++;
                    }else if(esc == 4){
                        totalO++;
                        totalMO++;
                    }else if(esc == 5){
                        totalC++;
                        totalMC++;
                    }else{
                        System.out.println("Região inválida!\nInterrompendo pesquisa...");
                        break;
                    }

                }else if(sx == 2){
                    totalF++;
                    if(esc == 1){
                        totalN++;
                        totalFN++;
                    }else if(esc == 2){
                        totalS++;
                        totalFS++;
                    }else if(esc == 3){
                        totalL++;
                        totalFL++;
                    }else if(esc == 4){
                        totalO++;
                        totalFO++;
                    }else if(esc == 5){
                        totalC++;
                        totalFC++;
                    }else{
                        System.out.println("Região inválida!\nInterrompendo pesquisa...");
                    }
                }else{
                    System.out.println("Gênero inválido!!!\nInterrompendo pesquisa...");
                    break;
                }
            }

            System.out.println("==========================");

            totalP++;

            System.out.println("Deseja continuar a pesquisa??");
            System.out.println("[1]Sim");
            System.out.println("[2]Não");
            perg = leia.nextInt();

            if(perg == 2){
                System.out.println("Pesquisa encerrada...");
                break;
            }else if(perg > 2 || perg < 1){
                System.out.println("Código inválidoo!!!\nEncerrando pesquisa...");
                break;
            }
        }


        System.out.println("<--- RESULTADO FINAL DA PESQUISA --->");

        System.out.println("\nTotal de pessoas que residem em São Paulo: " + totalP);

        System.out.println("\nZona Norte:");
        System.out.println("Total:");
        System.out.println("Homens: " + totalMN);
        System.out.println("Mulheres: " + totalFN);
        
        System.out.println("\nPercentual:");
        if(totalN > 0){ 
            System.out.println("Homens: " + (totalMN / totalN * 100) + "%");
            System.out.println("Mulheres: " + (totalFN / totalN * 100) + "%");
        }else{
            System.out.println("Homens: 0%");
            System.out.println("Mulheres: 0%");    
        }
        System.out.println("------//----------------//---------------//------------//-");
        System.out.println("\nZona Sul:");
        System.out.println("Total:");
        System.out.println("Homens: " + totalMS);
        System.out.println("Mulheres: " + totalFS);

        System.out.println("\nPercentual:");
        if(totalS > 0){
            System.out.println("Homens: " + (totalMS / totalS * 100) + "%");
            System.out.println("Mulheres: " + (totalFS / totalS * 100) + "%");
        }else{
            System.out.println("Homens: 0%");
            System.out.println("Mulheres: 0%");
        }
        System.out.println("------//----------------//---------------//------------//-");
        System.out.println("\nZona Leste:");
        System.out.println("Total:");
        System.out.println("Homens: " + totalML);
        System.out.println("Mulheres: " + totalFL);

        System.out.println("\nPercentual:");
        if(totalL > 0){
            System.out.println("Homens: " + (totalML / totalL * 100) + "%");
            System.out.println("Mulheres: " + (totalFL / totalL * 100) + "%");
        }else{
            System.out.println("Homens: 0%");
            System.out.println("Mulheres: 0%");
        }
        System.out.println("------//----------------//---------------//------------//-");
        System.out.println("\nZona Oeste:");
        System.out.println("Total:");
        System.out.println("Homens: " + totalMO);
        System.out.println("Mulheres: " + totalFO);

        System.out.println("\nPercentual:");
        if(totalO > 0){
            System.out.println("Homens: " + (totalMO / totalO * 100) + "%");
            System.out.println("Mulheres: " + (totalFO / totalO * 100) + "%");
        }else{
            System.out.println("Homens: 0%");
            System.out.println("Mulheres: 0%");
        }
        System.out.println("------//----------------//---------------//------------//-");
        System.out.println("\nZona Centro:");
        System.out.println("Total:");
        System.out.println("Homens: " + totalMC);
        System.out.println("Mulheres: " + totalFC);

        System.out.println("\nPercentual:");
        if(totalC > 0){
            System.out.println("Homens: " + (totalMC / totalC * 100) + "%");
            System.out.println("Mulheres: " + (totalFC / totalC * 100) + "%");
        }else{
            System.out.println("Homens: 0%");
            System.out.println("Mulheres: 0%");
        }

        System.out.println("\nTotal de homens menores de idade que residem na Zona Leste: " + m18MenosL);
        if(totalFS > 0) {
        	System.out.println("\nPercentual de mulheres maiores de idade que residem na Zona Sul: " + (f18MaisS / totalFS * 100) + "%");
        }else {
        	System.out.println("\nPercentual de mulheres maiores de idade que residem na Zona Sul: 0%");
        }
        System.out.println("=======================================================================");

	}

}