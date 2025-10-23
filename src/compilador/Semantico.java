package compilador;
import estructuras.Cola;
import lexemas.*;
import semantica.*;

public class Semantico {
	private static Cola<Tokens> tokensEntrada;
	private static Cola<Tokens> tokensSalida;
	public static boolean omitir;
	public static Tokens componente;
	public static Alfabeto token;
	
		public static void Analisis( Cola<Tokens> tokens) throws CompilException {	
			tokensSalida = new Cola< Tokens >();
			omitir=false;
			Simbolos.Inicializa();
			tokensEntrada = tokens;
			EvaluaSignificado();
			Simbolos.setVariablesLocales();
			Compilador.tokens = tokensSalida;
			Compilador.tablaSimbolos = Simbolos.tablaSimbolos;
		}
		
//METODOS:
		public static void EvaluaSignificado() throws CompilException {
				if( !sigTokenSinGuardar() ) return;
				
				if( token==Alfabeto.DATO ) Definiciones.DefineVariable();
				else if( token==Alfabeto.REF ) Valores.InvocaRef();
				else if( token==Alfabeto.IN_BLOQ ) Simbolos.IncBloque();
				else if( token==Alfabeto.FIN_BLOQ ) Simbolos.DecBloque();
				else if( token==Alfabeto.ENTRADA ) Extras.LeeRef();
				else if( token==Alfabeto.SALIDA ) Extras.SalidaRef();
				else if( token==Alfabeto.IN_COND ) Extras.RefCondicion();
			
				if(!omitir) GuardaToken( componente );
				else omitir=false;
			EvaluaSignificado();
		}
		
		public static boolean sigToken() {
				if( tokensEntrada.getInicio()==null ) return false;
			componente = tokensEntrada.Saca();
			token = componente.getToken();
			tokensSalida.Mete( componente );
			return true;
		}

		public static boolean sigTokenSinGuardar() {
				if( tokensEntrada.getInicio()==null ) return false;
			componente = tokensEntrada.Saca();
			token = componente.getToken();
			return true;
		}
		
		public static void GuardaToken( Tokens nuevo ) throws CompilException {
			tokensSalida.Mete( nuevo );
		}
		
//POSIBLES EXCEPCIONES:
	private static String msg;
	private static lexemas.Error error;
		public static void excepcionDefinicion( Tokens comp, Atributo variableAct ) throws CompilException {
			msg="El identificador \""+comp.getLexema()+"\" ya esta asignado a "+ variableAct;
			error= new lexemas.Error(comp,(byte)2,msg);
			throw new CompilException( error );
		};
		
		public static void excepcionDefinicion( Tokens ref ) throws CompilException {
			msg="La variable referenciada \""+ref.getLexema()+"\" no esta definida";
			error= new lexemas.Error(ref,(byte)2,msg);
			throw new CompilException( error );
		};
		
		public static void excepcionInicializacion( Atributo ref ) throws CompilException {
			msg="La variable \""+ref.getLexema()+"\" no esta inicializada";
			error= new lexemas.Error(ref,(byte)2,msg);
			throw new CompilException( error );
		};
		
		public static void excepcionTipos( Token  valor, Atributo variableAct ) throws CompilException {
			msg="Los tipos entre "+variableAct+" y \""+ valor.getLexema()+"\" ( "+valor.getToken()+" ) No coinciden";
			error= new lexemas.Error( componente, (byte)2, msg );
			throw new CompilException( error );
		};

		public static void excepcionTipos( Atributo  valor, Atributo variableAct ) throws CompilException {
			msg="Los tipos entre "+ variableAct+ " y \""+ valor+"\" No coinciden";
			error= new lexemas.Error( componente, (byte)2, msg );
			throw new CompilException( error );
		};
		
		public static void excepcionCondicion( Tokens  valor ) throws CompilException {
			msg="El primer argumento de una condicion debe ser una variable";
			error= new lexemas.Error( componente, (byte)2, msg );
			throw new CompilException( error );
		};
}