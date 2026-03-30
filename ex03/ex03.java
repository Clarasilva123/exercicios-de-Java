package ex03;

import java.util.Scanner;


public class ex03 {

    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
       
        System.out.println("Digite o primeiro numero: ");
        int n1 = input.nextInt();
        
        System.out.println("Digite o segundo numero: ");
        int n2 = input.nextInt();
        
        System.out.println("Digite o terceiro numero: ");
        int n3 = input.nextInt();
        
        if (n1 > n2 && n1 > n3){
            System.out.println("numero maior "+n1);
        }
        else if (n2 > n1 && n2 > n3){
            System.out.println("Numero maior "+ n2);
        }
        
        else {
            System.out.println("Numero maior "+ n3);
        }
        
    }
}