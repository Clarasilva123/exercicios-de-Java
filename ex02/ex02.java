package ex02;

import java.util.Scanner;


public class ex02 {

    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite sua nota: ");
        
       double n1 = input.nextDouble();
       
        if ( n1 >=7 ) {
            System.out.println("Aprovado");
        }
        
        else if (n1 >= 5 && n1 <7){
        System.out.println("Recuperação");
        }
    
        else {
            System.out.println("Reprovado");
        }
    
    
    
       
    }
}
   