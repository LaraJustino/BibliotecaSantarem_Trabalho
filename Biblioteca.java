package trabalhopratico;

import java.io.IOException;
import java.util.Scanner;

public class Biblioteca {
public class Biblioteca {
	private static final int DBSIZE=1000; 	// número máximo de registos para os arrays
	private static Emprestimo[] emprestimos= new Emprestimo[DBSIZE];	// Array de Emprestimos
	private static Utilizador[] utilizadores= new Utilizador[DBSIZE];	// Array de Utilizadores
	private static Livro[] livros= new Livro[DBSIZE];		// Array de Livros
	private static int nLivros=0;	    // número de livros no array de livros
	private static int nUtilizadores=0;	// número de utilizadores no array de utilizadores 
	private static int nEmprestimos=0;  // numero de emprestimos no array de emprestimos
	private static String ficheiroLivros="src//nome_do_package//livros.data"; 	// nome do ficheiro dos livros
	private static String ficheiroEmprestimos="src//nome_do_package//emprestimos.data"; 	// nome do ficheiro dos emprestimos
	private static String ficheiroUtilizadores="src//nome_do_package//utilizadores.data"; 	// nome do ficheiro dos utilizadores
	
	// ANTENÇÂO: no caminho do ficheiro devem indicar o nome do packege que criou para o trabalho
	// em caso de problemas usar o caminho src//nome_do.ficheiro.data
	// Enquanto não forem criados os ficheiros, poderá aparecer uma mensagem de erro de leitura do ficheiro
	
	private static Scanner ler= new Scanner(System.in); 
	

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
		while (emprestimos[nEmprestimos] != null && nEmprestimos < emprestimos.length) {
			nEmprestimos++;
		}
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
			println("0 - Voltar");
			print("Escolha uma opcao: "); // print(...) mantem o cursor na mesma linha

			opcao = ler.nextInt(); // Le o número inteiro colocado pelo utilizador
			ler.nextLine(); // Limpa o '\n' (Enter) que ficou no buffer depois do nextInt()

			// Seleciona a ação conforme o valor de "opcao"
			switch (opcao) {
				case 1:
					println("-> Registar Emprestimo (a implementar a seguir)");
					break; // Impede que a execucao continue para o case 2
				case 2:
					println("-> Devolver Livro (a implementar depois)");
					break;
				case 3:
					println("-> Listar Emprestimos (a implementar depois)");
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

		print("Data de emprestimo: ");
		String dataEmp = ler.nextLine();

		print("Data prevista de entrega: ");
		String dataEnt = ler.nextLine();

		// 3. Cria o objeto Emprestimo e preenche os respetivos campos
		Emprestimo novo = new Emprestimo();
		novo.EmprestimoId = nEmprestimos + 1; // Atribui um ID sequencial simples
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
		println("Emprestimo registado com sucesso! ID: " + novo.EmprestimoId);
	}
	
	
	
	
	
	// --------------------------------------------------------------------------------
	//Metodos utilitarios ja fornecidos
	// ------------------------------------------------------------------------------
	
	// carrega os dados dos livros para o array de livros
	private static void carregarDadosLivros(){
		
		livros=(Livro[])FileUtils.lerFicheiro(ficheiroLivros); // carregar os livros em ficheiro
	    
		// se o ficheiro não for encontrado (livros==null) inicializar o array e o total de livros
		if(livros==null){
			livros= new Livro[DBSIZE];
			nLivros=0;
			return;
		}
		// se o ficheiro for encontrado é necessário saber quantos registos existem no array
		nLivros=0;  
		while(livros[nLivros]!=null && nLivros<livros.length)nLivros++;
	}
	
	// ------------------------------------------------------------------------------
	// guarda os dados do array "dados" no ficheiro especificado
	// exemplo: guardarDados(ficheiroLivros,livros);
	//          guarda o array veiculos no ficheiro c:\\livros.data 
	private static void guardarDados(String ficheiro,Object[] dados){
		FileUtils.guardarEmFicheiro(ficheiro,dados);
	}
	
	// ------------------------------------------------------------------------------
	
	  

	// Formata Strings. Função útil para as listagens:
	// Parâmetros-> umaString: 	 string a formatar
	//				tamanho: 	 Tamanho que a string formatada deverá ter
	//				alinhamento: 'E' ->esquerda; 'D'-> direita; 'C'--> centro
	//				espacador: 	 caracter que preencherá os espaços adicionados
	//
	//Exemplo:      formatStr("Olá", 10, 'D', '.');
	//resultado:    ".......Ola"
	private static String formatStr(String umaString, int tamanho, char alinhamento,char espacador){
		int ts= umaString.length();
		for(int i=0; i< Math.abs(tamanho-ts);i++){
			if(alinhamento=='E')umaString+=espacador;
			else if(alinhamento=='D') umaString=espacador+umaString;
			else if(alinhamento=='C'){
				if(i%2!=0) umaString+=espacador;
				else umaString=espacador+umaString;
			}
		}
		return umaString;
	}
	
	// ------------------------------------------------------------------------------

	// Aliases para System.out.print e System.out.println
	private static void println(String str){System.out.println(str);}
	private static void print(String str){System.out.print(str);}
	
	// imprime n linhas dem branco, especificadas por parâmetro de entrada
	// Parâmetros-> linhas: Número de linhas em branco a imprimir
	private static void printBlank(int linhas){for(int i=0; i<linhas; i++)System.out.println("");}
	
