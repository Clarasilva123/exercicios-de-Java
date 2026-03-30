package ex13;

public class ex13 {
     public static void main(String[] args) {
       
    double distancia = 20;
    double preco;
    
    
    if(distancia <= 200){
        preco = distancia * 0.50;
          
    }
    
    else {
        preco = distancia * 0.45;
    }
    
        System.out.println("Preco e de "+ preco);
    }
}

