/*
 * ID: 22170724.
 * ALUMNO: MEZA ESCOBAR CÉSAR EDUARDO
 * DOCENTE: DR.CLEMENTE GARCIA GERARDO.
 * ENTREGA: 24/02/25. 
 * DESCRIPCION: RUTINAS DE INTERFACES.
 */
package rutinas;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class Ventanas {
	
	public static void MensajeError( String msg ) {
		JOptionPane.showMessageDialog( null, msg, "Error", JOptionPane.ERROR_MESSAGE);
	}
	
	public static void Mensaje( String titulo, String msg ) {
		JOptionPane.showMessageDialog( null, msg, titulo, JOptionPane.INFORMATION_MESSAGE);
	}
	
	public static int Confirmacion( String msg ) {
		return JOptionPane.showConfirmDialog( null, msg );
	}
	
	public static ImageIcon AjustarImagen(ImageIcon ico,int ancho,int alto) {
			if( ico==null || ancho * alto < 1 ) return null;
		ImageIcon tmpIcon = new ImageIcon( ico.getImage().getScaledInstance(ancho,
				alto, Image.SCALE_SMOOTH));//SCALE_DEFAULT
		return tmpIcon;
	}
}
