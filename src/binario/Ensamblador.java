package binario;
import rutinas.Cadenas;

public interface Ensamblador {
public static final int nBytesCadena=256, nBytesDW=2,
nBytesDD=4, nBytesDir = 2, nBytesDB = 1,
limBytesData = Short.MAX_VALUE;
public static final char sepByte =' ';
public static final char carRellenoVacio ='$';

public static final Registros regMult = Registros.ACUM;
public static final Registros regDiv = Registros.ACUM;

public default String BytesBin( int dato, byte nCiclo ) {
    String salida = Integer.toBinaryString( dato );
    return Cadenas.PonSeparadorCiclico( CompletaByte( salida ), nCiclo, sepByte );
}
public default String BytesHex( int dato, byte nCiclo ) {
    String salida = Integer.toHexString( dato );
    return Cadenas.PonSeparadorCiclico( CompletaHex( salida ), nCiclo, sepByte ).toUpperCase();
}
public default String BytesDirBin( short dato, byte nCiclo ) {
    String salida = Integer.toBinaryString( dato );
	    if( salida.length()==32 )
			salida = salida.substring( 16 );
    return Cadenas.PonSeparadorCiclico( CompletaByte( salida ), nCiclo, sepByte );
}
public default String BytesDirHex( short dato, byte nCiclo ) {
    String salida = Integer.toHexString( dato );
    	if( salida.length()==8 )
    		salida = salida.substring(4);
    return Cadenas.PonSeparadorCiclico( CompletaHex( salida ), nCiclo, sepByte ).toUpperCase();
}
private String CompletaByte( String salida ) {
	int div = salida.length()/8; 
	return  PonCeros( salida, (div==0)? 8 : 8 * div );
}
private String CompletaHex( String salida ) {
	int div = salida.length()/2; 
	return  PonCeros( salida, (div==0)? 2 : 2 * div );
}

public default String BytesBin( int dato, byte nBytes, byte nCiclo ) {
	String salida = Integer.toBinaryString( dato );
	return Cadenas.PonSeparadorCiclico( PonCeros( salida, nBytes*8 ), nCiclo, sepByte ).toUpperCase();
}
public default String BytesHex( int dato, byte nBytes, byte nCiclo ) {
	String salida = Integer.toHexString( dato );
	return Cadenas.PonSeparadorCiclico( PonCeros( salida, nBytes*2 ), nCiclo, sepByte ).toUpperCase();
}

private String PonCeros( String salida, int nCeros ) {
 	while ( salida.length() < nCeros ) salida = "0" + salida;
 return salida;
}

public abstract String getBin();
public abstract String getHex();

}
