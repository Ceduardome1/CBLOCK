package regex;
import compilador.Lexico;
import lexemas.Alfabeto;

public class Puntuacion {
	public static boolean Inicio() {
			switch(  Lexico.carAct ) {
				case '{':
					InLlave();
					return true;
				case '}':
					FinLlave();
					return true;
				case '(':
					InPar();
					return true;
				case ')':
					FinPar();
					return true;
				case ';':
					FinInst();
					return true;
			}
		return false;
	}

	private static void InLlave() {
		Lexico.tokenAct = Alfabeto.IN_BLOQ;
		Lexico.Sig();
	}
	
	private static void FinLlave() {
		Lexico.tokenAct = Alfabeto.FIN_BLOQ;
		Lexico.Sig();
	}
	
	private static void InPar() {
		Lexico.tokenAct = Alfabeto.IN_GRUP;
		Lexico.Sig();
	}
	
	private static void FinPar() {
		Lexico.tokenAct = Alfabeto.FIN_GRUP;
		Lexico.Sig();
	}
	
	private static void FinInst() {
		Lexico.tokenAct = Alfabeto.FIN_INST;
		Lexico.Sig();
	}
}
