package trabalhopratico;

import java.util.Scanner;

public class Main {


    private static Scanner scanner = new Scanner(System.in);

    // Linha de asteriscos com 45 caracteres (a largura das caixas dos menus)
    private static final String BORDA = "*********************************************";

    // Imprime uma linha de texto dentro da caixa: "* texto ........ *"
    private static void linha(String texto) {
        System.out.println("* " + menuLivros.fmt(texto, 41) + " *");
    }

    // Mostra um menu completo: titulo e uma linha por opcao
    private static void mostrarMenu(String titulo, String[] opcoes) {
        System.out.println();
        System.out.println(BORDA);
        linha(titulo);
        System.out.println(BORDA);
        for (int i = 0; i < opcoes.length; i++) {
            linha(opcoes[i]);
        }
        System.out.println(BORDA);
        System.out.print("Opcao: ");
    }

    // Le um numero inteiro; se o utilizador escrever texto, pede outra vez
    private static int lerOpcao() {
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Introduza um numero valido: ");

        }
        int valor = scanner.nextInt();
        scanner.nextLine(); // limpa o Enter pendente
        return valor;
    }

    // Os livros e os utilizadores precisam de ver o array de emprestimos para impedir remocoes
    private static void sincronizarEmprestimos() {
        menuLivros.emprestimos = Biblioteca.getEmprestimosArray();
    }

    private static void menuDosUtilizadores() {
        int op;
        do {
            mostrarMenu("aBiblioteca: Utilizadores", new String[]{
                    "1 - Novo Utilizador", "2 - Editar Utilizador", "3 - Remover Utilizador",
                    "4 - Listagem de Utilizadores", "5 - Voltar"});
            op = lerOpcao();
            switch (op) {
                case 1:
                    menuUtilizador.novoUtilizador();
                    break;
                case 2:
                    menuUtilizador.editarUtilizador();
                    break;
                case 3:
                    menuUtilizador.removerUtilizador();
                    break;
                case 4:
                    menuUtilizador.menuListagens();
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Opcao invalida!");
                    break;
            }
        } while (op != 5);
    }

    private static void menuDosLivros() {
        int op;
        do {
            mostrarMenu("aBiblioteca: Livros", new String[]{
                    "1 - Novo Livro", "2 - Editar Livro", "3 - Remover Livro",
                    "4 - Listagem de Livros", "5 - Voltar"});
            op = lerOpcao();
            switch (op) {
                case 1:
                    menuLivros.novoLivro();
                    break;
                case 2:
                    menuLivros.editarLivro();
                    break;
                case 3:
                    menuLivros.removerLivro();
                    break;
                case 4:
                    menuLivros.menuListagens();
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Opcao invalida!");
                    break;
            }
        } while (op != 5);
    }

    public static void main(String[] args) {
        // 1. Caminhos dos ficheiros de dados (todos na pasta do projeto)
        menuLivros.ficheiroLivros = "livros.data";
        menuUtilizador.ficheiroUtilizadores = "utilizadores.data";
        Biblioteca.configurarFicheiros("livros.data", "utilizadores.data", "emprestimos.data");

        // 2. Carregar os dados dos ficheiros para a memoria
        menuLivros.carregar();
        menuUtilizador.carregar();
        Biblioteca.carregarDadosEmprestimosPublico();
        sincronizarEmprestimos();

        // 3. Menu principal: repete ate escolher 4 (Sair)
        int opcao;
        do {
            mostrarMenu("aBiblioteca", new String[]{
                    "1 - Utilizadores", "2 - Emprestimos", "3 - Livros", "4 - Sair"});
            opcao = lerOpcao();
            switch (opcao) {
                case 1:
                    menuDosUtilizadores();
                    break;
                case 2:
                    Biblioteca.menuEmprestimosPublico();
                    sincronizarEmprestimos();
                    break;
                case 3:
                    menuDosLivros();
                    break;
                case 4:
                    System.out.println("Ate breve!");
                    break;
                default:
                    System.out.println("Opcao invalida!");
                    break;
            }
        } while (opcao != 4);
    }
}