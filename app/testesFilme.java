package app;

import java.util.Scanner;
import modelos.Filme;
import util.ValidacoesFilme;

public class testesFilme {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Exemplo de filme inicial
        Filme filme = new Filme("Interestelar", "Christopher Nolan", 169);
        int opcao;

        do {
            imprimirMenu();
            opcao = recebeOp(scanner);

            switch (opcao) {
                case 1:
                    System.out.println(filme.toString());
                    break;
                case 2:
                    alterarTitulo(filme, scanner);
                    break;
                case 3:
                    alterarDiretor(filme, scanner);
                    break;
                case 4:
                    alterarDuracao(filme, scanner);
                    break;
                case 0:
                    System.out.println("Programa finalizado!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }

    public static void imprimirMenu() {
        System.out.println("\n=== Menu de Acesso ao Filme ===");
        System.out.println("1. Mostrar dados do filme");
        System.out.println("2. Alterar título");
        System.out.println("3. Alterar diretor");
        System.out.println("4. Alterar duração (em minutos)");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static int recebeOp(Scanner scanner){
        int opcao;
        try {
            opcao = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Por favor, digite um número válido!");
            opcao = -1;
        }
        return opcao;
    }

    public static void alterarTitulo(Filme filme, Scanner scanner) {
        System.out.print("Digite o novo título: ");
        String novoTitulo = scanner.nextLine();
        if (ValidacoesFilme.tituloValido(novoTitulo)) {
            filme.setTitulo(novoTitulo);
            System.out.println("Título alterado com sucesso!");
        } else {
            System.out.println(ValidacoesFilme.mensagemErroTitulo(novoTitulo));
        }
    }

    public static void alterarDiretor(Filme filme, Scanner scanner) {
        System.out.print("Digite o novo diretor: ");
        String novoDiretor = scanner.nextLine();
        if (ValidacoesFilme.diretorValido(novoDiretor)) {
            filme.setDiretor(novoDiretor);
            System.out.println("Diretor alterado com sucesso!");
        } else {
            System.out.println(ValidacoesFilme.mensagemErroDiretor(novoDiretor));
        }
    }

    public static void alterarDuracao(Filme filme, Scanner scanner) {
        System.out.print("Digite a nova duração (em minutos): ");
        String duracaoStr = scanner.nextLine();
        if (ValidacoesFilme.duracaoValida(duracaoStr)) {
            int novaDuracao = Integer.parseInt(duracaoStr);
            filme.setDuracao(novaDuracao);
            System.out.println("Duração alterada com sucesso!");
        } else {
            System.out.println(ValidacoesFilme.mensagemErroDuracao(duracaoStr));
        }
    }
}
