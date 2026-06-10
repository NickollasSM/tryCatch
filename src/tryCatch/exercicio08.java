import java.util.Scanner;
import java.util.InputMismatchException;

public class exercicio08 {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        int a[] = new int[2];
        int b[] = new int[2];
        int c[] = new int[4];

        try {
            //ler vetor 1
            for (int i = 0; i < 2; i++) {
                System.out.println("Informe o " + i + "º valor..: ");
                a[i] = ler.nextInt();
            }
            //ler vetor 2
            for (int i = 0; i < 2; i++) {
                System.out.println("Informe o " + i + "º valor..: ");
                b[i] = ler.nextInt();
            }
            //juntar vetores
            for (int i = 0; i < 2; i++) {
                c[i] = a[i];
                c[i + 2] = b[i];
            }
            for (int i = 0; i < 4; i++) {
                System.out.println("Informe o " + i + "º valor..: " + c[i]); // Mantido o texto original do seu print
            }
        } catch (InputMismatchException erro) {
            System.out.println("Erro: Você deve digitar apenas números inteiros válidos!");
        } finally {
            ler.close();
        }
    }
}
