package regex;
import compilador.Lexico;
import lexemas.Alfabeto;
import lexemas.CompilException;

public class Aritmetico {
	public static boolean Inicio() {
			switch(  Lexico.carAct ) {
				case '+':
					Suma();
					return true;
				case '-':
					Resta();
					return true;
				case '*':
					Mult();
					return true;
			}
		return false;
	}
	
	private static void Suma() {
		Lexico.tokenAct = Alfabeto.ARIT;
		Lexico.Sig();
	}
	
	private static void Resta() {
		Lexico.tokenAct = Alfabeto.ARIT;
		Lexico.Sig();
	}
	
	private static void Mult() {
		Lexico.tokenAct = Alfabeto.ARIT;
		Lexico.Sig();
	}
	
	public static void Div() throws CompilException {
		Lexico.tokenAct = Alfabeto.ARIT;
		Lexico.lexemaAct +="/";
		//Lexico.Sig();
		Lexico.MeteToken();
	}
}
