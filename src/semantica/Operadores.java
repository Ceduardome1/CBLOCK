package semantica;
import compilador.Semantico;
import lexemas.Alfabeto;
import lexemas.CompilException;

public class Operadores {
	private static Alfabeto tokenOperacion;
	
	public static void EvaluaAritmetico() throws CompilException {
		tokenOperacion = Alfabeto.getAritmetico( Semantico.componente.getLexema() );
		Semantico.componente.setToken( tokenOperacion );
		Semantico.sigTokenSinGuardar();
		Valores.VerificaValor();
	}
	
	public static void EvaluaRelacional() throws CompilException {
		tokenOperacion = Alfabeto.getRelacional( Semantico.componente.getLexema() );
		Semantico.componente.setToken( tokenOperacion );
		Semantico.sigTokenSinGuardar();
		Valores.VerificaValor();
	}

}
