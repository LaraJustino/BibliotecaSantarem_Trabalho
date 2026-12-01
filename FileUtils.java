package trabalhopratico;
import java.awt.Toolkit;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import javax.swing.*;
 
public class FileUtils {
	public static Object[] lerFicheiro(String caminhoParaFicheiro){
		 
		Object dados[]=null;;
		try {
			FileInputStream fileIn = new FileInputStream(caminhoParaFicheiro);
			ObjectInputStream objectIn = new ObjectInputStream(fileIn);

			dados = (Object[])objectIn.readObject();
			objectIn.available();
			objectIn.close();
				 
		}catch(IOException | ClassNotFoundException e ){
			 
			 showMessageDialog("Erro ao abrir o ficheiro: " +e.getMessage());
		}
	
		return dados;
	}
	
	public static boolean guardarEmFicheiro(String caminhoParaFicheiro, Object[] dados){
		boolean sucesso=false;
		try {
			ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(caminhoParaFicheiro));
			out.writeObject(dados);
			out.close();
			sucesso=true;
		}catch(IOException e ){
			 showMessageDialog("Erro ao guardar o ficheiro: " +e.getMessage());
			 sucesso=false;
		}
		return sucesso;
	}
	
	private static void showMessageDialog(String text){
		JDialog md= new JDialog();
		JLabel msg= new JLabel();
		md.setBounds(0, 0, 200, 120);
		md.setLocation((Toolkit.getDefaultToolkit().getScreenSize().width)/2 - md.getWidth()/2, (Toolkit.getDefaultToolkit().getScreenSize().height)/2 - md.getHeight()/2);
		msg.setHorizontalAlignment(JLabel.CENTER); 
		msg.setText(text);
		Box.createHorizontalGlue();
		md.add(msg);
		md.setVisible(true);
		
	}

}
