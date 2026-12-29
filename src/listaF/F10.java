package listaF;

import java.util.Scanner;

public class F10{
    public static void main(String[] args){
        Scanner leia = new Scanner(System.in);
        double a, b, c, d ,e, maior, menor;
        System.out.println("Digite o 1° numero:");
        a = leia.nextDouble();
        System.out.println("Digite o 2° numero:");
        b = leia.nextDouble();
        System.out.println("Digite o 3° numero:");
        c = leia.nextDouble();
        System.out.println("Digite o 4° numero:");
        d = leia.nextDouble();
        System.out.println("Digite o 5° numero:");
        e = leia.nextDouble();
        
        maior = a;
        menor = a;
        
        if(b > maior){
            maior = b;
        }
        if(c > maior){
            maior = c;
        }
        if(d > maior){
            maior = d;
        }
        if(e > maior){
            maior = e;
        }
        
        if(b < menor){
            menor = b;
        }
        if(c < menor){
            menor = c;
        }
        if(d < menor){
            menor = d;
        }
        if(e < menor){
            menor = e;
        }
        
        System.out.println("Maior Número:" + maior);
        System.out.println("Menor Número" + menor);
    }
}
