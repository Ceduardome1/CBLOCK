package graficos;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class Tabla extends JPanel implements Formato{
	private static final long serialVersionUID = 1L;
	private JTable tabla;
	private JLabel etiqDescripcion;
    private DefaultTableModel modeloTabla;
    private JScrollPane scrollTabla;
    
		public Tabla( String[] titulos, String descripcion, Color colorEncabezado, Color colorFondo ) {
			   HazInterfaz( titulos, colorFondo, colorEncabezado );
		       AgregaEncabezado( descripcion ) ;
		       AgregaScroll();
		}

		public Tabla( String[] titulos, Color colorEncabezado, Color colorFondo ) {
			   HazInterfaz( titulos, colorFondo, colorEncabezado );
		       AgregaScroll();
		}

private GridBagConstraints gbc;

		private void HazInterfaz( String[] titulos, Color colorFondo, Color colorEncabezado ) {
			 setLayout( new GridBagLayout() );
			 setBackground( colorFondo );
			 modeloTabla = new DefaultTableModel(titulos, 0);
		     tabla = new JTable(modeloTabla);
		     inTabla( colorEncabezado );
		    
			 gbc = new GridBagConstraints();
			 gbc.fill = GridBagConstraints.BOTH;
			 gbc.anchor = GridBagConstraints.CENTER;
			 gbc.insets = new Insets(pxMargen,pxMargen,0,pxMargen);
		}
		
		private void AgregaEncabezado( String descripcion ) {
			   etiqDescripcion = new JLabel( descripcion );
			   etiqDescripcion.setFont( fontTitulo );
			   etiqDescripcion.setBackground( colorFondoTitulo );
			   etiqDescripcion.setForeground( colorLetraTitulo );
			   etiqDescripcion.setBorder( bordeContenedor );
			   etiqDescripcion.setOpaque(true);
			   etiqDescripcion.setHorizontalAlignment(SwingConstants.CENTER);
			   
			   gbc.gridx = 0; gbc.gridy = 0;
			   gbc.weightx = 1; gbc.weighty=1;
		       add(   etiqDescripcion,  gbc );
		}
		private void AgregaScroll() {
			   scrollTabla = new JScrollPane(tabla);
		       scrollTabla.setHorizontalScrollBarPolicy( JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED );
		       scrollTabla.setBorder( bordeContenedor );
		       scrollTabla.getViewport().setBackground( Color.WHITE );
		       
		       gbc.insets = new Insets(pxMargen,pxMargen,pxMargen,pxMargen);
		       gbc.gridx = 0; gbc.gridy = 1;
			   gbc.weightx = 1; gbc.weighty=9;
		       add( scrollTabla, gbc );  
		}
		
	    private void inTabla( Color colorEncabezado ) {
	        JTableHeader encabezado = tabla.getTableHeader();
	        encabezado.setPreferredSize(new Dimension(encabezado.getWidth(), 35));
	        encabezado.setFont( fontSubtitulo );
	        encabezado.setBackground(  colorEncabezado ); 
	        encabezado.setForeground( colorLetraSubtitulo );
	        DefaultTableCellRenderer renderer = (DefaultTableCellRenderer) encabezado.getDefaultRenderer();
	        renderer.setHorizontalAlignment(SwingConstants.CENTER);
	        //renderer.setFont( fontSubtitulo );
	        renderer = new DefaultTableCellRenderer();    
	    //FORMATO RENGLONES:
		    tabla.setRowHeight(30);
		    tabla.setFont( fontContenido );
		    tabla.setForeground( colorLetraContenido );
		    tabla.setBackground( colorFondoContenido );
		//CENTRAR COLUMNAS:
		    renderer.setHorizontalAlignment(SwingConstants.CENTER); 
		    tabla.setDefaultRenderer(Object.class, renderer);
	    }
	    
	    public void agregaRenglon(String[] renglon) {
	    		modeloTabla.addRow(renglon);
	    }
	    
	    public void reiniciar() {
	    	modeloTabla.setRowCount(0);
	    }
}
