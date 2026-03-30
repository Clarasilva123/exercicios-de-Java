package ex15;

public class ex15 {
     public static void main(String[] args) {
      double nota1 = 5.0;
      double nota2 = 5.0;
      double media = (nota1 + nota2) /2;
      
      if(media <= 4.9){
          System.out.println("Reprovado");
      }
      
      else if ( media <= 6.9){
          System.out.println("Recuperacao");
      }
      
      else {
          System.out.println("Aprovado");
      }
           
    }
}
