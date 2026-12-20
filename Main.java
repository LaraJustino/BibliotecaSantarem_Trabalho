package trabalhopratico;

import java.util.Scanner;

import static trabalhopratico.menuLivros.*;

public class Main {
    private static void sincronizarEmprestimos() {
        menuLivros.emprestimos = Biblioteca.getEmprestimosArray();
    }

    private static int lerOpcaoInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Introduza um número válido: ");
        }
        int val = scanner.nextInt();
        scanner.nextLine();
        return val;
    }

    public static void main(String[] args) {


        menuLivros.ficheiroLivros = "livros.data";
        menuUtilizador.ficheiroUtilizadores = "utilizadores.data";
        Biblioteca.configurarFicheiros("livros.data", "utilizadores.data", "emprestimos.data");

        menuLivros.carregar();
        menuUtilizador.carregar();
        Biblioteca.carregarDadosEmprestimosPublico();
        sincronizarEmprestimos();

        Scanner scanner =  new Scanner(System.in);

        System.out.println("**************************************");
        System.out.println("##### Biblioteca de Santarém #####");
        System.out.println("**************************************");
        System.out.println("                  ");
        System.out.println("Escolha uma das seguintes opções");
        System.out.println("* 1 - Utilizadores  *");
        System.out.println("* 2 - Empréstimos  *");
        System.out.println("* 3 - Livros  *");
        System.out.println("* 4 - Sair  *");
        System.out.println("**************************************");
        System.out.println("Opção: ");
        int opcao = scanner.nextInt();


        if (opcao == 1)
        {
            System.out.println("**************************************");
            System.out.println("##### Biblioteca de Santarém - Utilizadores #####");
            System.out.println("**************************************");
            System.out.println("                  ");
            System.out.println("Escolha uma das seguintes opções");
            System.out.println("* 1 - Novo Utilizador  *");
            System.out.println("* 2 - Editar Utilizador  *");
            System.out.println("* 3 - Remover Utilizador  *");
            System.out.println("* 4 - Listagem de Utilizadores  *");
            System.out.println("* 5 - Voltar  *");
            System.out.println("**************************************");
            System.out.println("Opção: ");
            int SubOpcao = scanner.nextInt();

            if (SubOpcao == 1) {
                menuUtilizador.novoUtilizador();
            }
            else if (SubOpcao == 2) {
                menuUtilizador.editarUtilizador();
            }
            else if (SubOpcao == 3) {
                menuUtilizador.removerUtilizador();
            }
            else if (SubOpcao == 4) {
                menuUtilizador.menuListagens();
            }
                else{
                    while (SubOpcao != 1 && SubOpcao != 2 && SubOpcao != 3 && SubOpcao != 4) {
                        System.out.println("Não inseriu uma opção válida. Por favor selecione uma opção correta:");
                        SubOpcao = scanner.nextInt();
                    }
                }
        }
        else if (opcao == 2)
        {
            System.out.println("**************************************");
            System.out.println("##### Biblioteca de Santarém - Empréstimos #####");
            System.out.println("**************************************");
            System.out.println("                  ");
            System.out.println("Escolha uma das seguintes opções");
            System.out.println("* 1 - Novo Empréstimo  *");
            System.out.println("* 2 - Editar Empréstimo  *");
            System.out.println("* 3 - Remover Empréstimo  *");
            System.out.println("* 4 - Listagem de Empréstimo  *");
            System.out.println("* 5 - Voltar  *");
            System.out.println("**************************************");
            System.out.println("Opção: ");
            int SubOpcao = scanner.nextInt();

            if(SubOpcao == 1)
            {

            }
            else if(SubOpcao == 2) {

            }
            else if(SubOpcao == 3){

            }
            else if(SubOpcao == 4){

            }
            else if(SubOpcao == 5){

            }
            else{
                while (SubOpcao != 1 && SubOpcao != 2 && SubOpcao != 3 && SubOpcao != 4) {
                    System.out.println("Não inseriu uma opção válida. Por favor selecione uma opção correta:");
                    SubOpcao = scanner.nextInt();
                }
            }
        }
        else if (opcao == 3)
        {
            System.out.println("**************************************");
            System.out.println("##### Biblioteca de Santarém - Livros #####");
            System.out.println("**************************************");
            System.out.println("                  ");
            System.out.println("Escolha uma das seguintes opções");
            System.out.println("* 1 - Novo Livro  *");
            System.out.println("* 2 - Editar Livro  *");
            System.out.println("* 3 - Remover Livro  *");
            System.out.println("* 4 - Listagem de Livros  *");
            System.out.println("* 5 - Voltar  *");
            System.out.println("**************************************");
            System.out.println("Opção: ");
            int SubOpcao = scanner.nextInt();

            if(SubOpcao == 1)
            {
                novoLivro();
            }
            else if(SubOpcao == 2) {
                editarLivro();
            }
            else if(SubOpcao == 3){
                removerLivro();
            }
            else if(SubOpcao == 4){
                menuListagens();
            }
            else if(SubOpcao == 5){
                return;
            }
            else{
                while (SubOpcao != 1 && SubOpcao != 2 && SubOpcao != 3 && SubOpcao != 4) {
                    System.out.println("Não inseriu uma opção válida. Por favor selecione uma opção correta:");
                    SubOpcao = scanner.nextInt();
                }
            }
        }
        else if (opcao == 4)
        {
            System.exit(0);
        }
        else{
            while (opcao != 1 && opcao != 2 && opcao != 3 && opcao != 4) {
                System.out.println("Não inseriu uma opção válida. Por favor selecione uma opção correta:");
                 opcao = scanner.nextInt();
            }

        }
    }
}