
    package trabalhopratico;

    public class menuUtilizador {

        // ---------- Dados ----------
        public static Utilizador[] utilizadores = new Utilizador[1000];
        public static String ficheiroUtilizadores = "utilizadores.data";

        /** Carrega os utilizadores do ficheiro (se existir). */
        public static void carregar() {
            Utilizador[] lidos = (Utilizador[]) FileUtils.lerFicheiro(ficheiroUtilizadores);
            if (lidos != null) {
                utilizadores = lidos;
            }
        }

        static void guardar() {
            FileUtils.guardarEmFicheiro(ficheiroUtilizadores, utilizadores);
        }

        // =====================================================================
        // INSERIR
        // =====================================================================
        static void novoUtilizador() {
            System.out.println("--- Novo Utilizador ---");

            Utilizador u = new Utilizador();
            u.utilizadorId = proximoId();
            System.out.println("ID atribuído: " + u.utilizadorId);
            u.nome = menuLivros.lerTextoObrigatorio("Nome: ");
            u.morada = menuLivros.lerTextoObrigatorio("Morada: ");
            u.localidade = menuLivros.lerTextoObrigatorio("Localidade: ");
            u.codPostal = lerCodPostal("Código postal (7 dígitos, ex: 2000123): ");
            u.telefone = lerTelefone("Telefone (9 dígitos): ");
            u.email = lerEmail("Email: ");
            u.nif = lerNif("NIF (9 dígitos): ", -1);

            inserirNoArray(u);
            guardar();
            System.out.println("Utilizador inserido com sucesso.");
            menuLivros.pause();
        }

        // =====================================================================
        // EDITAR
        // =====================================================================
        static void editarUtilizador() {
            System.out.println("--- Editar Utilizador ---");
            int id = menuLivros.lerInt("ID do utilizador a editar: ");
            int pos = procurarUtilizador(id);
            if (pos < 0) {
                System.out.println("Utilizador não encontrado!");
                menuLivros.pause();
                return;
            }
            Utilizador u = utilizadores[pos];
            mostrarCabecalho();
            mostrarLinha(u);
            System.out.println();
            System.out.println("(Prima enter para manter o valor atual. O ID não pode ser alterado.)");

            u.nome = menuLivros.lerTextoOuManter("Nome", u.nome);
            u.morada = menuLivros.lerTextoOuManter("Morada", u.morada);
            u.localidade = menuLivros.lerTextoOuManter("Localidade", u.localidade);

            // Código postal
            while (true) {
                String s = menuLivros.lerLinha("Código postal [" + formatCodPostal(u.codPostal) + "]: ");
                if (s.isEmpty()) {
                    break;
                }
                try {
                    int v = Integer.parseInt(s.replace("-", ""));
                    if (v >= 1000000 && v <= 9999999) {
                        u.codPostal = v;
                        break;
                    }
                } catch (NumberFormatException ex) {
                    // cai na mensagem abaixo
                }
                System.out.println("O código postal tem de ter 7 dígitos!");
            }

            // Telefone
            while (true) {
                String s = menuLivros.lerLinha("Telefone [" + u.telefone + "]: ");
                if (s.isEmpty()) {
                    break;
                }
                if (s.matches("\\d{9}")) {
                    u.telefone = s;
                    break;
                }
                System.out.println("O telefone tem de ter 9 dígitos!");
            }

            // Email
            while (true) {
                String s = menuLivros.lerLinha("Email [" + u.email + "]: ");
                if (s.isEmpty()) {
                    break;
                }
                if (emailValido(s)) {
                    u.email = s;
                    break;
                }
                System.out.println("Email inválido!");
            }

            // NIF
            while (true) {
                String s = menuLivros.lerLinha("NIF [" + u.nif + "]: ");
                if (s.isEmpty()) {
                    break;
                }
                try {
                    long v = Long.parseLong(s);
                    if (v < 100000000L || v > 999999999L) {
                        System.out.println("O NIF tem de ter 9 dígitos!");
                        continue;
                    }
                    int p = procurarPorNif((int) v);
                    if (p >= 0 && p != pos) {
                        System.out.println("Já existe um utilizador com esse NIF!");
                        continue;
                    }
                    u.nif = (int) v;
                    break;
                } catch (NumberFormatException ex) {
                    System.out.println("Valor inválido!");
                }
            }

            guardar();
            System.out.println("Utilizador atualizado.");
            menuLivros.pause();
        }

        // =====================================================================
        // REMOVER
        // =====================================================================
        static void removerUtilizador() {
            System.out.println("--- Remover Utilizador ---");
            int id = menuLivros.lerInt("ID do utilizador a remover: ");
            int pos = procurarUtilizador(id);
            if (pos < 0) {
                System.out.println("Utilizador não encontrado!");
                menuLivros.pause();
                return;
            }
            Utilizador u = utilizadores[pos];
            mostrarCabecalho();
            mostrarLinha(u);
            System.out.println();

            // Integridade: não remover utilizadores com empréstimos
            if (temEmprestimos(id)) {
                System.out.println("Não é possível remover: o utilizador tem empréstimos associados.");
                menuLivros.pause();
                return;
            }

            String r = menuLivros.lerLinha("Confirma a remoção? (S/N): ");
            if (r.equalsIgnoreCase("S")) {
                utilizadores[pos] = null;
                guardar();
                System.out.println("Utilizador removido.");
            } else {
                System.out.println("Remoção cancelada.");
            }
            menuLivros.pause();
        }

        static boolean temEmprestimos(int utilizadorId) {
            Emprestimo[] emp = menuLivros.emprestimos;
            if (emp == null) {
                return false;
            }
            for (int i = 0; i < emp.length; i++) {
                if (emp[i] != null && emp[i].utilizadorId == utilizadorId) {
                    return true;
                }
            }
            return false;
        }

        // =====================================================================
        // LISTAGENS
        // =====================================================================
        static void menuListagens() {
            System.out.println("1 - Listagem simples (ordenada por nome)");
            System.out.println("2 - Filtrar por nome");
            System.out.println("3 - Filtrar por localidade");
            System.out.println("4 - Filtrar por codigo postal");
            System.out.println("5 - Voltar");
            int op = menuLivros.lerInt("Opção: ");

            if (op == 5) {
                return;
            }
            if (op < 1 || op > 4) {
                System.out.println("Opção inválida!");
                return;
            }

            String filtro = "";
            if (op != 1) {
                filtro = menuLivros.lerLinha("Texto a pesquisar: ").toLowerCase();
            }

            int[] idx = new int[utilizadores.length];
            int n = 0;
            for (int i = 0; i < utilizadores.length; i++) {
                Utilizador u = utilizadores[i];
                if (u == null) {
                    continue;
                }
                boolean ok = false;
                switch (op) {
                    case 1:
                        ok = true;
                        break;
                    case 2:
                        ok = u.nome.toLowerCase().contains(filtro);
                        break;
                    case 3:
                        ok = u.localidade.toLowerCase().contains(filtro);
                        break;
                    case 4:
                        ok = String.valueOf(u.codPostal).contains(filtro.replace("-", ""));
                        break;
                }
                if (ok) {
                    idx[n++] = i;
                }
            }

            ordenarPorNome(idx, n);
            System.out.println();
            mostrarCabecalho();
            for (int i = 0; i < n; i++) {
                mostrarLinha(utilizadores[idx[i]]);
            }
            if (n == 0) {
                System.out.println("Sem resultados.");
            }
            System.out.println();
            menuLivros.pause();
        }

        /** Bubble sort sobre o vetor de posicoes, por nome (sem distinguir maiusculas). */
        static void ordenarPorNome(int[] idx, int n) {
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - 1 - i; j++) {
                    String a = utilizadores[idx[j]].nome.toLowerCase();
                    String b = utilizadores[idx[j + 1]].nome.toLowerCase();
                    if (a.compareTo(b) > 0) {
                        int tmp = idx[j];
                        idx[j] = idx[j + 1];
                        idx[j + 1] = tmp;
                    }
                }
            }
        }

        static void mostrarCabecalho() {
            System.out.println(menuLivros.fmt("ID", 6) + menuLivros.fmt("Nome", 24) + menuLivros.fmt("Localidade", 16)
                    + menuLivros.fmt("Cód. Postal", 12) + menuLivros.fmt("Telefone", 11) + menuLivros.fmt("NIF", 11)
                    + "Email");
            System.out.println(
                    "-----------------------------------------------------------------------------------------------------------");
        }

        static void mostrarLinha(Utilizador u) {
            System.out.println(menuLivros.fmt(String.valueOf(u.utilizadorId), 6) + menuLivros.fmt(u.nome, 24)
                    + menuLivros.fmt(u.localidade, 16) + menuLivros.fmt(formatCodPostal(u.codPostal), 12)
                    + menuLivros.fmt(u.telefone, 11) + menuLivros.fmt(String.valueOf(u.nif), 11) + u.email);
        }

        // =====================================================================
        // PESQUISAS E ARRAYS
        // =====================================================================
        /** Devolve a posição do utilizador no array, ou -1 se não existir. */
        static int procurarUtilizador(int id) {
            for (int i = 0; i < utilizadores.length; i++) {
                if (utilizadores[i] != null && utilizadores[i].utilizadorId == id) {
                    return i;
                }
            }
            return -1;
        }

        static int procurarPorNif(int nif) {
            for (int i = 0; i < utilizadores.length; i++) {
                if (utilizadores[i] != null && utilizadores[i].nif == nif) {
                    return i;
                }
            }
            return -1;
        }

        /** Maior ID existente + 1 (começa em 1). */
        static int proximoId() {
            int max = 0;
            for (int i = 0; i < utilizadores.length; i++) {
                if (utilizadores[i] != null && utilizadores[i].utilizadorId > max) {
                    max = utilizadores[i].utilizadorId;
                }
            }
            return max + 1;
        }

        /** Coloca no primeiro espaço livre; se o array estiver cheio, duplica o tamanho. */
        static void inserirNoArray(Utilizador u) {
            for (int i = 0; i < utilizadores.length; i++) {
                if (utilizadores[i] == null) {
                    utilizadores[i] = u;
                    return;
                }
            }
            Utilizador[] novo = new Utilizador[utilizadores.length * 2];
            for (int i = 0; i < utilizadores.length; i++) {
                novo[i] = utilizadores[i];
            }
            novo[utilizadores.length] = u;
            utilizadores = novo;
        }

        // =====================================================================
        // VALIDAÇÕES
        // =====================================================================
        /** Código postal: 7 dígitos (aceita com ou sem hífen). */
        static int lerCodPostal(String msg) {
            while (true) {
                String s = menuLivros.lerLinha(msg).replace("-", "");
                try {
                    int v = Integer.parseInt(s);
                    if (v >= 1000000 && v <= 9999999) {
                        return v;
                    }
                } catch (NumberFormatException ex) {
                    // cai na mensagem abaixo
                }
                System.out.println("O código postal tem de ter 7 dígitos!");
            }
        }

        static String formatCodPostal(int cp) {
            String s = String.valueOf(cp);
            if (s.length() != 7) {
                return s;
            }
            return s.substring(0, 4) + "-" + s.substring(4);
        }

        static String lerTelefone(String msg) {
            while (true) {
                String s = menuLivros.lerLinha(msg);
                if (s.matches("\\d{9}")) {
                    return s;
                }
                System.out.println("O telefone tem de ter 9 dígitos!");
            }
        }

        static boolean emailValido(String s) {
            int arroba = s.indexOf('@');
            return arroba > 0 && s.indexOf('.', arroba) > arroba + 1 && !s.endsWith(".") && s.indexOf(' ') < 0;
        }

        static String lerEmail(String msg) {
            while (true) {
                String s = menuLivros.lerLinha(msg);
                if (emailValido(s)) {
                    return s;
                }
                System.out.println("Email inválido!");
            }
        }

        /** NIF: 9 dígitos e único. posIgnorar permite ignorar o próprio registo (use -1 para um novo). */
        static int lerNif(String msg, int posIgnorar) {
            while (true) {
                long v = menuLivros.lerLong(msg);
                if (v < 100000000L || v > 999999999L) {
                    System.out.println("O NIF tem de ter 9 dígitos!");
                    continue;
                }
                int p = procurarPorNif((int) v);
                if (p >= 0 && p != posIgnorar) {
                    System.out.println("Já existe um utilizador com esse NIF!");
                    continue;
                }
                return (int) v;
            }
        }
    }

