package regex;
import compilador.Lexico;
import lexemas.Alfabeto;

public class ID {
	public static boolean Inicio() {
			if( !Alfabeto.EsLetra( Lexico.carAct) ) return false;
			
			do {
				Lexico.Sig();
			} while( !Lexico.FinCodigo() 
				&& Alfabeto.EsLetra( Lexico.carAct) );
			
			if( !Alfabeto.EsNumero( Lexico.carAct) ) 
				if( Reservada( Lexico.lexemaAct ) ) return true;
			
			while( !Lexico.FinCodigo() 
				&& Alfabeto.EsNumero( Lexico.carAct) ) Lexico.Sig();

		Lexico.tokenAct = Alfabeto.REF;
		return true;
	}
	
	public static boolean Reservada( String lexema ) {
		Alfabeto token = Alfabeto.reservadas.get( lexema );
			if( token==null ) return false;
		Lexico.tokenAct = token;
		return true;
	}
}
