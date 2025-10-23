package gramatica;
import compilador.Sintactico;
import lexemas.Alfabeto;
import lexemas.CompilException;

public class Condicion {
	public static boolean Inicio() throws CompilException {
			if( Sintactico.token != Alfabeto.IN_COND ) return false;
		Sintactico.sigToken();
		
			if( !Sintactico.ValidaEsperado( Alfabeto.IN_GRUP ) ) return false;
		Sintactico.sigToken();
		
			if( !Comparacion() ) return false;
		Sintactico.sigToken();
		
			if( !Sintactico.ValidaEsperado( Alfabeto.FIN_GRUP ) ) return false;
		Sintactico.sigToken();
		
			if( Instruccion.Inicio() ) return true;
			
		Sintactico.excepcionGramatical();
		return false;
	}
	
	private static boolean Comparacion() throws CompilException {
			if( !Valor.esValor() ) return false;
		Sintactico.sigToken();
		
			if( !Sintactico.ValidaEsperado( Alfabeto.REL ) ) return false;
		Sintactico.sigToken();
		
		return Valor.esValor();
	}
	
}
