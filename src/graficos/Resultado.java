package graficos;
import java.awt.*;
import javax.swing.*;

import binario.InstruccionLL;
import estructuras.Cola;
import intermedio.*;
public class Resultado extends JPanel implements Formato {
	private static final long serialVersionUID = 1L;
	
	public Resultado( Cola<Seccion> secciones ) {
		super();
		HazInterfaz( secciones );
	} 
	
	private void HazInterfaz( Cola<Seccion> secciones ){
		setLayout( new GridLayout( 0, 1) );
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.fill = GridBagConstraints.BOTH;
		gbc.anchor = GridBagConstraints.CENTER;
		gbc.insets = new Insets(pxMargen,pxMargen,0,pxMargen);
		gbc.gridy = 0; gbc.weighty=1;
		
		Cola<Seccion>.Nodo nodoSex = secciones.getInicio();	
		nodoSex = secciones.getInicio();
			for (; nodoSex!=null; nodoSex=nodoSex.getSig() ) {
				JPanel panelInterm = new JPanel ( new GridLayout(0,1) );
				JPanel panelTraduccion = new JPanel ( new GridLayout(0,1) );
				String encabezadosIL [] = { "INSTRUCCION" };
				String renglonesIL[] = {""};
				TablaDinamica tablaInterm = new TablaDinamica( encabezadosIL, nodoSex.getDato().getTipo().toString(), Formato.colorFondoTitulo, Formato.colorFondoContenido );
				
				String encabezadosLLBin [] = {"DIRECCIÓN", "BINARIO"};
				String encabezadosLLHex [] = {"DIRECCIÓN", "HEXADECIMAL"};
				String renglonesBin[] = {"",""};
				String renglonesHex[] = {"",""};
				TablaDinamica tablaBin = new TablaDinamica( encabezadosLLBin, Formato.colorFondoTitulo, Formato.colorFondoContenido );
				TablaDinamica tablaHex = new TablaDinamica( encabezadosLLHex, Formato.colorFondoTitulo, Formato.colorFondoContenido );
				new TablasLigadas( new JTable[] { tablaInterm.getTabla(), tablaBin.getTabla(), tablaHex.getTabla() } );
				
				Cola< InstruccionLL > instrucciones = nodoSex.getDato().getInstrucciones();
				Cola< InstruccionLL >.Nodo nodoInst = instrucciones.getInicio();
					
					for( ; nodoInst!=null; nodoInst = nodoInst.getSig() ) {
						InstruccionLL inst = nodoInst.getDato();
						String codInterm = inst.toString();
							
						renglonesIL[0]=codInterm;
						renglonesHex[0] = inst.getDirHex();
						renglonesHex[1] = inst.getHex();
						
						renglonesBin[0] = inst.getDirBin();
						renglonesBin[1] = inst.getBin();
					
						tablaHex.agregaRenglon( renglonesHex );
						tablaBin.agregaRenglon( renglonesBin );
							if( !codInterm.isEmpty() )
								tablaInterm.agregaRenglon( renglonesIL );
					}
				panelInterm.add( tablaInterm );
				panelTraduccion.add( tablaBin );
				panelTraduccion.add( tablaHex );
				
				JPanel panelRes = new JPanel ( new GridBagLayout() );
				gbc.gridx = 0; gbc.weightx = 1;
				panelRes.add( panelInterm, gbc );
				
				gbc.gridx = 1; gbc.weightx = 3;
				panelRes.add( panelTraduccion, gbc );
				add(  panelRes );
			}
			
	}
	
}