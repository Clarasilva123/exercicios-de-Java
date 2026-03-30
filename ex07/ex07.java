package ex07;

public class ex07 {
    
     public static void main(String[] args) {
     int velocidade = 100;
     int multa = (velocidade - 80) * 5;
     
     
     if (velocidade > 80 ){
         
         System.out.println("Multado, valor "+multa);
     }
     
     else {
         System.out.println("Dentro do limite.");
     }
     
    }
    } 

