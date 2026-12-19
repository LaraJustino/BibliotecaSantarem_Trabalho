package trabalhopratico;
import java.util.Scanner;

public class menuLivros {


        // ---------- Dados partilhados com o programa principal ----------
        public static Livro[] livros = new Livro[1000];
        public static Emprestimo[] emprestimos; // necessario para verificar integridade ao remover

        public static String ficheiroLivros = "livros.data";

        static Scanner sc = new Scanner(System.in);

    public static void carregar() {
        Livro[] lidos = (Livro[]) FileUtils.lerFicheiro(ficheiroLivros);
        if (lidos != null) {
            livros = lidos;
        }
    }
        // =====================================================================
        // INSERIR
        // =====================================================================
        static void novoLivro() {
            System.out.println("--- Novo Livro ---");

            long isbn = lerIsbn("ISBN-13: ");
            if (procurarLivro(isbn) >= 0) {
                System.out.println("Já existe um livro com esse ISBN-13!");
                pause();
                return;
            }

            Livro l = new Livro();
            l.isbn13 = isbn;
            l.titulo = lerTextoObrigatorio("Título: ");
            l.autores = lerTextoObrigatorio("Autores: ");
            l.editora = lerLinha("Editora: ");
            l.ano = lerIntMin("Ano: ", 1);
            l.edicao = lerIntMin("Edição: ", 1);
            l.idioma = lerTextoObrigatorio("Idioma: ");
            l.assunto = lerTextoObrigatorio("Assunto: ");
            l.paginas = lerIntMin("Páginas: ", 1);
            l.andar = lerIntMin("Andar: ", 0);
            l.estante = lerIntMin("Estante: ", 0);
            l.prateleira = lerIntMin("Prateleira: ", 0);
            l.estado = lerEstadoInicial(l);
            l.comentarios = lerLinha("Comentários: ");

            inserirNoArray(l);
            guardar();
            System.out.println("Livro inserido com sucesso.");
            pause();
        }

        /** Um livro novo nunca pode ficar "Em Serviço": esse estado so resulta de um emprestimo. */
        static int lerEstadoInicial(Livro l) {
            while (true) {
                System.out.println("Estado: 0 - " + l.descEstado[0] + " | 2 - " + l.descEstado[2] + " | 3 - "
                        + l.descEstado[3]);
                int e = lerInt("Estado: ");
                if (e == l.DISPONIVEL || e == l.EM_MANUTENCAO || e == l.INDISPONIVEL) {
                    return e;
                }
                System.out.println("Estado inválido!");
            }
        }

        // =====================================================================
        // EDITAR
        // =====================================================================
        static void editarLivro() {
            System.out.println("--- Editar Livro ---");
            long isbn = lerLong("ISBN-13 do livro a editar: ");
            int pos = procurarLivro(isbn);
            if (pos < 0) {
                System.out.println("Livro não encontrado!");
                pause();
                return;
            }
            Livro l = livros[pos];
            mostrarCabecalho();
            mostrarLinha(l);
            System.out.println();
            System.out.println("(Prima enter para manter o valor atual. O ISBN-13 não pode ser alterado.)");

            l.titulo = lerTextoOuManter("Título", l.titulo);
            l.autores = lerTextoOuManter("Autores", l.autores);
            l.editora = lerTextoOuManter("Editora", l.editora);
            l.ano = lerIntOuManter("Ano", l.ano, 1);
            l.edicao = lerIntOuManter("Edição", l.edicao, 1);
            l.idioma = lerTextoOuManter("Idioma", l.idioma);
            l.assunto = lerTextoOuManter("Assunto", l.assunto);
            l.paginas = lerIntOuManter("Páginas", l.paginas, 1);
            l.andar = lerIntOuManter("Andar", l.andar, 0);
            l.estante = lerIntOuManter("Estante", l.estante, 0);
            l.prateleira = lerIntOuManter("Prateleira", l.prateleira, 0);

            if (l.estado == l.SERVICO) {
                System.out.println("O livro está em serviço (emprestado): o estado só muda com a entrega.");
            } else {
                boolean ok = false;
                while (!ok) {
                    System.out.println("Estado: 0 - " + l.descEstado[0] + " | 2 - " + l.descEstado[2] + " | 3 - "
                            + l.descEstado[3]);
                    int e = lerIntOuManter("Estado", l.estado, 0);
                    if (e == l.DISPONIVEL || e == l.EM_MANUTENCAO || e == l.INDISPONIVEL) {
                        l.estado = e;
                        ok = true;
                    } else {
                        System.out.println("Estado inválido!");
                    }
                }
            }
            l.comentarios = lerTextoOuManter("Comentários", l.comentarios);

            guardar();
            System.out.println("Livro atualizado.");
            pause();
        }

