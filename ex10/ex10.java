package ex10;

public class ex10 {
     public static void main(String[] args) {
        int ano = 2024;
        
        if ((ano % 4 == 0 && ano % 100 != 0)||(ano % 400 == 0)){
            System.out.println("Bissexto");
        }
        
        else{
            System.out.println("Nao e bissexto");
        }
    }
}
