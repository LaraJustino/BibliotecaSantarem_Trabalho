package trabalhopratico;

import java.io.IOException;
import java.util.Scanner;

public class Biblioteca {
	private static final int DBSIZE = 1000;    // nï¿½mero mï¿½ximo de registos para os arrays
	private static Emprestimo[] emprestimos = new Emprestimo[DBSIZE];    // Array de Emprestimos
	private static Utilizador[] utilizadores = new Utilizador[DBSIZE];    // Array de Utilizadores
	private static Livro[] livros = new Livro[DBSIZE];        // Array de Livros
	private static int nLivros = 0;        // nï¿½mero de livros no array de livros
	private static int nUtilizadores = 0;    // nï¿½mero de utilizadores no array de utilizadores
	private static int nEmprestimos = 0;  // numero de emprestimos no array de emprestimos
	private static String ficheiroLivros = "livros.data";
	private static String ficheiroEmprestimos = "emprestimos.data";
	private static String ficheiroUtilizadores = "utilizadores.data";

	// ANTENï¿½ï¿½O: no caminho do ficheiro devem indicar o nome do packege que criou para o trabalho
	// em caso de problemas usar o caminho src//nome_do.ficheiro.data
	// Enquanto nï¿½o forem criados os ficheiros, poderï¿½ aparecer uma mensagem de erro de leitura do ficheiro

	private static Scanner ler = new Scanner(System.in);


	public static void main(String[] args) {

		carregarDadosLivros(); // Carregar dados dos Livros

		carregarDadosEmprestimos(); // Carregar dados dos Empréstimos

		//Completar
		ler.close();
	}

	// carrega os dados dos emprestimos para o array de emprestimos
	private static void carregarDadosEmprestimos() {
		emprestimos = (Emprestimo[]) FileUtils.lerFicheiro(ficheiroEmprestimos);

		// se o ficheiro não for encontrado (emprestimos==null) inicializar o array e o total de emprestimos
		if (emprestimos == null) {
			emprestimos = new Emprestimo[DBSIZE];
			nEmprestimos = 0;
			return;
		}

		// se o ficheiro for encontrado e necessario saber quantos registos existem no array
		nEmprestimos = 0;
		while (nEmprestimos < emprestimos.length && emprestimos[nEmprestimos] != null) {
			nEmprestimos++;
		}
	}

	// --- Pontes para o Main.java (evita mexer na visibilidade interna) ---
	public static void configurarFicheiros(String livrosPath, String utilizadoresPath, String emprestimosPath) {
		ficheiroLivros = livrosPath;
		ficheiroUtilizadores = utilizadoresPath;
		ficheiroEmprestimos = emprestimosPath;
	}

	public static void carregarDadosEmprestimosPublico() {
		carregarDadosEmprestimos();
	}

	public static void menuEmprestimosPublico() {
		menuEmprestimos();
	}

	public static Emprestimo[] getEmprestimosArray() {
		return emprestimos;
	}


	// Mostra o menu de gestão de emprestimos e repete até o utilizador escolher 0 (Voltar)
	private static void menuEmprestimos() {
		int opcao; // Guarda a escolha do utilizador (tipo int, tal como em C++)

		do {
			// Imprime o menu na consola usando o metodo auxiliar println(...)
			println("\n===== MENU EMPRESTIMOS =====");
			println("1 - Registar Emprestimo");
			println("2 - Devolver Livro");
			println("3 - Listar Emprestimos");
			println("4 - Remover Emprestimo");
			println("5 - Listar Emprestimos por Data");
			println("6 - Listar Emprestimos por Utilizador");
			println("7 - Listar Emprestimos por Estado");
			println("8 - Listar Emprestimos por Codigo Postal");
			println("0 - Voltar");
			print("Escolha uma opcao: "); // print(...) mantem o cursor na mesma linha

			opcao = ler.nextInt(); // Le o número inteiro colocado pelo utilizador
			ler.nextLine(); // Limpa o '\n' (Enter) que ficou no buffer depois do nextInt()

			// Seleciona a ação conforme o valor de "opcao"
			switch (opcao) {
				case 1:
					registarEmprestimo(); // chama o metodo que cria e guarda um novo empréstimo
					break; // Impede que a execucao continue para o case 2
				case 2:
					devolverLivro();
					break;
				case 3:
					listarEmprestimos();
					break;
				case 4:
					removerEmprestimo();
					break;
				case 5:
					listarEmprestimosPorData();
					break;
				case 6:
					listarEmprestimosPorUtilizador();
					break;
				case 7:
					listarEmprestimosPorEstado();
					break;
				case 8:
					listarEmprestimosPorCodigoPostal();
					break;
				case 0:
					println("A voltar ao menu anterior...");
					break;
				default:
					println("Opcao invalida! Tente novamente.");
					break;
			}
		} while (opcao != 0); // Repete o ciclo enquanto a opcao for diferente de 0
	}


