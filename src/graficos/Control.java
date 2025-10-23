package graficos;
import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.text.BadLocationException;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.Style;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;

public class Control extends JPanel implements Formato {
	private static final long serialVersionUID = 1L;
	private static int iter, iter1;
	private static JPanel panel;
	private JPanel controles;
	private static GridBagConstraints gbc;
	private JButton botones[];
	private JTextPane salidaTxt;
	private static JLabel label;

	public Control() {
		setLayout( new GridLayout(1,4) );
		botones= new JButton[7];
		gbc = new GridBagConstraints();
	    gbc.fill = GridBagConstraints.BOTH;
	    gbc.anchor = GridBagConstraints.CENTER;
		acomodaComps();
	}	

	private void acomodaComps() {	
	//SALIDA DE TEXTO:
		panel = new JPanel( new GridBagLayout() );
		panel.setBorder( bordeContenedor );
		gbc.gridx = 0; gbc.gridy = 0;
		gbc.weightx = 1; gbc.weighty=1;
		label = new JLabel("MENSAJES:");
		label.setFont( fontBoton );
		label.setBackground( null );
		label.setOpaque(true);
		label.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(label, gbc);
		gbc.gridy = 1;
		gbc.weighty=10;
		gbc.insets = new Insets(pxMargen, pxMargen, pxMargen, pxMargen);
		salidaTxt = new JTextPane();
		salidaTxt.setFont( fontTitulo );
		salidaTxt.setEditable(false);
		StyledDocument doc = salidaTxt.getStyledDocument();
		SimpleAttributeSet center = new SimpleAttributeSet();
		StyleConstants.setAlignment(center, StyleConstants.ALIGN_CENTER);
		doc.setParagraphAttributes(0, doc.getLength(), center, false);
		panel.add( new JScrollPane(salidaTxt), gbc );
		add(panel);
	
    //BOTONES 
		panel = new JPanel ( new GridLayout(1,2) );
		String etiqs[][] = { 
			{"Lexico", "Sintactico", "Semantico" }, 
			{"Intermedio", "Maquina"},
			{"Reiniciar", "Salir" } 
		};
		int iBoton; gbc.weightx=1; gbc.weighty=1;
			for(iter1=0, iBoton=0; iter1<etiqs.length; iter1++) { 
				JPanel panelAux = new JPanel ( new GridLayout( etiqs[iter1].length, 1 ) ); //2,0
				controles = new JPanel( new GridBagLayout() );
				controles.setBorder( bordeContenedor );
					for(iter=0; iter<etiqs[iter1].length; iter++, iBoton++) {
						gbc.gridx = iter1;
						gbc.gridy = iter;
						botones[iBoton] = new JButton(etiqs[iter1][iter]);
						botones[iBoton].setFont( fontBoton );		
						controles.add( botones[iBoton], gbc );
						panelAux.add(controles);
						controles = new JPanel( new GridBagLayout() );
						controles.setBorder( bordeContenedor );
					}
				panel.add(panelAux);
			}
		add(panel);	
	}
	
	public JButton[] getBotones() {
		return botones;
	}
	
	public JTextPane getSalida() {
		return salidaTxt;
	}
	
	public void CambiaColorSalida(Color color, String txt ) {
	    StyledDocument doc = salidaTxt.getStyledDocument();
	    Style estilo = salidaTxt.addStyle(null, null);
	    StyleConstants.setForeground(estilo, color);
		    try {
		        doc.remove(0, doc.getLength());
		        doc.insertString(0, txt, estilo);
		    } catch (BadLocationException e) {
		        e.printStackTrace();
		    }
	}
	
//IMPLEMENTACION:
	public static void main(String args[]) {
		  SwingUtilities.invokeLater(() -> {
				JFrame frame = new JFrame("Control");
				Control panel = new Control();
				frame.setVisible(true);
				frame.add(panel);
				frame.pack();
		  });
	}
}
