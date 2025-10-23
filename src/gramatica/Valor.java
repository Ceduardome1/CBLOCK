package gramatica;
import compilador.Sintactico;
import lexemas.Alfabeto;
import lexemas.CompilException;

public class Valor {
	
	public static boolean esValor() throws CompilException {
			if( Alfabeto.esValor( Sintactico.token ) ) return true;
		Sintactico.excepcionEsperado( "Valor" );
		return false;
	}

}
