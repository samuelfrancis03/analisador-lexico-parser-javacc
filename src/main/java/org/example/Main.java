package org.example;
import java.io.StringReader;

public class Main {
    public static void main(String[] args) {

        // Código-fonte que será analisado pelo parser.
        String codigo = """
                class Exemplo {
                 int contador = 0;
                 boolean ativo;
                 void executar() {
                 while (contador < 10) {
                 contador++;
                 }
                 if (ativo == true) {
                 contador--;
                 }
                 }
                 }
                """;
        try {
            // Cria uma instância do parser.
            // O StringReader transforma a String em um fluxo de caracteres que o parser consegue ler.
            LinguagemParser parser = new LinguagemParser(new StringReader(codigo));

            // Inicia a análise sintática a partir da regra inicialda gramática: Programa().
            SimpleNode raiz = parser.Programa();

            // reconhecido com sucesso pela gramática.
            System.out.println("Código válido!");

            System.out.println();

            // Título para a exibição da árvore sintática.
            System.out.println("Arvore sintatica JJTree:");

            // O método dump() percorre todos os nós da árvore e imprime sua estrutura hierárquica.
            raiz.dump("");

        } catch (Exception e) {

            // Caso ocorra algum erro léxico ou sintático, a exceção será capturada aqui.
            e.printStackTrace();
        }
    }
}