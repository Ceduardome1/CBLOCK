package regex;
import compilador.Lexico;
import lexemas.Alfabeto;
import lexemas.CompilException;

public class Scanner {
	public static boolean Inicio() throws CompilException {
		
			if( Lexico.FinCodigo() ) return false;

			if( Lexico.carAct == ' ' ) {
				Lexico.SigSinConcatenar();
				Lexico.columna++;
				return Inicio();
			}
			
			if( Lexico.carAct == '\t' ) {
				Lexico.SigSinConcatenar();
				Lexico.columna += Alfabeto.nBlancosPorTab;
				return Inicio();
			}
				
			if( Lexico.carAct =='\r' ) {
				Lexico.SigSinConcatenar();
				return Inicio();
			}	
			
			if( Lexico.carAct == '\n' ) {
				Lexico.SigSinConcatenar();
				Lexico.renglon++;
				Lexico.columna=0;
				return Inicio();
			}
			
			if( Comentario.Inicio() ) return Inicio();
						
			RecorreEstados();
		
		return true;
	}
	
	public static void RecorreEstados() throws CompilException {
			if( ID.Inicio() ) return;
			if( Numero.Inicio() ) return;
			if( Texto.Inicio() ) return;
			if( Aritmetico.Inicio() ) return;
			if( Relacional.Inicio() ) return;
			if( Puntuacion.Inicio() ) return;
		Invalido.Inicio();
	}
	
}
