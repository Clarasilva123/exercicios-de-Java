import java.util.Scanner;

public class ex01 {
   
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
       
        double n1 = 7; 
        double n2 = 9;
        double n3= 6;
        double n4 =7;
        double media = (n1 + n2 + n3 + n4) / 4;
        
        if(media >=7){
            System.out.println("Aprovado");
        }
        
        else if (media <=5 ){
            System.out.println("Reprovado");
        }
        
        else{
            System.out.println("Recuperacao");
        }
                
        
}
}
   