	// Regista um novo emprestimo no array "emprestimos" e guarda no ficheiro
	private static void registarEmprestimo() {
		// 1. Garante que ha espaço livre no array antes de escrever
		if (nEmprestimos >= DBSIZE) {
			println("Limite maximo de emprestimos atingido!");
			return; // Sai cedo do métudo para evitar ultrapassar o limite do array
		}

		// 2. Le os dados do novo emprestimo a partir do teclado
		print("ID do utilizador: ");
		int userId = ler.nextInt(); // Le o ID do utilizador como inteiro

		print("ISBN-13 do livro: ");
		long isbn13 = ler.nextLong(); // Usa "long" porque um ISBN-13 ultrapassa o valor maximo de "int"
		ler.nextLine();

		// Confirma que o utilizador e o livro existem e que o livro esta disponivel
		if (menuUtilizador.procurarUtilizador(userId) < 0) {
			println("Utilizador nao encontrado!");
			return;
		}
		int posLivro = menuLivros.procurarLivro(isbn13);
		if (posLivro < 0) {
			println("Livro nao encontrado!");
			return;
		}
		Livro livro = menuLivros.livros[posLivro];
		if (livro.estado != livro.DISPONIVEL) {
			println("Este livro nao esta disponivel: " + livro.descEstado[livro.estado]);
			return;
		}

		print("Data de emprestimo: ");
		String dataEmp = ler.nextLine();

		print("Data prevista de entrega: ");
		String dataEnt = ler.nextLine();

		// 3. Cria o objeto Emprestimo e preenche os respetivos campos
		Emprestimo novo = new Emprestimo();
		novo.EmprestimoId = gerarIdEmprestimo(); // ID unico: maior existente + 1
		novo.utilizadorId = userId; // Guarda o ID do utilizador que requisitou o livro
		novo.isbn13Livro = isbn13; // Guarda o ISBN-13 do livro emprestado
		novo.dataEmprestimo = dataEmp; // Guarda a data em que o emprestimo começou
		novo.dataEntrega = dataEnt; // Guarda o data combinada para devolução
		novo.estado = novo.ACTIVO; // Define o estado inicial como ACTIVO (0)

		// 4. Insere na proxima posição livre do array e atualiza o contador total
		emprestimos[nEmprestimos] = novo;
		nEmprestimos++;

		// 5. Guarda o array atualizado no ficheiro através da função utilitaria
		guardarDados(ficheiroEmprestimos, emprestimos);
		// O livro passa a "Em Servico" (emprestado)
		livro.estado = livro.SERVICO;
		menuLivros.guardar();
		println("Emprestimo registado com sucesso! ID: " + novo.EmprestimoId);
	}


