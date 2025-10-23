package semantica;
import compilador.Semantico;
import lexemas.Alfabeto;
import lexemas.CompilException;
import lexemas.Token;

public class Definiciones {
	public static Alfabeto tipoDato;
	
		public static void DefineVariable() throws CompilException {
			tipoDato = Alfabeto.getTipado( Semantico.componente.getLexema() );
			Semantico.sigTokenSinGuardar();
			
			Token comp = (Token) Semantico.componente;
			Simbolos.AgregaSimbolo( comp );
			
			Semantico.sigTokenSinGuardar();
			if( Semantico.token == Alfabeto.FIN_INST) {
				Semantico.omitir=true;
				return;
			}
			
		Semantico.GuardaToken( Simbolos.variableAct ); // REF
		Semantico.GuardaToken( Semantico.componente ); //CONSUMIR =
		Semantico.sigTokenSinGuardar(); 
		Valores.VerificaValor();
		}

}
