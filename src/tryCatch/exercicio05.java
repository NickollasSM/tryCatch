package tryCatch;

import java.util.Scanner;

public class exercicio05 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int qtdeAcerto, totalAlunos = 0, somaAcertos = 0;
        String resp;
        String continua = "S";

        try {
            while (continua.equalsIgnoreCase("S")) {
                System.out.println("Informe o gabarito");
                qtdeAcerto = 0;

                // --- QUESTÃO 1 ---
                System.out.println("informe a questão 1: ");
                resp = ler.next().toUpperCase(); // Converte para maiúsculo para facilitar

                // Validação: Se tiver mais de 1 letra OU não for A, B ou C, dispara o erro
                if (resp.length() != 1 || !resp.matches("[A-C]")) {
                    throw new IllegalArgumentException("Alternativa inválida! Digite apenas uma letra de A até C.");
                }
                if (resp.equals("A")) {
                    qtdeAcerto++;
                }

                // --- QUESTÃO 2 ---
                System.out.println("informe a questão 2: ");
                resp = ler.next().toUpperCase();
                if (resp.length() != 1 || !resp.matches("[A-C]")) {
                    throw new IllegalArgumentException("Alternativa inválida! Digite apenas uma letra de A até C.");
                }
                if (resp.equals("B")) {
                    qtdeAcerto++;
                }

                // --- QUESTÃO 3 ---
                System.out.println("informe a questão 3: ");
                resp = ler.next().toUpperCase();
                if (resp.length() != 1 || !resp.matches("[A-C]")) {
                    throw new IllegalArgumentException("Alternativa inválida! Digite apenas uma letra de A até C.");
                }
                if (resp.equals("C")) {
                    qtdeAcerto++;
                }

                somaAcertos = somaAcertos + qtdeAcerto;
                totalAlunos += 1;

                System.out.println("Você quer prosseguir? S para Sim / N para Não: ");
                continua = ler.next();
            }
        } catch (IllegalArgumentException erro) {
            // Captura o erro personalizado que criamos acima
            System.out.println("Erro detectado: " + erro.getMessage());
        } catch (Exception erro) {
            System.out.println("Ocorreu um erro inesperado.");
        }

        System.out.println("\nAcertos totais: " + somaAcertos);
        System.out.println("O total de alunos é: " + totalAlunos);
        ler.close();
    }
}