	// Mostra uma lista de emprestimos em tabela.
// "lista" e o array a mostrar e "total" e quantos elementos validos tem.
	private static void imprimirEmprestimos(Emprestimo[] lista, int total) {
		if (total == 0) {
			println("Nao existem emprestimos para mostrar.");
			return;
		}

		println("");
		println(formatStr("ID", 6, 'E', ' ')
				+ formatStr("Utilizador", 12, 'E', ' ')
				+ formatStr("ISBN-13", 16, 'E', ' ')
				+ formatStr("Emprestimo", 12, 'E', ' ')
				+ formatStr("Entrega", 12, 'E', ' ')
				+ "Estado");
		println("----------------------------------------------------------------------");

		for (int i = 0; i < total; i++) {
			Emprestimo e = lista[i];
			println(formatStr("" + e.EmprestimoId, 6, 'E', ' ')
					+ formatStr("" + e.utilizadorId, 12, 'E', ' ')
					+ formatStr("" + e.isbn13Livro, 16, 'E', ' ')
					+ formatStr(e.dataEmprestimo, 12, 'E', ' ')
					+ formatStr(e.dataEntrega, 12, 'E', ' ')
					+ e.descEstado[e.estado]);
		}

		print("\nPrima enter para continuar...");
		ler.nextLine();
	}

	// Listagem simples: pela ordem em que os emprestimos foram registados
	private static void listarEmprestimos() {
		imprimirEmprestimos(emprestimos, nEmprestimos);
	}

	// Converte "dd-mm-aaaa" no numero aaaammdd. Ex: "14-12-2026" -> 20261214
	private static int dataParaNumero(String data) {
		if (data == null || data.length() != 10) {
			return 0;
		}
		int dia = (data.charAt(0) - '0') * 10 + (data.charAt(1) - '0');
		int mes = (data.charAt(3) - '0') * 10 + (data.charAt(4) - '0');
		int ano = (data.charAt(6) - '0') * 1000 + (data.charAt(7) - '0') * 100
				+ (data.charAt(8) - '0') * 10 + (data.charAt(9) - '0');
		return ano * 10000 + mes * 100 + dia;
	}

	// Listagem ordenada pela data de emprestimo (mais antiga para mais recente)
	private static void listarEmprestimosPorData() {
		Emprestimo[] copia = new Emprestimo[nEmprestimos];
		for (int i = 0; i < nEmprestimos; i++) {
			copia[i] = emprestimos[i];
		}

		for (int i = 0; i < nEmprestimos - 1; i++) {
			for (int j = 0; j < nEmprestimos - 1 - i; j++) {
				if (dataParaNumero(copia[j].dataEmprestimo) > dataParaNumero(copia[j + 1].dataEmprestimo)) {
					Emprestimo temp = copia[j];
					copia[j] = copia[j + 1];
					copia[j + 1] = temp;
				}
			}
		}

		imprimirEmprestimos(copia, nEmprestimos);
	}


	// Poe o livro com este ISBN outra vez "Disponivel" (se existir e estiver em servico)
	private static void libertarLivro(long isbn) {
		int pos = menuLivros.procurarLivro(isbn);
		if (pos >= 0) {
			Livro l = menuLivros.livros[pos];
			if (l.estado == l.SERVICO) {
				l.estado = l.DISPONIVEL;
				menuLivros.guardar();
			}
		}
	}

	// Lista so os emprestimos de um utilizador
	private static void listarEmprestimosPorUtilizador() {
		print("ID do utilizador: ");
		int id = ler.nextInt();
		ler.nextLine(); // limpa o Enter pendente

		// Array auxiliar para guardar so os que passam no filtro
		Emprestimo[] filtrados = new Emprestimo[nEmprestimos];
		int n = 0;
		for (int i = 0; i < nEmprestimos; i++) {
			if (emprestimos[i].utilizadorId == id) {
				filtrados[n] = emprestimos[i];
				n++;
			}
		}
		imprimirEmprestimos(filtrados, n);
	}

	// Lista so os emprestimos num dado estado (0 = Ativo, 1 = Concluido)
	private static void listarEmprestimosPorEstado() {
		print("Estado (0 - Ativo, 1 - Concluido): ");
		int estado = ler.nextInt();
		ler.nextLine();
		if (estado != 0 && estado != 1) {
			println("Estado invalido!");
			return;
		}

		Emprestimo[] filtrados = new Emprestimo[nEmprestimos];
		int n = 0;
		for (int i = 0; i < nEmprestimos; i++) {
			if (emprestimos[i].estado == estado) {
				filtrados[n] = emprestimos[i];
				n++;
			}
		}
		imprimirEmprestimos(filtrados, n);
	}