        // =====================================================================
        // REMOVER
        // =====================================================================
        static void removerLivro() {
            System.out.println("--- Remover Livro ---");
            long isbn = lerLong("ISBN-13 do livro a remover: ");
            int pos = procurarLivro(isbn);
            if (pos < 0) {
                System.out.println("Livro não encontrado!");
                pause();
                return;
            }
            Livro l = livros[pos];
            mostrarCabecalho();
            mostrarLinha(l);
            System.out.println();

            // Integridade: nao remover livros associados a emprestimos
            if (temEmprestimos(isbn)) {
                System.out.println("Não é possível remover: o livro está associado a um ou mais empréstimos.");
                pause();
                return;
            }

            String r = lerLinha("Confirma a remoção? (S/N): ");
            if (r.equalsIgnoreCase("S")) {
                livros[pos] = null;
                guardar();
                System.out.println("Livro removido.");
            } else {
                System.out.println("Remoção cancelada.");
            }
            pause();
        }

        static boolean temEmprestimos(long isbn) {
            if (emprestimos == null) {
                return false;
            }
            for (int i = 0; i < emprestimos.length; i++) {
                if (emprestimos[i] != null && emprestimos[i].isbn13Livro == isbn) {
                    return true;
                }
            }
            return false;
        }

        // =====================================================================
        // LISTAGENS
        // =====================================================================
        static void menuListagens() {
            System.out.println("1 - Listagem simples (ordenada por ISBN-13)");
            System.out.println("2 - Filtrar por título");
            System.out.println("3 - Filtrar por assunto");
            System.out.println("4 - Filtrar por idioma");
            System.out.println("5 - Voltar");
            int op = lerInt("Opção: ");

            if (op == 5) {
                return;
            }
            if (op < 1 || op > 4) {
                System.out.println("Opção inválida!");
                return;
            }

            String filtro = "";
            if (op != 1) {
                filtro = lerLinha("Texto a pesquisar: ").toLowerCase();
            }

            int[] idx = new int[livros.length];
            int n = 0;
            for (int i = 0; i < livros.length; i++) {
                Livro l = livros[i];
                if (l == null) {
                    continue;
                }
                boolean ok = false;
                switch (op) {
                    case 1:
                        ok = true;
                        break;
                    case 2:
                        ok = l.titulo.toLowerCase().contains(filtro);
                        break;
                    case 3:
                        ok = l.assunto.toLowerCase().contains(filtro);
                        break;
                    case 4:
                        ok = l.idioma.toLowerCase().contains(filtro);
                        break;
                }
                if (ok) {
                    idx[n++] = i;
                }
            }

            ordenarPorIsbn(idx, n);
            System.out.println();
            mostrarCabecalho();
            for (int i = 0; i < n; i++) {
                mostrarLinha(livros[idx[i]]);
            }
            if (n == 0) {
                System.out.println("Sem resultados.");
            }
            System.out.println();
            pause();
        }

