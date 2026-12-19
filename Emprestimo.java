package trabalhopratico;

import java.io.Serializable;

public class Emprestimo implements Serializable {
	public final int ACTIVO =0;
	public final int CONCLUIDO =1;
	public final String descEstado[]={"Ativo","Concluído"}; //Descição dos estados
	
	public int EmprestimoId;		// Id do Emprestimo
	public int utilizadorId;		// Id do utilizador
	public String dataEmprestimo;	// data do Emprestimo
	public String dataEntrega;		// //data estipulada para entrega
    public long isbn13Livro;        //Id do Livro
    public int estado;				// codigo do estado
}
  
