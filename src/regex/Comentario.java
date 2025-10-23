package regex;
import compilador.Lexico;
import lexemas.Alfabeto;
import lexemas.CompilException;

public class Comentario {
	public static boolean Inicio() throws CompilException {
			if( DecideModo() ) return true;
		return false;
	}
	
	private static boolean DecideModo() throws CompilException {
			if( Lexico.carAct!='/' ) return false;
			
			if( Lexico.UltimoCaracter() ) {
				Aritmetico.Div();
				Lexico.Sig();
				return true;
			}
			
		Lexico.SigSinConcatenar();
			if( Lexico.carAct=='/') Simple();
			else if( Lexico.carAct=='*') Extendido();
			else Aritmetico.Div();
		return true;
	}
	
	private static void Simple() {
		Lexico.SigSinConcatenar();
			while( !Lexico.FinCodigo() && Lexico.carAct!='\n') Lexico.SigSinConcatenar();
			if( Lexico.FinCodigo() ) return;
		Lexico.renglon++;
		Lexico.columna=0;
		Lexico.SigSinConcatenar();
	}
	
	private static void Extendido() throws CompilException {
			if( Lexico.UltimoCaracter() ) {
				Lexico.ErrorComentario();
				return;
			}
		Lexico.SigSinConcatenar();
			do {
					while ( Lexico.carAct!='*') {
							if( Lexico.carAct == '\t' ) 
								Lexico.columna += Alfabeto.nBlancosPorTab-1;
							else if( Lexico.carAct == '\n'  ) {
								Lexico.renglon++;
								Lexico.columna=0;
							}
						Lexico.SigSinConcatenar();
							if( Lexico.FinCodigo() ) {
								Lexico.ErrorComentario();
								return;
							}
					}
					
				Lexico.SigSinConcatenar();
					if( Lexico.FinCodigo() ) {
						Lexico.ErrorComentario();
						return;
					}
			} while ( Lexico.carAct!='/');
			
		Lexico.SigSinConcatenar();
	}

}
