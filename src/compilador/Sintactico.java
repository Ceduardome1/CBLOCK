package compilador;
import estructuras.Cola;
import gramatica.Programa;
import lexemas.Alfabeto;
import lexemas.CompilException;
import lexemas.Tokens;

public class Sintactico {
	public static Cola<Tokens>.Nodo nodoAct;
	public static Tokens componente;
	public static Alfabeto token;
	
		public static boolean Analisis(Cola<Tokens>.Nodo inst) throws CompilException {	
			nodoAct=inst;
			componente = nodoAct.getDato();
			token = componente.getToken();
			
			return Programa.Inicio();
		}
//METODOS:
		public static void sigToken() throws CompilException {
				if( nodoAct.getSig()==null ) excepcionVacio();
			nodoAct = nodoAct.getSig();
			componente = nodoAct.getDato();
			token = componente.getToken();
		}
		public static boolean ValidaEsperado( Alfabeto esperado ) throws CompilException {
				if( token == esperado ) return true;
			excepcionEsperado( esperado.toString() );
			return false;
		}
		
//POSIBLES EXCEPCIONES:
	private static String msg;
	private static lexemas.Error error;
		private static void excepcionVacio() throws CompilException {
			msg="Se esperaban más tokens";
			error= new lexemas.Error(null,(byte)1,msg);
			throw new CompilException( error );
		};
		
		public static void excepcionGramatical() throws CompilException {
			msg="El token no sigue la gramatica";
			error= new lexemas.Error(componente,(byte)1,msg);
			throw new CompilException( error );
		};

		public static void excepcionEsperado( String esperado ) throws CompilException {
			msg="Se esperaba "+esperado;
			error= new lexemas.Error(componente,(byte)1,msg);
			throw new CompilException( error );
		};
		
		public static void excepcionBloqueVacio() throws CompilException {
			msg="No pueden existir bloques vacíos";
			error= new lexemas.Error(null, (byte)1,msg);
			throw new CompilException( error );
		};
}