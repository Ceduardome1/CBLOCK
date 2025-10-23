package compilador;
import estructuras.*;
import lexemas.*;
import lexemas.Error;
import regex.Scanner;
public class Lexico {
	public static int lim;
	public static int posCod, renglon, columna;
	public static String codigo;
	public static String lexemaAct;
	public static char carAct;
	public static Alfabeto tokenAct;
	
	private static boolean ultimoCar;
	private static Cola<Tokens> tokens;
	private static Cola<Error> errores;

	public static void Analisis( String codigo ) throws CompilException {
			if( codigo.isEmpty() ) excepcionVacio();
		tokens=new Cola<Tokens>();;
		errores=new Cola<Error>();
		
		lexemaAct = "";
		tokenAct=null;
		ultimoCar=false;
		carAct = codigo.charAt(0);
	    lim = codigo.length();
		posCod = renglon = columna = 0;
		Lexico.codigo= codigo;		
		
			while( Scanner.Inicio() ) MeteToken();
				
			if ( tokenAct == null ) excepcionVacio();

		Compilador.tokens=tokens;
		Compilador.errores=errores;
	}
	
	public static boolean FinCodigo(){
		return posCod == lim;
	}
	
	public static boolean UltimoCaracter() {
		return posCod == lim-1;
	}
	
	public static void Sig() {
		posCod++;
			if( FinCodigo() ) {
					if( !ultimoCar ) {
						lexemaAct+=carAct;
						ultimoCar=true;
					}
				return;
			}
		lexemaAct+=carAct;
		carAct = codigo.charAt( posCod );
	}
	
	public static void SigSinConcatenar() {
		posCod++;
			if( FinCodigo() ) return;
		carAct = codigo.charAt( posCod );
	}
	
	public static void MeteToken() throws CompilException {
		Token t = new Token( lexemaAct, renglon, columna, tokenAct );
			if( tokenAct == Alfabeto.INVALIDO ) MeteError( t );
		tokens.Mete( t );
		columna+=lexemaAct.length();
		lexemaAct="";
	}
	
	private static void MeteError( Token t ) {
		String msg="El componente léxico no existe en el alfabeto";
		Error e = new Error( t, (byte)0 , msg );
		errores.Mete( e );
	}
	
	public static void ErrorComentario() {
		String msg="No existe cierre en el comentario extendido";
		Token comp = new Token( lexemaAct, renglon, columna, Alfabeto.INVALIDO );
		Error e = new Error( comp , (byte)0 , msg );
		errores.Mete( e );
	}
	
	public static void ErrorCadena() {
		String msg="No existe cierre en la cadena";
		Token comp = new Token( lexemaAct, renglon, columna, Alfabeto.INVALIDO );
		Error e = new Error( comp , (byte)0 , msg );
		errores.Mete( e );
	}
	
	private static void excepcionVacio() throws CompilException{
		String msg="No existen instrucciones en el codigo";
		Error e = new Error( null, (byte)0 , msg );
		throw new  CompilException( e );
	}
	
}