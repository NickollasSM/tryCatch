package tryCatch;

import java.util.InputMismatchException;
import java.util.Scanner;

public class exercicio03 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double x;
        try {
            System.out.println("Digite sua nota: ");
            x = ler.nextDouble();

            if (x < 0 || x > 10) {
                throw new IllegalArgumentException("Nota invalida, digite um número com virgula entre 0 e 10");
            }

            if (x >= 6) {
                System.out.println("Parabéns! você passou!");

            } else if (x < 6 && x >= 4) {
                System.out.println("Você fará um exame de recuperação");
            } else {
                System.out.println("Você está reprovado");
            }
        } catch (InputMismatchException e) {
            System.out.println("Erro: Você deve digitar um número válido (use vírgula ao invés do ponto)");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Ocorreu um erro inesperado.");
        }
    }
}
