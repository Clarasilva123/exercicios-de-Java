package ex3;

import java.util.Scanner;

public class ex3 {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int n1 = 8;
        int n2 =4;
        int n3=17;
        
        if(n1 > n2 && n1> n3){
            System.out.println("Numero maior e "+n1);
        }
        
        else if (n2 > n1 && n2 > n3){
            System.out.println("Numero maior e "+n2);
        }
        
        else {
            System.out.println("Numero maior e "+n3);
        }
       
    }
}

