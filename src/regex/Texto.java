package regex;
import compilador.Lexico;
import lexemas.Alfabeto;
import lexemas.CompilException;

public class Texto {
	public static boolean Inicio() throws CompilException {
		if( Lexico.carAct!='\"' ) return false;
			if( Lexico.UltimoCaracter() ) {
				Lexico.ErrorCadena();
				return false;
			}
		Lexico.SigSinConcatenar();
		
			while ( Lexico.carAct!='\"' ) {
					if( Lexico.UltimoCaracter() ) {
						Lexico.ErrorCadena();
						return false;
					}
				Lexico.Sig();
			}
			
		Lexico.SigSinConcatenar();
		Lexico.tokenAct=Alfabeto.TEXTO;
		return true;
	}
}
