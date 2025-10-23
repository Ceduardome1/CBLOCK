/*
 DESCRIPCION: CONVERTIR LOS TOKENS A SU REPRESENTACION INTERMEDIA Y TRADUCCION BINARIA.
*/
package compilador;
import java.util.HashMap;

import binario.BitsEspeciales;
import binario.CodMod;
import binario.Ensamblador;
import binario.InstruccionLL;
import binario.OpCodes;
import binario.Registro;
import binario.TiposValoresIM;
import binario.ValorIM;
import estructuras.Cola;
import intermedio.*;
import lexemas.Atributo;
import lexemas.CompilException;
import lexemas.Error;
import lexemas.Tokens;
import traduccion.*;

public class Traduccion {
	public static HashMap< String, Atributo > tablaSimbolos;
	private static Cola< Seccion > codTraducido;
	
	public static void GeneraIntermedio( Cola<Tokens> tokens ) throws CompilException {
		tablaSimbolos = Compilador.tablaSimbolos;
		codTraducido = new Cola<Seccion>();
		Agrupamiento.AgruparTokens( tokens );
//System.out.println( Agrupamiento.tokensAgrupados.getInfo() );
		GeneraSecciones();
		PasaResultados();
	}
	
	private static void GeneraSecciones() throws CompilException {
		Directivas.GeneraDirectivas(); dirMem = 0;
		Code.GeneraCodigo( Agrupamiento.tokensAgrupados.getInicio() ); dirMem = 0;
	}
	
	public static void GuardaSeccion( Seccion sec ) { codTraducido.Mete( sec ); }
	
	private static void PasaResultados() { Compilador.codTraducido = codTraducido; }
	
	public static void ExcepcionDesbData() throws CompilException {
		String msg="El numero de variables del programa desborda el segmento de datos";
		Error error= new lexemas.Error( null, (byte)3, msg );
		throw new CompilException( error );
	}

	public static void AgregaSimbolo( String clave, Atributo atrib ) {
		tablaSimbolos.put( clave, atrib );
	}
	
private static InstruccionLL instAct;
private static short dirMem;
	public static void SigInstruccion( Seccion seccion ) {
		instAct = new InstruccionLL( dirMem ); 
		seccion.AgregaInstruccion( instAct );
	}
	
	public static void NuevaInstruccion( Seccion seccion, int dir ) {
		dirMem = (short)dir;
		SigInstruccion( seccion ); 
	}

	public static void AgregaArgumento( Ensamblador arg ) {
		instAct.AgregaArgummento( arg );
	}
	
	public static void AgregaArgumento( Ensamblador arg, short tam) {
		AgregaArgumento( arg );
		dirMem += tam;
	}
	
	public static InstruccionLL getInstAct() { return instAct; }
	
	public static void AgregaCode( Seccion salida, OpCodes cod, Registro reg, Registro rm, ValorIM memoria, ValorIM valor, int mm, Cola< BitsEspeciales > bits ) {
		CodMod code = new CodMod(cod, reg, rm, mm, bits, memoria, valor  );
		SigInstruccion( salida );
		AgregaArgumento( code );
		dirMem += code.getTam();
	}
	
	public static Etiqueta AgregaEtiqueta( Seccion salida, String nom ) {
		Etiqueta etiq = new Etiqueta( nom, dirMem );
		SigInstruccion( salida );
		AgregaArgumento( etiq );
		return etiq;
	}
	
	public static void AgregaEtiqueta( Seccion salida, Etiqueta etiq ) {
		etiq.setDir( dirMem );
		SigInstruccion( salida );
		AgregaArgumento( etiq );
	}
	
	public static void AgregaSalto( Seccion salida, Etiqueta etiq ) {
		Salto salto = new Salto( dirMem, etiq );
		AgregaArgumento( salto );
	}
	
	public static ValorIM getValor( Tokens token, TiposValoresIM dato ) {
		 return getValor( token.getLexema(), dato );
	}
	public static ValorIM getValor( String lexema, TiposValoresIM dato ) {
		ValorIM valor;
			switch( dato ) {
				case ent:
					valor = new ValorIM( Ensamblador.nBytesDW, dato );
					valor.representaEntero( Integer.parseInt( lexema ) );
				break;
				case dec:
					valor = new ValorIM( Ensamblador.nBytesDD, dato );
					valor.representaFlotante( Float.parseFloat( lexema ) );
				break;
				case car:
					valor = new ValorIM( Ensamblador.nBytesDB, dato );
					valor.representaCadena( lexema );
				break;
				case hex:
					valor = new ValorIM( Ensamblador.nBytesDW, dato );
					int hex = Integer.parseInt( lexema, 16);
					valor.representaEntero( hex );
				break;
				default: return null;
			}
		return valor;
	}
	public static ValorIM getValorHex( String lexema, byte tam ) {
		ValorIM valor = new ValorIM( tam, TiposValoresIM.hex );
			int hex = Integer.parseInt( lexema, 16);
			valor.representaEntero( hex );
		return valor;
	}
	public static ValorIM getValorDec( String lexema, byte tam ) {
		ValorIM valor = new ValorIM( tam, TiposValoresIM.ent );
		valor.representaEntero( Integer.parseInt( lexema ) );
		return valor;
	}
	public static ValorIM getMem( Atributo atrib ) {
		ValorIM memoria = new ValorIM( Ensamblador.nBytesDir, TiposValoresIM.dir, atrib.getLexema() );
		memoria.representaEntero( atrib.getDirMem() );
		return memoria;
	}
}
