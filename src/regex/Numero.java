package regex;
import compilador.Lexico;
import lexemas.Alfabeto;

public class Numero {
		public static boolean Inicio() {
			if( !Alfabeto.EsNumero( Lexico.carAct ) ) return false;
			do {
				Lexico.Sig();
			} while( !Lexico.FinCodigo() && Alfabeto.EsNumero( Lexico.carAct ) );
			
				if( Decimal() ) return true;
				
			Lexico.tokenAct = Alfabeto.ENTERO;
			return true;
		}
	
		private static boolean Decimal() {
				if( Lexico.carAct!='.') return false;
				do {
					Lexico.Sig();
				} while( !Lexico.FinCodigo() && Alfabeto.EsNumero( Lexico.carAct ) );
			
			Lexico.tokenAct = Alfabeto.DECIMAL;
			return true;
		}
}
