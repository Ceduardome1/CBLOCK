package archivos;
import java.io.*;
import javax.swing.JFileChooser;

public class Secuencial {
public static String msg;
private static final String miExtension=".cblock";
private static File archivo=null;
private static FileWriter flujoSalida=null;
private static FileReader flujoEntrada=null;
private static BufferedReader bf =null;
private static JFileChooser fileChooser = new JFileChooser();

	private static File EligirArchivo() {
		File archivo=null;
		fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
		fileChooser.setDialogTitle("Leer archivo");
		int result = fileChooser.showOpenDialog(null); 
			if ( result == JFileChooser.APPROVE_OPTION ) {
				archivo = fileChooser.getSelectedFile();
					if( archivo==null ) return null;
				String nomArchivo = archivo.getName();
				int indicePunto = nomArchivo.lastIndexOf(".");
				
					if( indicePunto == -1 ) return null;
				String ext = nomArchivo.substring( indicePunto+1 );
					if( ! ( ext.equals("cblock") || ext.equals("txt") ) ) {
						msg="Extensión de archivo invalida.";
						return null;
					}

			} else if (result == JFileChooser.CANCEL_OPTION) {
				msg="Operación cancelada.";
				return null;
			}
			
		return archivo;
	}

	private static File ElegirGuardar() {
		File archivo=null;
		fileChooser.setDialogTitle("Guardar archivo");		
		int result = fileChooser.showSaveDialog(null); 
			if ( result == JFileChooser.APPROVE_OPTION ) {
				archivo = fileChooser.getSelectedFile();
				String nomArchivo = archivo.getName();

		            if (!nomArchivo.toLowerCase().endsWith( miExtension )) {
		                archivo = new File( archivo.getAbsolutePath() + miExtension );
		            }

			} else if (result == JFileChooser.CANCEL_OPTION) {
				msg="Operación cancelada.";
				return null;
			}
			
		return archivo;
	}
	
	public static String Leer() {
		archivo = EligirArchivo();
		if( archivo==null ) return null;
			try{
					if(!archivo.exists())
						throw new FileNotFoundException();	
				flujoEntrada=new FileReader( archivo );
				bf = new BufferedReader( flujoEntrada );
				
				String codigo="", linea;
					while( ( linea=bf.readLine() )!=null ) 
						codigo+=linea+'\n';
					
				return codigo;	
			}
			catch(FileNotFoundException fnfe) {
				msg="Archivo de entrada no encontrado.";
			}
			catch( IOException ioE) {
				msg="Error al establecer flujo de entrada.";
			}
			finally {
				try {
					flujoEntrada.close();
				}
				catch(NullPointerException npe) {
					msg+="\nRuta de flujo invalida.";
				}
				catch(IOException e) {
					msg+="\nError al cerrar el flujo.";
				}
			}
	
		return null;
	}
	
	public static boolean Guardar( String codigo ) {
		boolean exito=false;
			if( codigo.isEmpty() ) {
				msg="Texto vació.";
				return false;
			}
			
		archivo = ElegirGuardar();
		
			if( archivo==null ) return false;
			
			try{
				flujoSalida=new FileWriter( archivo );
				flujoSalida.write( codigo );
				
				msg="Archivo guardado con exito";
				exito=true;
			}
			catch( IOException ioE) {
				msg="Error al establecer flujo de entrada.";
			}
			finally {
				try {
					flujoSalida.close();
				}
				catch(NullPointerException npe) {
					exito=false;
					msg+="\nRuta de flujo invalida.";
				}
				catch(IOException e) {
					exito=false;
					msg+="\nError al cerrar el flujo.";
				}
			}
			
		return exito;
	}
	
}