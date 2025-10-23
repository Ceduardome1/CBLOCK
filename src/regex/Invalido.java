package regex;
import compilador.Lexico;
import lexemas.Alfabeto;

public class Invalido {
	public static void Inicio() {
		Lexico.tokenAct=Alfabeto.INVALIDO;
		Lexico.Sig();
	}
}
