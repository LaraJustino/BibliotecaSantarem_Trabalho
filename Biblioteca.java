package trabalhopratico;

import java.io.IOException;
import java.util.Scanner;

public class Biblioteca {
	private static final int DBSIZE=1000; 	// n�mero m�ximo de registos para os arrays
	private static Emprestimo[] emprestimos= new Emprestimo[DBSIZE];	// Array de Emprestimos
	private static Utilizador[] utilizadores= new Utilizador[DBSIZE];	// Array de Utilizadores
	private static Livro[] livros= new Livro[DBSIZE];		// Array de Livros
	private static int nLivros=0;	    // n�mero de livros no array de livros
	private static int nUtilizadores=0;	// n�mero de utilizadores no array de utilizadores 
	private static int nEmprestimos=0;  // numero de emprestimos no array de emprestimos
	private static String ficheiroLivros="src//nome_do_package//livros.data"; 	// nome do ficheiro dos livros
	private static String ficheiroEmprestimos="src//nome_do_package//emprestimos.data"; 	// nome do ficheiro dos emprestimos
	private static String ficheiroUtilizadores="src//nome_do_package//utilizadores.data"; 	// nome do ficheiro dos utilizadores
	
	// ANTEN��O: no caminho do ficheiro devem indicar o nome do packege que criou para o trabalho
	// em caso de problemas usar o caminho src//nome_do.ficheiro.data
	// Enquanto n�o forem criados os ficheiros, poder� aparecer uma mensagem de erro de leitura do ficheiro
	
	private static Scanner ler= new Scanner(System.in); 
	

	public static void main(String[] args) {
		 
		carregarDadosLivros(); // Carregar dados dos Livros
		 
		
		//Completar
		 
		ler.close();
	}
	
	
	
	
	
	
	
	
	// --------------------------------------------------------------------------------
	//Metodos utilitarios ja fornecidos
	// ------------------------------------------------------------------------------
	
	// carrega os dados dos livros para o array de livros
	private static void carregarDadosLivros(){
		
		livros=(Livro[])FileUtils.lerFicheiro(ficheiroLivros); // carregar os livros em ficheiro
	    
		// se o ficheiro n�o for encontrado (livros==null) inicializar o array e o total de livros
		if(livros==null){
			livros= new Livro[DBSIZE];
			nLivros=0;
			return;
		}
		// se o ficheiro for encontrado � necess�rio saber quantos registos existem no array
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
	
	  

	// Formata Strings. Fun��o �til para as listagens:
	// Par�metros-> umaString: 	 string a formatar
	//				tamanho: 	 Tamanho que a string formatada dever� ter
	//				alinhamento: 'E' ->esquerda; 'D'-> direita; 'C'--> centro
	//				espacador: 	 caracter que preencher� os espa�os adicionados
	//
	//Exemplo:      formatStr("Ol�", 10, 'D', '.');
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
	
	// imprime n linhas dem branco, especificadas por par�metro de entrada
	// Par�metros-> linhas: N�mero de linhas em branco a imprimir
	private static void printBlank(int linhas){for(int i=0; i<linhas; i++)System.out.println("");}
	
	// Limpa a consola. (S� funciona na linha de comandos windows ou terminal linux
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
	
	// Faz uma pausa e envia uma mensagem. Avan�a quando o enter � pressionado
	// Par�metros-> msg: mensagem a enviar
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
 