        /** Bubble sort sobre o vetor de posicoes, por ISBN-13. */
        static void ordenarPorIsbn(int[] idx, int n) {
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - 1 - i; j++) {
                    if (livros[idx[j]].isbn13 > livros[idx[j + 1]].isbn13) {
                        int tmp = idx[j];
                        idx[j] = idx[j + 1];
                        idx[j + 1] = tmp;
                    }
                }
            }
        }

        static void mostrarCabecalho() {
            System.out.println(fmt("ISBN13", 15) + fmt("Título", 32) + fmt("Autores", 22) + fmt("Assunto", 14)
                    + fmt("Idioma", 12) + fmt("Arrumação", 12) + "Estado");
            System.out.println(
                    "-----------------------------------------------------------------------------------------------------------");
        }

        static void mostrarLinha(Livro l) {
            String estante = (l.estante < 10) ? "0" + l.estante : String.valueOf(l.estante);
            String arrumacao = l.andar + "-" + estante + "-" + l.prateleira;
            System.out.println(fmt(String.valueOf(l.isbn13), 15) + fmt(l.titulo, 32) + fmt(l.autores, 22)
                    + fmt(l.assunto, 14) + fmt(l.idioma, 12) + fmt(arrumacao, 12) + l.descEstado[l.estado]);
        }

        // =====================================================================
        // PESQUISAS E ARRAYS
        // =====================================================================
        /** Devolve a posicao do livro no array, ou -1 se nao existir. */
        static int procurarLivro(long isbn) {
            for (int i = 0; i < livros.length; i++) {
                if (livros[i] != null && livros[i].isbn13 == isbn) {
                    return i;
                }
            }
            return -1;
        }

        /** Coloca no primeiro espaco livre; se o array estiver cheio, duplica o tamanho. */
        static void inserirNoArray(Livro l) {
            for (int i = 0; i < livros.length; i++) {
                if (livros[i] == null) {
                    livros[i] = l;
                    return;
                }
            }
            Livro[] novo = new Livro[livros.length * 2];
            for (int i = 0; i < livros.length; i++) {
                novo[i] = livros[i];
            }
            novo[livros.length] = l;
            livros = novo;
        }

        static void guardar() {
            FileUtils.guardarEmFicheiro(ficheiroLivros, livros);
        }

        // =====================================================================
        // LEITURA / FORMATACAO (podem ser substituidos pelos utilitarios do docente)
        // =====================================================================
        static String lerLinha(String msg) {
            System.out.print(msg);
            return sc.nextLine().trim();
        }

        static String lerTextoObrigatorio(String msg) {
            while (true) {
                String s = lerLinha(msg);
                if (!s.isEmpty()) {
                    return s;
                }
                System.out.println("Campo obrigatório!");
            }
        }

        static String lerTextoOuManter(String campo, String atual) {
            String s = lerLinha(campo + " [" + atual + "]: ");
            return s.isEmpty() ? atual : s;
        }

        static int lerInt(String msg) {
            while (true) {
                try {
                    return Integer.parseInt(lerLinha(msg));
                } catch (NumberFormatException ex) {
                    System.out.println("Valor inválido!");
                }
            }
        }

        static int lerIntMin(String msg, int min) {
            while (true) {
                int v = lerInt(msg);
                if (v >= min) {
                    return v;
                }
                System.out.println("O valor tem de ser >= " + min + "!");
            }
        }

        static int lerIntOuManter(String campo, int atual, int min) {
            while (true) {
                String s = lerLinha(campo + " [" + atual + "]: ");
                if (s.isEmpty()) {
                    return atual;
                }
                try {
                    int v = Integer.parseInt(s);
                    if (v >= min) {
                        return v;
                    }
                    System.out.println("O valor tem de ser >= " + min + "!");
                } catch (NumberFormatException ex) {
                    System.out.println("Valor inválido!");
                }
            }
        }

        static long lerLong(String msg) {
            while (true) {
                try {
                    return Long.parseLong(lerLinha(msg));
                } catch (NumberFormatException ex) {
                    System.out.println("Valor inválido!");
                }
            }
        }

        /** ISBN-13: exatamente 13 digitos. */
        static long lerIsbn(String msg) {
            while (true) {
                long v = lerLong(msg);
                if (v >= 1000000000000L && v <= 9999999999999L) {
                    return v;
                }
                System.out.println("O ISBN-13 tem de ter 13 dígitos!");
            }
        }

        static void pause() {
            lerLinha("Prima enter para continuar...");
        }

        /** Alinha a esquerda, corta ou preenche com espacos ate ao tamanho indicado. */
        static String fmt(String s, int tam) {
            if (s == null) {
                s = "";
            }
            if (s.length() > tam - 1) {
                s = s.substring(0, tam - 1);
            }
            while (s.length() < tam) {
                s = s + " ";
            }
            return s;
        }
    }