	// Limpa a consola. (Só funciona na linha de comandos windows ou terminal linux
	private static void cls(){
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
	
	// Faz uma pausa e envia uma mensagem. Avança quando o enter é pressionado
	// Parâmetros-> msg: mensagem a enviar
	private static void pause(String msg){
		System.out.println(msg);
		try {
			System.in.read();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	// ------------------------------------------------------------------------------
  
}



package trabalhopratico;

import java.io.IOException;
import java.util.Scanner;

public class Biblioteca {
public class Biblioteca {
	private static final int DBSIZE=1000; 	// número máximo de registos para os arrays
	private static Emprestimo[] emprestimos= new Emprestimo[DBSIZE];	// Array de Emprestimos
	private static Utilizador[] utilizadores= new Utilizador[DBSIZE];	// Array de Utilizadores
	private static Livro[] livros= new Livro[DBSIZE];		// Array de Livros
	private static int nLivros=0;	    // número de livros no array de livros
	private static int nUtilizadores=0;	// número de utilizadores no array de utilizadores
	private static int nEmprestimos=0;  // numero de emprestimos no array de emprestimos
	private static String ficheiroLivros="src//nome_do_package//livros.data"; 	// nome do ficheiro dos livros
	private static String ficheiroEmprestimos="src//nome_do_package//emprestimos.data"; 	// nome do ficheiro dos emprestimos
	private static String ficheiroUtilizadores="src//nome_do_package//utilizadores.data"; 	// nome do ficheiro dos utilizadores

	// ANTENÇÂO: no caminho do ficheiro devem indicar o nome do packege que criou para o trabalho
	// em caso de problemas usar o caminho src//nome_do.ficheiro.data
	// Enquanto não forem criados os ficheiros, poderá aparecer uma mensagem de erro de leitura do ficheiro

	private static Scanner ler= new Scanner(System.in);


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
		while (emprestimos[nEmprestimos] != null && nEmprestimos < emprestimos.length) {
			nEmprestimos++;
		}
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
			println("0 - Voltar");
			print("Escolha uma opcao: "); // print(...) mantem o cursor na mesma linha

			opcao = ler.nextInt(); // Le o número inteiro colocado pelo utilizador
			ler.nextLine(); // Limpa o '\n' (Enter) que ficou no buffer depois do nextInt()

			// Seleciona a ação conforme o valor de "opcao"
			switch (opcao) {
				case 1:
					println("-> Registar Emprestimo (a implementar a seguir)");
					break; // Impede que a execucao continue para o case 2
				case 2:
					println("-> Devolver Livro (a implementar depois)");
					break;
				case 3:
					println("-> Listar Emprestimos (a implementar depois)");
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

		print("Data de emprestimo: ");
		String dataEmp = ler.nextLine();

		print("Data prevista de entrega: ");
		String dataEnt = ler.nextLine();

		// 3. Cria o objeto Emprestimo e preenche os respetivos campos
		Emprestimo novo = new Emprestimo();
		novo.EmprestimoId = nEmprestimos + 1; // Atribui um ID sequencial simples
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
		println("Emprestimo registado com sucesso! ID: " + novo.EmprestimoId);
	}





	// --------------------------------------------------------------------------------
	//Metodos utilitarios ja fornecidos
	// ------------------------------------------------------------------------------

	// carrega os dados dos livros para o array de livros
	private static void carregarDadosLivros(){

		livros=(Livro[])FileUtils.lerFicheiro(ficheiroLivros); // carregar os livros em ficheiro

		// se o ficheiro não for encontrado (livros==null) inicializar o array e o total de livros
		if(livros==null){
			livros= new Livro[DBSIZE];
			nLivros=0;
			return;
		}
		// se o ficheiro for encontrado é necessário saber quantos registos existem no array
		nLivros=0;
		while(livros[nLivros]!=null && nLivros<livros.length)nLivros++;
	}

	// ------------------------------------------------------------------------------
	// guarda os dados do array "dados" no ficheiro especificado
	// exemplo: guardarDados(ficheiroLivros,livros);
	//          guarda o array veiculos no ficheiro c:\\livros.data
	private static void guardarDados(String ficheiro,Object[] dados){
		FileUtils.guardarEmFicheiro(ficheiro,dados);
	}

	// ------------------------------------------------------------------------------



	// Formata Strings. Função útil para as listagens:
	// Parâmetros-> umaString: 	 string a formatar
	//				tamanho: 	 Tamanho que a string formatada deverá ter
	//				alinhamento: 'E' ->esquerda; 'D'-> direita; 'C'--> centro
	//				espacador: 	 caracter que preencherá os espaços adicionados
	//
	//Exemplo:      formatStr("Olá", 10, 'D', '.');
	//resultado:    ".......Ola"
	private static String formatStr(String umaString, int tamanho, char alinhamento,char espacador){
		int ts= umaString.length();
		for(int i=0; i< Math.abs(tamanho-ts);i++){
			if(alinhamento=='E')umaString+=espacador;
			else if(alinhamento=='D') umaString=espacador+umaString;
			else if(alinhamento=='C'){
				if(i%2!=0) umaString+=espacador;
				else umaString=espacador+umaString;
			}
		}
		return umaString;
	}

	// ------------------------------------------------------------------------------

	// Aliases para System.out.print e System.out.println
	private static void println(String str){System.out.println(str);}
	private static void print(String str){System.out.print(str);}

	// imprime n linhas dem branco, especificadas por parâmetro de entrada
	// Parâmetros-> linhas: Número de linhas em branco a imprimir
	private static void printBlank(int linhas){for(int i=0; i<linhas; i++)System.out.println("");}

	// Limpa a consola. (Só funciona na linha de comandos windows ou terminal linux
	private static void cls(){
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

	// Faz uma pausa e envia uma mensagem. Avança quando o enter é pressionado
	// Parâmetros-> msg: mensagem a enviar
	private static void pause(String msg){
		System.out.println(msg);
		try {
			System.in.read();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	// ------------------------------------------------------------------------------

}



