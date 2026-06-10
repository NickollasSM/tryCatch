package tryCatch;

import java.util.Scanner;

public class exercicio01 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int a, b;

        System.out.println("informe um valor: ");
        a = ler.nextInt();

        System.out.println("informe outro valor: ");
        b = ler.nextInt();

        System.out.println("Resultados");
        System.out.println("A soma " + (a + b));
        System.out.println("A diferença " + (a - b));
        System.out.println("O produto " + (a * b));
        try {
            System.out.println("A divisão inteira " + (a % b));
            System.out.println("A divisão exata " + ((double) a / b));
        } catch (ArithmeticException erro) {
            System.out.println("não é possível realizar as divisões, divisor 0 incopativel");
        }
    }
}
