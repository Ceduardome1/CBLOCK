package lexemas;
import java.util.HashMap;

public enum Alfabeto {

	DATO ( (byte) 0, "Tipo de dato"  ),
	ASIG ( (byte) 1, "Asignador" ),
	ARIT ( (byte) 2, "Operador arimetico"),
	SUMA( (byte) 3, "Suma" ),
	RESTA( (byte) 4, "Resta" ),
	MULT( (byte) 5, "Multiplicación" ),
	DIV( (byte) 6, "División" ),
	REL( (byte) 7, "Operador relacional" ),
	MEN( (byte) 8, "Menor" ),
	MAY( (byte) 9, "Mayor" ),
	MEN_IGUAL( (byte) 10, "Menor Igual" ),
	MAY_IGUAL( (byte) 11, "Mayor Igual" ),
	IGUAL( (byte) 12, "Igual" ),
	DIF( (byte) 13, "Diferente" ),
	IN_BLOQ ( (byte) 14, "Inicio bloque" ),
	FIN_BLOQ ( (byte) 15, "Fin bloque" ),
	IN_GRUP ( (byte) 16, "Inicio grupo" ),
	FIN_GRUP ( (byte) 17, "Fin grupo" ),
	FIN_INST ( (byte) 18, "Fin instrucción" ),
	IN_COND ( (byte) 19, "Inicio condición" ),
	ENTRADA ( (byte) 20, "Entrada" ),
	SALIDA ( (byte) 21, "Salida" ),
	TEXTO ( (byte) 22, "Cadena" ),
	ENTERO ( (byte) 23, "Entero"  ),
	DECIMAL ( (byte) 24, "Decimal"  ),
	REF ( (byte) 25, "Referencia" ),
	INVALIDO ( (byte) 26, "Invalido" ),
//USADOS POR EL ENSAMBLADOR:
	HEX( (byte) 27, "Hexadecimal"),
	ETIQ( (byte) 27, "Etiqueta"),
	CAR( (byte) 28, "Caracter"),
	PUNT( (byte) 29, "Puntuacion" ), 
	SEGMENTO( (byte) 30, "Segmento" ),  
	;
	
	public static final byte nBlancosPorTab=4, nTokens=27;
	public static HashMap< String, Alfabeto > reservadas;
	private static final String [] relacionales = { "<", ">", "<=", ">=", "==", "!=" };
	private static final Alfabeto [] tokensRel = { MEN, MAY, MEN_IGUAL, MAY_IGUAL, IGUAL, DIF };
	private static final String [] aritmeticos = { "+", "-", "*", "/" };
	private static final Alfabeto [] tokensArit = { SUMA, RESTA, MULT, DIV };
	private static final String [] tipado = { "INT", "FLOAT", "STRING" };
	private static final Alfabeto [] tokensTipos = { ENTERO, DECIMAL, TEXTO };

	static {
		
		String [][] palabrasReservadas ={ 
			tipado, { "IF" }, { "READ" }, { "WRITE" }
		};
		Alfabeto [] iTokenReserv  = { DATO, IN_COND, ENTRADA, SALIDA };

		reservadas = new HashMap< String, Alfabeto >();
			for( int i=0, iTok=0, nGrupos=palabrasReservadas.length; i<nGrupos; i++, iTok++)
				for( int j=0, nLex=palabrasReservadas[i].length; j<nLex; j++ )
					reservadas.put( palabrasReservadas[i][j], iTokenReserv[iTok] );
	}
	
private final byte codToken;
private final String lexema;
	private Alfabeto( byte iToken, String lexema ) {
		this.lexema = lexema;
		this.codToken = iToken;
	}
	
	public static boolean EsLetra( char c ) {
		return ( c >= 'a' && c<='z' ) || ( c >= 'A' && c<='Z' );
	}
	
	public static boolean EsNumero( char c ) {
		return ( c >= '0' && c<='9' );
	}
	
	public static boolean esValor( Alfabeto token ){
		return ( token == Alfabeto.REF 
			|| token == Alfabeto.ENTERO
			|| token == Alfabeto.DECIMAL
			|| token == Alfabeto.TEXTO );
	}
	
	public static boolean esValorNum( Alfabeto token ) {
		return token == Alfabeto.ENTERO
		|| token == Alfabeto.DECIMAL;
	}
	
	public static boolean esAritmetico(Alfabeto token) {
		return token == Alfabeto.SUMA 
		|| token == Alfabeto.RESTA
		|| token == Alfabeto.MULT
		|| token == Alfabeto.DIV
		|| token == Alfabeto.ASIG;
	}
	
	public static boolean esMayorJerarquia( Alfabeto primero, Alfabeto segundo ) {
		return getJerarquia( primero ) > getJerarquia( segundo );
	}
	public static boolean esMenorJerarquia( Alfabeto primero, Alfabeto segundo ) {
		return getJerarquia( primero ) < getJerarquia( segundo );
	}
	public static int getJerarquia( Alfabeto operador ) {
			if( operador==MULT || operador ==DIV ) return 2;
			else if( operador==SUMA || operador ==RESTA ) return 1;
			else if( operador ==ASIG ) return 0;
		return -1;
	}
	
	public static Alfabeto getTipado( String lexema ) {
			for( int i=tipado.length-1; i>-1; i-- ) 
				if( lexema.equals( tipado[i] ) ) return tokensTipos[i];
		return null;
	}
	
	public static Alfabeto getAritmetico( String lexema ) {
		for( int i=aritmeticos.length-1; i>-1; i-- ) 
			if( lexema.equals( aritmeticos[i] ) ) return tokensArit[i];
		return null;
	}
	
	public static Alfabeto getRelacional( String lexema ) {
		for( int i=relacionales.length-1; i>-1; i-- ) 
			if( lexema.equals( relacionales[i] ) ) return tokensRel[i];
		return null;
	}
	
	public static Atributo getAtributo( Tokens token ) {
		if( token.getTipoOperador() == Operadores.memIm ) return (Atributo)token; 
		if( token.getTipoOperador() == Operadores.memInd  ) return ( (Referencia) token).getRef(); 
		return null;
	}
	public byte getCodigo() {
		return codToken;
	}
	
	public String toString() {
		return lexema;
	}

}
