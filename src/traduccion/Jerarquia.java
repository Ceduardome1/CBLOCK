package traduccion;
import estructuras.Cola;
import estructuras.Pila;
import intermedio.CodigoAL;
import intermedio.TiposCodAL;
import lexemas.Alfabeto;
import lexemas.Tokens;

public class Jerarquia {
	private static Cola<Tokens> salida;
	private static CodigoAL instAct;
	private static Cola<Tokens>.Nodo nodoTokAct;
	private static Cola<CodigoAL>.Nodo nodoInstAct;
	
	public static void GeneraJerarquia( Cola<CodigoAL>.Nodo tokensEntrada ) {
		nodoInstAct = tokensEntrada;
			do {
				instAct =  nodoInstAct.getDato();
					if( instAct.getTipoInst() == TiposCodAL.ASIG 
					&&  Alfabeto.esValorNum( instAct.getTipoDato() ) ) OrdenaOperacion();
					
				nodoInstAct = nodoInstAct.getSig();
			} while( nodoInstAct!=null );
	}
	
private static Pila<Tokens> operadores;
private static Tokens componenteAct;
private static Alfabeto tokenAct, ultimOp;
private static boolean esOperador;

	private static void OrdenaOperacion() {
		salida = instAct.getArgumentos();
		nodoTokAct = salida.getInicio();
		ReiniciaEstructuras();
		esOperador = false; ultimOp=null;
			while( nodoTokAct!=null ) {
				componenteAct=nodoTokAct.getDato();
				tokenAct=componenteAct.getToken();
				IdentificaJerarquia();
				nodoTokAct = nodoTokAct.getSig();
			} 
			while( operadores.getInicio()!=null ) //<-OPERADORES FINALES
				salida.Mete( operadores.Saca() );
		instAct.setArgumentos( salida );
		instAct.setTipoInstruccion( TiposCodAL.ARIT );
	}
	
	private static void IdentificaJerarquia() {
			if( esOperador ) {
					//TRASPASA ELEMENTOS HASTA ENCONTRAR UNO DE MENOR O IGUAL PRECEDENCIA:
						while( ultimOp!= null && !Alfabeto.esMayorJerarquia( tokenAct, ultimOp ) ) {
							salida.Mete( operadores.Saca() );
							ultimOp = ( operadores.getInicio() ==null )? null : operadores.getInicio().getDato().getToken();
						} 
				ultimOp = tokenAct;
				operadores.Mete( componenteAct );
			} else salida.Mete( componenteAct );
		esOperador = !esOperador;
	}
	
	private static void ReiniciaEstructuras() {
		salida = new Cola<Tokens>();
		operadores = new Pila<Tokens>();
	}
}
