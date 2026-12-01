package trabalhopratico;

import java.io.Serializable;

public class Livro implements Serializable {
	public final byte DISPONIVEL=0;
	public final byte SERVICO=1;
	public final byte EM_MANUTENCAO=2;
	public final byte INDISPONIVEL=3;
	public final String descEstado[]={"Dispon�vel","Em Servi�o","Em Manuten��o","Desativado"};
	
    public long isbn13=0;
	public String titulo="";
	public String autores="";
	public String editora="";
    public int ano=0;
    public int edicao=0;
	public String idioma="";
	public String assunto="";
    public int paginas=0;
    public int andar=0;
    public int estante=0;
    public int prateleira=0;
    public int estado=INDISPONIVEL;
	public String comentarios="";
}
 
