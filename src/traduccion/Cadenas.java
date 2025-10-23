package traduccion;
import binario.*;
import compilador.Traduccion;
import estructuras.Cola;
import intermedio.*;
import lexemas.Alfabeto;
import lexemas.Atributo;
import lexemas.Tokens;

public class Cadenas {
	
	public static void AsignaCadena(CodigoAL inst, Seccion code) {
		Cola<Tokens> args = inst.getArgumentos();
		Tokens destino = args.Saca(); args.Saca();
		Atributo varDestino = Alfabeto.getAtributo( destino );
		Tokens origen = args.Saca();
		Atributo varOrigen = Alfabeto.getAtributo( origen );
			if( varOrigen == null ) {
				String cadena = origen.toString();		
					if( cadena==null || cadena.isEmpty() ) return;
				ValorInmediato( code, varDestino, cadena );
			} else ValorIndirecto( code, varDestino, varOrigen );
	}
	
private static final String descEtiqIn = "cargarCadena", descEtiqFin="finCargarCadena";
private static Etiqueta etiqIn, etiqFin; 
private static int nIteraciones=0;
private static Registro regDest, regDestMem, regOrig, regOrigMem, regAux;
private static ValorIM valor, mem;
	public static void ValorIndirecto( Seccion salida, Atributo destino , Atributo origen ) {
		IniciaRecursos();
		mem = Traduccion.getMem( destino );		
		Traduccion.AgregaCode( salida, OpCodes.LEA_M_REG, regDestMem, null, mem, null, 0, null );
		mem = Traduccion.getMem( origen );		
		Traduccion.AgregaCode( salida, OpCodes.LEA_M_REG, regOrigMem, null, mem, null, 0, null );
		
		etiqIn = Traduccion.AgregaEtiqueta( salida, descEtiqIn+nIteraciones );
		Traduccion.AgregaCode( salida, OpCodes.MOV_REG_RM, regAux, regDest, null, null, 3, null );
		Traduccion.AgregaCode( salida, OpCodes.INC_REG, regDest, null, null, null, 3, null);
		
		valor = Traduccion.getValor( "0", TiposValoresIM.ent );
		Traduccion.AgregaCode( salida, OpCodes.CMP_IM_RM, null, regAux, null, valor, 3, null);
		Traduccion.AgregaCode( salida, OpCodes.JE_JZ, null, null, null, null, 3, null );
		etiqFin = new Etiqueta( descEtiqFin+nIteraciones );
		Traduccion.AgregaSalto( salida, etiqFin );
		
		Traduccion.AgregaCode( salida, OpCodes.MOV_REG_RM, regOrig, regAux, null, null, 3, null );
		Traduccion.AgregaCode( salida, OpCodes.INC_REG, regOrig, null, null, null, 3, null);
		
		Traduccion.AgregaCode( salida, OpCodes.JMP, null, null, null, null, 3, null );
		Traduccion.AgregaSalto( salida, etiqIn );
		
		Traduccion.AgregaEtiqueta( salida, etiqFin );
		nIteraciones++;
	}
	
	private static void IniciaRecursos() {
		if( regDest== null ) regDest = new Registro( Registros.SI, (byte)Ensamblador.nBytesDW );
		if( regDestMem== null ) regDestMem = new Registro( Registros.SI_MEM, (byte)Ensamblador.nBytesDB );
		if( regOrig== null ) regOrig = new Registro( Registros.DI, (byte)Ensamblador.nBytesDW );
		if( regOrigMem== null ) regOrigMem = new Registro( Registros.DI_MEM, (byte)Ensamblador.nBytesDB );
		if( regAux== null ) regAux = new Registro( Registros.ACUM, (byte)Ensamblador.nBytesDB );
	}

	public static void ValorInmediato( Seccion salida, Atributo destino , String cadena ) {
		IniciaRecursos();
		mem = Traduccion.getMem( destino );		
		Traduccion.AgregaCode( salida, OpCodes.LEA_M_REG, regDestMem, null, mem, null, 0, null );
		
		valor = Traduccion.getValor( ""+cadena.charAt(0), TiposValoresIM.car );
		Traduccion.AgregaCode( salida, OpCodes.MOV_IM_REG, regDest, null, null, valor, 3, null );
			for( int i=1,n=cadena.length(); i<n; i++) {
				Traduccion.AgregaCode( salida, OpCodes.INC_REG, regDest, null, null, null, 3, null);
				valor = Traduccion.getValor( ""+cadena.charAt(i), TiposValoresIM.car );
				Traduccion.AgregaCode( salida, OpCodes.MOV_IM_REG, regDest, null, null, valor, 3, null );
			}
	}

}