package gramatica;
import compilador.Sintactico;
import lexemas.Alfabeto;
import lexemas.CompilException;

public class Instruccion {
	
	public static boolean Inicio() throws CompilException {
			
			if( Definiciones() ) return true;
				
			if( Entrada() ) return true;
			
			if( Salida() ) return true;
			
			if( Bloque() ) return true;
			
			if( Asignacion.Inicio() ) return true;
			
			if( Condicion.Inicio() ) return true;
			
		return false;
	}
	
	public static boolean Bloque() throws CompilException {
			if( Sintactico.token != Alfabeto.IN_BLOQ ) return false;
		Sintactico.sigToken();
		
			if( !Inicio() ) {
				Sintactico.excepcionBloqueVacio();
				return false;
			}
			
			do{
				Sintactico.sigToken();
			} while( Inicio() );
		
		return Sintactico.ValidaEsperado( Alfabeto.FIN_BLOQ );
	}
	
	public static boolean Definiciones() throws CompilException {
			if( Sintactico.token != Alfabeto.DATO ) return false;
		Sintactico.sigToken();

			if( !Sintactico.ValidaEsperado( Alfabeto.REF ) ) return false;
		Sintactico.sigToken();
		
			if( Asignacion.Asignador() ) return true;
		
		return Sintactico.ValidaEsperado( Alfabeto.FIN_INST );
	}
	
	public static boolean Entrada() throws CompilException {
			if( Sintactico.token != Alfabeto.ENTRADA ) return false;
		Sintactico.sigToken();
		
			if( !Sintactico.ValidaEsperado( Alfabeto.IN_GRUP ) ) return false;
		Sintactico.sigToken();
		
			if( !Sintactico.ValidaEsperado( Alfabeto.REF ) ) return false;
		Sintactico.sigToken();
		
			if( !Sintactico.ValidaEsperado( Alfabeto.FIN_GRUP ) ) return false;
		Sintactico.sigToken();
		
		return Sintactico.ValidaEsperado( Alfabeto.FIN_INST );
	}
	
	public static boolean Salida() throws CompilException {
			if( Sintactico.token != Alfabeto.SALIDA ) return false;
		Sintactico.sigToken();

			if( !Sintactico.ValidaEsperado( Alfabeto.IN_GRUP ) ) return false;
		Sintactico.sigToken();

			if( !Valor.esValor() ) return false;
		Sintactico.sigToken();

			if( !Sintactico.ValidaEsperado( Alfabeto.FIN_GRUP ) ) return false;
		Sintactico.sigToken();

		return Sintactico.ValidaEsperado( Alfabeto.FIN_INST );
	}
	
}