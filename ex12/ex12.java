package ex12;

public class ex12 {
    public static void main(String[] args) {
       String nome = "ana";
       double valor = 190.00;
       char sexo = 'M';
       
       
       if (sexo == 'F'){
           
           valor = valor - (valor * 0.13);
           
           System.out.println("a compra ficou com valor de "+ valor);
       }
       
       else{
           valor = valor - (valor * 0.05);
           
           System.out.println("A compra para voce ficou "+ valor );
           
       
    }
    }
}
