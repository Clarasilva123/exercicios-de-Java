package ex11;

public class ex11 {
    public static void main(String[] args) {

        int anoNascimento = 2003;
        int idade = 2026 - anoNascimento;

        if (idade < 18) {
            System.out.println("Falta " + (18 - idade) + " anos para se alistar");
        } 
        else if (idade > 18) {
            System.out.println("Passaram " + (idade - 18) + " anos do alistamento");
        } 
        else {
            System.out.println("Hora de se alistar");
        }
    }
}