	// Devolve o codigo postal do utilizador com este ID (ou 0 se o utilizador nao existir)
	private static int codPostalDoUtilizador(int utilizadorId) {
		int pos = menuUtilizador.procurarUtilizador(utilizadorId);
		if (pos < 0) {
			return 0;
		}
		return menuUtilizador.utilizadores[pos].codPostal;
	}

	// Lista so os emprestimos de utilizadores com um dado codigo postal
	private static void listarEmprestimosPorCodigoPostal() {
		print("Codigo postal (7 digitos, ex: 2000123): ");
		// remove o hifen (se o utilizador o escrever) e espacos, para comparar so os digitos
		String procurado = ler.nextLine().replace("-", "").trim();

		Emprestimo[] filtrados = new Emprestimo[nEmprestimos];
		int n = 0;
		for (int i = 0; i < nEmprestimos; i++) {
			// o emprestimo so guarda o ID do utilizador: vamos buscar o codigo postal dele
			String cp = "" + codPostalDoUtilizador(emprestimos[i].utilizadorId);
			if (cp.equals(procurado)) {
				filtrados[n] = emprestimos[i];
				n++;
			}
		}
		imprimirEmprestimos(filtrados, n);
	}

	// Procura um emprestimo pelo ID. Devolve a posicao no array, ou -1 se nao existir
	private static int procurarEmprestimo(int id) {
		for (int i = 0; i < nEmprestimos; i++) {
			if (emprestimos[i].EmprestimoId == id) {
				return i; // encontrou: devolve logo a posicao e termina o metodo
			}
		}
		return -1; // chegou ao fim sem encontrar: -1 significa "nao existe"
	}

	// Marca um emprestimo como concluido (o livro foi entregue)
	private static void devolverLivro() {
		// 1. Sem emprestimos nao ha nada para devolver
		if (nEmprestimos == 0) {
			println("Nao existem emprestimos registados.");
			return;
		}

		// 2. Le o ID do emprestimo que o utilizador quer concluir
		print("ID do emprestimo a concluir: ");
		int id = ler.nextInt();
		ler.nextLine(); // limpa o Enter que ficou no buffer

		// 3. Procura o emprestimo no array
		int pos = procurarEmprestimo(id);
		if (pos == -1) {
			println("Emprestimo nao encontrado!");
			return;
		}

		// 4. "e" e uma referencia para o mesmo objeto que esta no array (nao e uma copia)
		Emprestimo e = emprestimos[pos];
		if (e.estado == e.CONCLUIDO) {
			println("Este emprestimo ja foi concluido.");
			return;
		}

		// 5. Altera o estado e guarda no ficheiro
		e.estado = e.CONCLUIDO;
		guardarDados(ficheiroEmprestimos, emprestimos);
		libertarLivro(e.isbn13Livro); // o livro volta a ficar disponivel
		println("Livro devolvido! Emprestimo " + id + " concluido.");
	}

	// Devolve o proximo ID livre: o maior ID existente + 1 (ou 1 se nao houver emprestimos)
	private static int gerarIdEmprestimo() {
		int maior = 0; // com o array vazio, o primeiro ID sera 0 + 1 = 1
		for (int i = 0; i < nEmprestimos; i++) {
			if (emprestimos[i].EmprestimoId > maior) {
				maior = emprestimos[i].EmprestimoId; // guarda o maior ID visto ate agora
			}
		}
		return maior + 1;
	}

	// Remove um emprestimo do array (e do ficheiro), juntando os restantes sem deixar buracos
	private static void removerEmprestimo() {
		// 1. Sem emprestimos nao ha nada para remover
		if (nEmprestimos == 0) {
			println("Nao existem emprestimos registados.");
			return;
		}

		// 2. Le o ID e procura a posicao no array
		print("ID do emprestimo a remover: ");
		int id = ler.nextInt();
		ler.nextLine(); // limpa o Enter pendente

		int pos = procurarEmprestimo(id);
		if (pos == -1) {
			println("Emprestimo nao encontrado!");
			return;
		}

		// Se o emprestimo ainda estava ativo, o livro volta a ficar disponivel
		Emprestimo removido = emprestimos[pos];
		if (removido.estado == removido.ACTIVO) {
			libertarLivro(removido.isbn13Livro);
		}

		// 3. Puxa cada elemento seguinte uma posicao para tras, a comecar na posicao removida
		for (int i = pos; i < nEmprestimos - 1; i++) {
			emprestimos[i] = emprestimos[i + 1];
		}

		// 4. O ultimo elemento ficou repetido: apaga-o e diminui o contador
		emprestimos[nEmprestimos - 1] = null;
		nEmprestimos--;

		// 5. Guarda no ficheiro e avisa o utilizador
		guardarDados(ficheiroEmprestimos, emprestimos);
		println("Emprestimo " + id + " removido.");
	}


