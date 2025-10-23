package semantica;
import compilador.Semantico;
import lexemas.Alfabeto;
import lexemas.CompilException;

public class Extras {
	
	public static void SalidaRef() throws CompilException {
		Semantico.GuardaToken( Semantico.componente );
		Semantico.sigToken();
		Semantico.sigTokenSinGuardar();
		Simbolos.variableAct = null;
		Valores.VerificaValor();
	}
	
	public static void LeeRef() throws CompilException {
		Semantico.GuardaToken( Semantico.componente );
		Semantico.sigToken();
		Semantico.sigTokenSinGuardar();
		Valores.InvocaRef();
		Simbolos.variableAct.setInicializada();
	}

	public static void RefCondicion() throws CompilException {
		Semantico.GuardaToken( Semantico.componente );
		Semantico.sigToken();
		Semantico.sigTokenSinGuardar();
			if( Semantico.token== Alfabeto.REF ) {
				Valores.VerificaRefAsignando();
				Semantico.GuardaToken( Semantico.componente );
					if ( Semantico.token==Alfabeto.REL ) Operadores.EvaluaRelacional();
			} else Semantico.excepcionCondicion( Semantico.componente );
	}

}
