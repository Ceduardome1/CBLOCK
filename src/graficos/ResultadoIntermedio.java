package graficos;
import java.awt.GridLayout;
import javax.swing.JPanel;

import binario.InstruccionLL;
import estructuras.Cola;
import intermedio.Seccion;

public class ResultadoIntermedio extends JPanel {
	private static final long serialVersionUID = 1L;

	public ResultadoIntermedio( Cola<Seccion> secciones ) {
		super();
		HazInterfaz( secciones );
	} 
	
	private void HazInterfaz( Cola<Seccion> secciones ){
		setLayout( new GridLayout( 1, 0) );
		Cola<Seccion>.Nodo nodoSex = secciones.getInicio();	
		nodoSex = secciones.getInicio();
			for (; nodoSex!=null; nodoSex=nodoSex.getSig() ) {
				String encabezadosIL [] = { "INSTRUCCION" };
				String renglonesIL[] = {""};
				Tabla tablaInterm = new Tabla( encabezadosIL, nodoSex.getDato().getTipo().toString(), Formato.colorFondoTitulo, Formato.colorFondoContenido );
		
				Cola< InstruccionLL > instrucciones = nodoSex.getDato().getInstrucciones();
				Cola< InstruccionLL >.Nodo nodoInst = instrucciones.getInicio();
					for( ; nodoInst!=null; nodoInst = nodoInst.getSig() ) {
						InstruccionLL inst = nodoInst.getDato();
						renglonesIL[0]=inst.toString();
							if( !renglonesIL[0].isEmpty())
								tablaInterm.agregaRenglon( renglonesIL );
					}
				add( tablaInterm );
			}
	}
}