	// --------------------------------------------------------------------------------
	//Metodos utilitarios ja fornecidos
	// ------------------------------------------------------------------------------

	// carrega os dados dos livros para o array de livros
	private static void carregarDadosLivros() {

		livros = (Livro[]) FileUtils.lerFicheiro(ficheiroLivros); // carregar os livros em ficheiro

		// se o ficheiro nï¿½o for encontrado (livros==null) inicializar o array e o total de livros
		if (livros == null) {
			livros = new Livro[DBSIZE];
			nLivros = 0;
			return;
		}
		// se o ficheiro for encontrado ï¿½ necessï¿½rio saber quantos registos existem no array
		nLivros = 0;
		while (livros[nLivros] != null && nLivros < livros.length) nLivros++;
	}

	// ------------------------------------------------------------------------------
	// guarda os dados do array "dados" no ficheiro especificado
	// exemplo: guardarDados(ficheiroLivros,livros);
	//          guarda o array veiculos no ficheiro c:\\livros.data 
	private static void guardarDados(String ficheiro, Object[] dados) {
		FileUtils.guardarEmFicheiro(ficheiro, dados);
	}

	// ------------------------------------------------------------------------------


	// Formata Strings. Funï¿½ï¿½o ï¿½til para as listagens:
	// Parï¿½metros-> umaString: 	 string a formatar
	//				tamanho: 	 Tamanho que a string formatada deverï¿½ ter
	//				alinhamento: 'E' ->esquerda; 'D'-> direita; 'C'--> centro
	//				espacador: 	 caracter que preencherï¿½ os espaï¿½os adicionados
	//
	//Exemplo:      formatStr("Olï¿½", 10, 'D', '.');
	//resultado:    ".......Ola"
	private static String formatStr(String umaString, int tamanho, char alinhamento, char espacador) {
		int ts = umaString.length();
		for (int i = 0; i < Math.abs(tamanho - ts); i++) {
			if (alinhamento == 'E') umaString += espacador;
			else if (alinhamento == 'D') umaString = espacador + umaString;
			else if (alinhamento == 'C') {
				if (i % 2 != 0) umaString += espacador;
				else umaString = espacador + umaString;
			}
		}
		return umaString;
	}

	// ------------------------------------------------------------------------------

	// Aliases para System.out.print e System.out.println
	private static void println(String str) {
		System.out.println(str);
	}

	private static void print(String str) {
		System.out.print(str);
	}

	// imprime n linhas dem branco, especificadas por parï¿½metro de entrada
	// Parï¿½metros-> linhas: Nï¿½mero de linhas em branco a imprimir
	private static void printBlank(int linhas) {
		for (int i = 0; i < linhas; i++) System.out.println("");
	}

	// Limpa a consola. (Sï¿½ funciona na linha de comandos windows ou terminal linux
	private static void cls() {
		try {
			final String os = System.getProperty("os.name");
			if (os.contains("Windows")) {
				Runtime.getRuntime().exec("cls");
			} else {
				Runtime.getRuntime().exec("clear");
			}
		} catch (final Exception e) {

		}

	}

	// ------------------------------------------------------------------------------

	// Faz uma pausa e envia uma mensagem. Avanï¿½a quando o enter ï¿½ pressionado
	// Parï¿½metros-> msg: mensagem a enviar
	private static void pause(String msg) {
		System.out.println(msg);
		try {
			System.in.read();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
	// ------------------------------------------------------------------------------


