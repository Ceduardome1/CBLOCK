package gramatica;

import compilador.Sintactico;
import lexemas.Alfabeto;
import lexemas.CompilException;

public class Programa {
	public static boolean Inicio() throws CompilException {
			if( !Sintactico.ValidaEsperado( Alfabeto.IN_BLOQ ) ) return false;
		Sintactico.sigToken();
		
			if( !Instruccion.Inicio() ) Sintactico.excepcionGramatical();

			do {
				Sintactico.sigToken();
			} while( Instruccion.Inicio() );
		
			if( !Sintactico.ValidaEsperado( Alfabeto.FIN_BLOQ ) ) return true;
		
			if( Sintactico.nodoAct.getSig()==null ) return true;
		
		Sintactico.excepcionGramatical();
		return false;
	}
}
