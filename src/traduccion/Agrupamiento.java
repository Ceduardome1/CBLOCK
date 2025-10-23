package traduccion;
import estructuras.Cola;
import intermedio.CodigoAL;
import intermedio.TiposCodAL;
import lexemas.*;

public class Agrupamiento {
	public static Cola<CodigoAL> tokensAgrupados;
	private static CodigoAL instAct;
	private static TiposCodAL tipoInst;
	private static Alfabeto tipoDato;
	private static Cola<Tokens> loteTokens;
	private static Cola<Tokens>.Nodo nodoAct;
	private static Tokens componente;
	private static Alfabeto token;
	
	public static void AgruparTokens( Cola<Tokens> tokensEntrada ) {
		tokensAgrupados = new Cola<CodigoAL>();
		loteTokens = new Cola<Tokens>();
		nodoAct = tokensEntrada.getInicio();
			do {
				componente = nodoAct.getDato();
				token = componente.getToken();
				EvaluaUltimoToken();
			} while( nodoAct!=null );
		Jerarquia.GeneraJerarquia( tokensAgrupados.getInicio() );
	}
	
	private static void AgruparBloqueTokens() {
		do {
			componente = nodoAct.getDato();
			token = componente.getToken();
				if ( EvaluaTipos() ) continue;
			loteTokens.Mete( componente );
			nodoAct=nodoAct.getSig();
		} while( token!=Alfabeto.FIN_GRUP );
		GuardaInstruccion();
		
		int iBloque=0;
		boolean seguir=true;
			do {
				componente = nodoAct.getDato();
				token = componente.getToken();
					switch( token ) {
						case IN_BLOQ: iBloque++; break;
						
						case FIN_BLOQ: 
							iBloque--; 
								if( iBloque==0 ) seguir=false; 
						break;
						
						case FIN_INST:
							if( iBloque==0 ) seguir=false;
						GuardaInstruccion();
						break;
						
						default: EvaluaUltimoToken(); continue;
					}
				nodoAct=nodoAct.getSig();
			} while( seguir );
			
		instAct = new CodigoAL( TiposCodAL.FIN_COND, null );
		tokensAgrupados.Mete(instAct);
	}
	
	private static void EvaluaUltimoToken() {
		if ( EvaluaTipos() ) return;
		switch( token ) {
			case IN_BLOQ: case FIN_BLOQ: break;
			
			case IN_COND:
				nodoAct=nodoAct.getSig();
				tipoInst = TiposCodAL.IN_COND;
				AgruparBloqueTokens();
			return;
			
			case FIN_INST:
				GuardaInstruccion();
			break;
			
			case ENTRADA:
				tipoInst = TiposCodAL.LEER;
				loteTokens.Mete( componente );
			break;
			
			case SALIDA:
				tipoInst = TiposCodAL.IMPRIMIR;
				loteTokens.Mete( componente );
			break;

			default: loteTokens.Mete( componente );	
		}
		nodoAct=nodoAct.getSig();
	}
	
	private static boolean EvaluaTipos() {
		if( componente.getTipoOperador() == Operadores.memIm ) {
			tipoDato = componente.getToken();
			tipoInst = TiposCodAL.ASIG;
			loteTokens.Mete( componente );	
			nodoAct=nodoAct.getSig();
			return true;
		}
		if( token == Alfabeto.REF ) {
			Atributo ref = ((Referencia)componente).getRef();
			tipoDato = ref.getToken();
				if( tipoInst==null )
					tipoInst = TiposCodAL.ASIG;
			loteTokens.Mete( componente );	
			nodoAct=nodoAct.getSig();
			return true;
		}
		return false;
	}	

	private static void GuardaInstruccion() {
		instAct = new CodigoAL( tipoInst, tipoDato );
		instAct.setArgumentos( loteTokens );
		tokensAgrupados.Mete(instAct);
		tipoInst=null; tipoDato=null;
		loteTokens = new Cola<Tokens>();
	}

}