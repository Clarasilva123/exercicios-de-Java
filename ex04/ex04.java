package ex04;

import java.util.Scanner;

public class ex04 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o valor da compra: ");
        double valor = input.nextDouble();
        double valorFinal = valor;

        if (valor >= 100) {
            double desconto = valor * 0.10;
            valorFinal = valor - desconto;
        }

        System.out.println("Valor da compra e: " + valor);
        System.out.println("Valor final e: " + valorFinal);
    }
}