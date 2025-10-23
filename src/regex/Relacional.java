package regex;
import compilador.Lexico;
import lexemas.Alfabeto;

public class Relacional {
		public static boolean Inicio() {
			switch(  Lexico.carAct ) {
				case '=':
					Lexico.Sig();
						if( EsRelacional() ) return true;
						else EsAsignador();
					return true;
				case '!':
					Lexico.Sig();
					return EsRelacional();
				case '<':
					Lexico.Sig();
						if( EsRelacional() ) return true;
						else Mayor();
					return true;
				case '>':
					Lexico.Sig();
						if( EsRelacional() ) return true;
						else Menor();
					return true;
			}
		return false;
	}
	
	private static void EsAsignador() {
		Lexico.tokenAct = Alfabeto.ASIG;
	}
	
	private static void Mayor() {
		Lexico.tokenAct = Alfabeto.REL;
	}
	
	public static void Menor() {
		Lexico.tokenAct = Alfabeto.REL;
	}
	
	public static boolean EsRelacional() {
			if( Lexico.carAct!='=' ) return false;
		Lexico.tokenAct = Alfabeto.REL;
		Lexico.Sig();
		return true;
	}
}
