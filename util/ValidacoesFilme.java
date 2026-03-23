package util;

public class ValidacoesFilme {

    public static boolean tituloValido(String titulo) {
        return !(titulo == null || 
                 titulo.trim().isEmpty() || 
                 titulo.length() < 3);
    }

    public static String mensagemErroTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            return "Erro: O título não pode estar vazio";
        } else if (titulo.length() < 3) {
            return "Erro: O título deve ter pelo menos 3 caracteres";
        }
        return "";
    }

    public static boolean diretorValido(String diretor) {
        return !(diretor == null || 
                 diretor.trim().isEmpty() || 
                 diretor.matches(".*\\d.*")); // não pode ter números
    }

    public static String mensagemErroDiretor(String diretor) {
        if (diretor == null || diretor.trim().isEmpty()) {
            return "Erro: O diretor não pode estar vazio";
        } else if (diretor.matches(".*\\d.*")) {
            return "Erro: O diretor não pode conter números";
        }
        return "";
    }

    public static boolean duracaoValida(String duracao) {
        return !(duracao == null || 
                 duracao.trim().isEmpty() || 
                 !duracao.matches("\\d+")); // só números
    }

    public static String mensagemErroDuracao(String duracao) {
        if (duracao == null || duracao.trim().isEmpty()) {
            return "Erro: A duração não pode estar vazia";
        } else if (!duracao.matches("\\d+")) {
            return "Erro: A duração deve conter apenas dígitos";
        }
        return "";
    }
}