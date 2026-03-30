package ex05;

import java.util.Scanner;


public class ex05 {

    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
       
        System.out.println("Digite sua idade");
        int idade = input.nextInt();
        
        if (idade <16){
            System.out.println("Voce nao vota");
        }
        
        else if (idade >= 16 && idade <= 17){
            System.out.println("Voto opcional");
        }
        
        else if (idade >=18 && idade <= 69){
            System.out.println("Voto e obrigatorio");
        }
        else {
            System.out.println("Voto opcional");
            
         }
    }
} 


