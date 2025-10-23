package binario;
import rutinas.Validaciones;

public class ValorIM implements Ensamblador{
	private String etiq;
	private final char[] datos;
	private final TiposValoresIM tipo;
	public ValorIM( int tam, TiposValoresIM tipo, String etiq ) {
		datos = new char[ tam ];
		this.tipo = tipo;
		this.etiq = etiq;
		littleEndian = false;
	}
	public ValorIM( int tam, TiposValoresIM tipo ) { this( tam, tipo, null ); }
	public ValorIM( int tam ) { this(tam, null, null ); }
	
	public void representaEntero( int valor ) {
		for (int bte = 0, n = datos.length; bte < n; bte++)
			datos[bte] = (char)( (valor >> (8 * bte ) & 0xFF ) );
	}

	public void representaFlotante( float valor ) {
		int bits = Float.floatToIntBits(valor);
		for (int bte = 0, n = datos.length; bte < n; bte++)
			datos[bte] = (char)( ( bits >> (8 * bte ) & 0xFF ) );
	}
	
	public void representaCadena( String valor ) {
		for ( int i=0, n = datos.length, car = n-1; i < n; i++, car-- )
	        datos[i] = valor.charAt(car);
	}

	public void iniciaCadena( char c ) {
		for ( int car = 0, n = datos.length; car < n; car++)
	        datos[car] = c;
	}
	
private boolean littleEndian;
	public String getHex() {
		String salida = "";
		if( littleEndian )
			for( int i=0, n=datos.length; i<n; i++ ) 
				salida+=BytesHex( datos[i],(byte)2 );
		else
			for( int i=datos.length-1; i>-1; i-- ) 
				salida+=BytesHex( datos[i], (byte)2 );
	return salida.trim();
	}
	
	public String getBin() {
		String salida = "";
			if( littleEndian )
				for( int i=0, n=datos.length; i<n; i++ ) 
					salida+=BytesBin( datos[i], (byte)4 );
			else
				for( int i=datos.length-1; i>-1; i-- ) 
					salida+=BytesBin( datos[i], (byte)4 );
		return salida;
	}
	
	public String toString() {
			if( etiq != null ) return etiq;
			if( datos.length > Ensamblador.nBytesDD ) return "";
		int bin = ReconstruirEntero();
			switch( tipo ) {
				case ent:
					return ""+bin;
				case dec:
					double val = Float.intBitsToFloat( bin );
					return ""+(float)val;
				case car:
					return "' "+(char)(bin)+" '";
				case hex:
					String salida = String.format( "%sH",  BytesHex(bin, (byte)2).trim() );
						if( Validaciones.CadenaTexto(""+salida.charAt(0)) ) 
							salida="0"+salida;
					return salida;
				case dir:
					return String.format( "%sH",  BytesHex(bin, (byte)2).trim() );
				default: return "";
			}
	
	}
	
	private int ReconstruirEntero() {
		int val = 0;
		if (littleEndian)
			for (int i = 0; i < datos.length; i++)
				val = (val << 8) | (datos[i] & 0xFF);
		else
			for (int i = datos.length - 1; i >= 0; i--)
				val = (val << 8) | (datos[i] & 0xFF);
		return val;
	}
	
	public int getTam() { return datos.length; }
}
