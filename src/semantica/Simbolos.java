package semantica;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import compilador.Semantico;
import lexemas.*;

public class Simbolos {
	public static HashMap<String, Atributo> tablaSimbolos;
	public static Atributo variableAct;
	
		public static void Inicializa() {
			tablaSimbolos = new HashMap< String , Atributo >();
			idBloques = new Vector<Integer>(); idBloques.add(0);
			nivBloque=0; maxNivBloque=0; iBloque=0; 
		}
		
		public static void AgregaSimbolo( Tokens comp ) throws CompilException {
				if( ( variableAct = BuscaSimbolo( comp ) ) != null ) Semantico.excepcionDefinicion( comp, variableAct );
			variableAct = new Atributo( (Token) comp, Definiciones.tipoDato, nivBloque, iBloque );
			tablaSimbolos.put( variableAct.getClave(), variableAct );
		}
		
		public static Atributo BuscaSimbolo( Tokens comp ) {
			String id = comp.getLexema();
			//BUSCA COINCIDENCIAS EN BLOQUES INFERIORES:
				for( int contBloque = nivBloque; contBloque>0; contBloque-- ) {
					String pref = contBloque+""+idBloques.get( contBloque );
					Atributo atributo = tablaSimbolos.get(pref+id);
						if( atributo != null ) return atributo;
				}
			return null;
		}
	
//IDENTIFICAR NUMERICAMENTE A CADA BLOQUE DE INSTRUCCIONES.
	private static Vector< Integer > idBloques;
	private static int nivBloque, iBloque, maxNivBloque;
	
			public static void IncBloque() {
				nivBloque++; 
					if( nivBloque > maxNivBloque) {
						iBloque=0;
						idBloques.add( iBloque );
						maxNivBloque++;
					}
					else {
						iBloque = idBloques.get( nivBloque ) + 1;
						idBloques.set( nivBloque, iBloque );
					}
			}
			
			public static void DecBloque() {
				nivBloque--;
				iBloque = idBloques.get( nivBloque );
			}
	
			public static void setVariablesLocales() {
				int idBloque = idBloques.get( maxNivBloque );
					for(Map.Entry<String, Atributo> nodo: tablaSimbolos.entrySet()) {
						Atributo atrib = nodo.getValue();
							if ( atrib.getNivelBloque() == maxNivBloque 
							&& atrib.getIBloque()<=idBloque) atrib.setAmbitoLocal();
					}
			}
}