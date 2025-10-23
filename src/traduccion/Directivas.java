package traduccion;
import java.util.HashMap;
import java.util.Map;

import binario.Ensamblador;
import binario.TiposValoresIM;
import binario.ValorIM;
import compilador.Traduccion;
import intermedio.*;
import lexemas.Alfabeto;
import lexemas.Atributo;
import lexemas.CompilException;

public class Directivas {
	public static Seccion directivas;
	private static Nemotecnicos directivaAct;

	public static void GeneraDirectivas() throws CompilException {
		directivas = new Seccion( TiposSecciones.DATA );
		HashMap<String,Atributo> simbolos = Traduccion.tablaSimbolos;
		dirMemAct=0;
				for ( Map.Entry<String, Atributo> entrada : simbolos.entrySet() ) 
					AgregaDirectiva( entrada.getValue() );
		Traduccion.NuevaInstruccion( directivas, dirMemAct );
		Traduccion.GuardaSeccion( directivas );
	}
	
	public static void AgregaDirectiva( Atributo atribAct ) throws CompilException {
			Alfabeto dato = atribAct.getTipoDato(); 
		    	switch( dato ) {
		    		case ENTERO:
		    			nBytes = Ensamblador.nBytesDW;
		    			directivaAct = Nemotecnicos.RES_16;
		    			tipoDato = TiposValoresIM.ent;
		    			ReservaNumerico( atribAct );
		    		break;
		    		case DECIMAL:
		    			nBytes = Ensamblador.nBytesDD;
		    			directivaAct = Nemotecnicos.RES_32;
		    			tipoDato = TiposValoresIM.dec;
		    			ReservaNumerico( atribAct );
		    		break;
		    		case TEXTO:
		    			nBytes = Ensamblador.nBytesCadena;
		    			directivaAct = Nemotecnicos.RES_8;
		    			ReservaCadena( atribAct );
		    		default:
		    	}
	    	GeneraDirMem( atribAct );
	}
	
private static String dirEtiq;
private static TiposValoresIM tipoDato;
	private static void ReservaNumerico( Atributo atribAct ) {		
		dirEtiq = atribAct.toString() +" "+ directivaAct /*+" "+ Nemotecnicos.SIN_IN*/;
		Traduccion.AgregaEtiqueta( directivas, dirEtiq );
		ValorIM vacio = new ValorIM( nBytes, tipoDato  );
		vacio.representaEntero( 0 );
		Traduccion.AgregaArgumento( vacio, (short)nBytes );
	}
	
	private static void ReservaCadena( Atributo atribAct ) {
		dirEtiq = atribAct.toString() +" "+ directivaAct +" "+ Ensamblador.nBytesCadena 
		+" "+ Nemotecnicos.RELLENA +" "+ Nemotecnicos.IN_GRUP 
		+" "+ Ensamblador.carRellenoVacio +" "+ Nemotecnicos.FIN_GRUP;

		Traduccion.AgregaEtiqueta( directivas, dirEtiq );
		ValorIM inCad = new ValorIM( nBytes );
		inCad.iniciaCadena( Ensamblador.carRellenoVacio );
		Traduccion.AgregaArgumento( inCad, (short)nBytes );
	}
	
private static int dirMemAct;
private static int nBytes;
	public static void GeneraDirMem( Atributo atribAct ) throws CompilException {
		atribAct.setBytesRes( nBytes );
		atribAct.setDirMem( dirMemAct );
			dirMemAct+=nBytes;
	//DESBORDA LA PILA .DATA?
		if( dirMemAct > Ensamblador.limBytesData ) Traduccion.ExcepcionDesbData();
	}
}