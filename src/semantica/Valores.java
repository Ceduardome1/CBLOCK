package semantica;
import compilador.Semantico;
import lexemas.*;

public class Valores {
	private static Alfabeto valorAct;
	private static Atributo varRef;
		
		public static void InvocaRef() throws CompilException {
			varRef = Simbolos.BuscaSimbolo( Semantico.componente );
				if( varRef == null ) Semantico.excepcionDefinicion( Semantico.componente );
			Simbolos.variableAct = varRef;
			
			Referencia ref = new Referencia( (Token) Semantico.componente, varRef );
			Semantico.GuardaToken( ref );
			Semantico.sigTokenSinGuardar();
		//SOLO SE QUIERE VALIDAR QUE LA REF EXISTE:
				if( Semantico.token!=Alfabeto.ASIG ) return; 

		//CASO DE QUE SE MODIFIQUE EL VALOR DE REF:
			Semantico.GuardaToken( Semantico.componente );
			Semantico.sigTokenSinGuardar();
			VerificaValor();
		}
		
		public static void VerificaValor() throws CompilException {			
			valorAct = Semantico.token;		
			//CASO DONDE SE ASIGNO UNA REFERENCIA:
				if( valorAct == Alfabeto.REF )  { 
					VerificaRef();
						if( Semantico.token == Alfabeto.FIN_INST ) {
							Simbolos.variableAct.setInicializada();
							return;
						}
						
				//CICLO DE OPERADORES?
						if ( Semantico.token==Alfabeto.ARIT ) {
							Semantico.GuardaToken( Semantico.componente );
							Operadores.EvaluaAritmetico();
						}
					return;
				}
			
		//CASO QUE SE ASIGNE UNA CONSTANTE:
				if( Simbolos.variableAct!=null && Simbolos.variableAct.getTipoDato() != valorAct ) 
					Semantico.excepcionTipos( (Token)Semantico.componente, Simbolos.variableAct );
				
			Semantico.GuardaToken( Semantico.componente );
			Semantico.sigTokenSinGuardar();
			//CICLO DE OPERADORES?
			if ( Semantico.token==Alfabeto.ARIT ) {
				Semantico.GuardaToken( Semantico.componente );
				Operadores.EvaluaAritmetico();
				return;
			}
			
			//FIN CICLO?
				if( Semantico.token == Alfabeto.FIN_INST ) {
					Simbolos.variableAct.setInicializada();
					return;
				}
		}
		
		private static void VerificaRef() throws CompilException {
			varRef = Simbolos.BuscaSimbolo( Semantico.componente );
		
				if( varRef == null ) Semantico.excepcionDefinicion( Semantico.componente );
				
				if( Simbolos.variableAct!=null && Simbolos.variableAct.getTipoDato() != varRef.getTipoDato() ) 
					Semantico.excepcionTipos(varRef, Simbolos.variableAct );
				
				if( varRef.inicializada() ) {
					if( Simbolos.variableAct!=null ) Simbolos.variableAct.setInicializada();
				} else Semantico.excepcionInicializacion( varRef );
				
			Referencia ref = new Referencia( (Token) Semantico.componente, varRef );
			Semantico.GuardaToken( ref );
			Semantico.sigTokenSinGuardar();
		}
		
		public static void VerificaRefAsignando() throws CompilException {
			varRef = Simbolos.BuscaSimbolo( Semantico.componente );
			Simbolos.variableAct = varRef;

			if( varRef == null ) Semantico.excepcionDefinicion( Semantico.componente );
			
			Referencia ref = new Referencia( (Token) Semantico.componente, varRef );
			Semantico.GuardaToken( ref );
			Semantico.sigTokenSinGuardar();		
		}
		
}
