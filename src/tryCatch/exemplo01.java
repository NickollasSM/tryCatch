package tryCatch;

import java.util.Scanner;

public class exemplo01 {

    public static void main(String[] args) {
        int a, b, c;
        Scanner leia = new Scanner(System.in);
        a = 10;

        System.out.println("escreva um número: ");

        b = leia.nextInt();
        try {
            c = a / b;
            System.out.println("o valor de C equivale a " + c);
        } catch (ArithmeticException erro) {
            System.out.println("impossível dividir por 0");

            leia.close();
        }

    }

}