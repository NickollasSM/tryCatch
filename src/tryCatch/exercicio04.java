package tryCatch;

import java.util.InputMismatchException;
import java.util.Scanner;

public class exercicio04 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double v1 = 0, v2 = 0, v3 = 0;

        try {
        System.out.println("informe um valor: ");
        v1 = ler.nextDouble();
        System.out.println("informe mais um valor: ");
        v2 = ler.nextDouble();
        System.out.println("informe um ultimo valor: ");
        v3 = ler.nextDouble();


            if (v1 == v2 && v1 == v3) {
                System.out.println("todos eles são iguais");
            } else if (v1 > v2 && v1 > v3) {
                System.out.println("o valor 1 é o maior");
            } else if (v2 > v1 && v2 > v3) {
                System.out.println("o valor 2 é o maior");
            } else {
                System.out.println("o valor 3 é o maior");
            }
        } catch (InputMismatchException erro) {
            System.out.println("Erro: você deve digitar números, não letras ou textos");
        }
    }
}