import java.util.Scanner;
import java.util.InputMismatchException;

public class exercicio07 {

    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);
        int fat = 1, num;

        try {
            System.out.print("Informe o Fatorial: ");
            num = ler.nextInt();

            if (num < 0) {
                System.out.print("Não existe fatorial de número negativo!");
                System.exit(0);
            }
            for (int i = 1; i <= num; i++) {
                fat *= i;
            }
            System.out.println("O fatorial de " + num + " é: " + fat);
        } catch (InputMismatchException erro) {
            System.out.println("Erro: Entrada inválida! Digite um número inteiro.");
        } finally {
            ler.close();
        }
    }
}
