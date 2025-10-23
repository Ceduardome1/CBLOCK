package gramatica;
import compilador.Sintactico;
import lexemas.Alfabeto;
import lexemas.CompilException;

public class Asignacion {
	public static boolean Inicio() throws CompilException {
			if( Sintactico.token != Alfabeto.REF ) return false;
		Sintactico.sigToken();
		
			if( !Sintactico.ValidaEsperado( Alfabeto.ASIG ) ) return false;
		Sintactico.sigToken();
		return ValorAsignado();
	}
	
	public static boolean Asignador() throws CompilException {
			if( Sintactico.token != Alfabeto.ASIG  ) return false;
		Sintactico.sigToken();
		return ValorAsignado();
	}
	
	private static boolean ValorAsignado() throws CompilException {
			if( !Valor.esValor() ) return false;
		Sintactico.sigToken();
		
			if( !Operacion() ) 	return Sintactico.ValidaEsperado( Alfabeto.FIN_INST );
		
		return Sintactico.ValidaEsperado( Alfabeto.FIN_INST );
	}
	
	private static boolean Operacion() throws CompilException {
			if( Sintactico.token != Alfabeto.ARIT ) return false;
		Sintactico.sigToken();
		
			if( !Valor.esValor() ) return false;
		Sintactico.sigToken();
	
		Operacion();
		return true;
	}
}
