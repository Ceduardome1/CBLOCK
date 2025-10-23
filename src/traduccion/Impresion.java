package traduccion;
import binario.BitsEspeciales;
import binario.Ensamblador;
import binario.OpCodes;
import binario.Registro;
import binario.Registros;
import binario.TiposValoresIM;
import binario.ValorIM;
import compilador.Traduccion;
import estructuras.Cola;
import intermedio.*;
import lexemas.*;

public class Impresion {
private static Seccion salida;
private static Cola< BitsEspeciales > bits;
private static Tokens imprimir;
private static Atributo origen;
private static boolean esMem;

	public static void IniciaImpresion(CodigoAL inst, Seccion code) throws CompilException {
		salida = code;
		Cola<Tokens>.Nodo nodo = inst.getArgumentos().getInicio();
		nodo = nodo.getSig(); nodo = nodo.getSig();
		imprimir = nodo.getDato();
		origen=Alfabeto.getAtributo( imprimir );
		
		InicializaRecursos();
		esMem = ( origen != null );
		Alfabeto dato=esMem?
			origen.getToken() : imprimir.getToken();
				switch( dato ) {
					case TEXTO: 
						ImprimirCadena();
						return;
					case ENTERO: case DECIMAL:
						ImprimirNumero();
						return;
					default: return;
				}
	}

private static void InicializaRecursos() throws CompilException {
		if( dx==null )
			dx = new Registro( Registros.DATA, (byte)Ensamblador.nBytesDW );
		if( dl==null )
			dl = new Registro( Registros.DATA, (byte)Ensamblador.nBytesDB );
		if( di==null )
			di = new Registro( Registros.DI, (byte)Ensamblador.nBytesDW );
		if( diMem==null )
			diMem = new Registro( Registros.DI_MEM, (byte)Ensamblador.nBytesDB );
		if( ax==null )
			ax = new Registro( Registros.ACUM, (byte)Ensamblador.nBytesDW );
		if( al==null )
			al = new Registro( Registros.ACUM, (byte)Ensamblador.nBytesDB );
		if( ah==null )
			ah = new Registro( Registros.SP, (byte)Ensamblador.nBytesDB );
		if( cx==null )
			cx = new Registro( Registros.CONT, (byte)Ensamblador.nBytesDW );
		if( ch==null )
			ch = new Registro( Registros.BP, (byte)Ensamblador.nBytesDB );
		if( buffer==null ) {
			buffer = new Atributo( clave, Alfabeto.TEXTO );
			Directivas.AgregaDirectiva( buffer );
			Traduccion.AgregaSimbolo( clave, buffer );
		}
		if( bits == null ) {
			bits = new Cola< BitsEspeciales >();
			bits.Mete( BitsEspeciales.w1 );
		}
}

private static final String clave="buffer";
private static ValorIM valor, mem;
private static Atributo buffer;
private static Registro dx, dl, di, diMem, ax, al, ah, cx, ch;

	public static void ImprimirNumero() {
		ConvertirNumero();
		MostrarPantalla();
	}
	
	public static void ImprimirCadena() {
		//RESERVAR MEMORIA:
			if( !esMem ) {
				origen = buffer;
					if( imprimir.getToken() == Alfabeto.TEXTO )
						Cadenas.ValorInmediato( salida, buffer, imprimir.getLexema() );
					else ConvertirNumero();
			}
		MostrarPantalla();
	}
	
	private static void MostrarPantalla() {
		valor = Traduccion.getValorHex( "09", (byte)Ensamblador.nBytesDB );
		Traduccion.AgregaCode( salida, OpCodes.MOV_IM_REG, ah, null, null, valor, 3, null );
		mem = Traduccion.getMem( origen );		
		Traduccion.AgregaCode( salida, OpCodes.LEA_M_REG, dx, null, mem, null, 0, null );
		valor = Traduccion.getValorHex( "21", (byte)Ensamblador.nBytesDB );
		Traduccion.AgregaCode( salida, OpCodes.INT_IM, null, null, null, valor, 3, null );
	}

private static final String descEtiq = "convertirNum";
private static Etiqueta etiq; 
private static int nIteraciones=0;
	public static void ConvertirNumero() {
		origen=buffer;
			if( esMem ) {
				mem = Traduccion.getMem( Alfabeto.getAtributo( imprimir ) );		
				Traduccion.AgregaCode( salida, OpCodes.MOV_REG_RM, ax, null, mem, null, 0, bits );
			} else {
				valor = Traduccion.getValor( imprimir.getLexema(), TiposValoresIM.ent );
				Traduccion.AgregaCode( salida, OpCodes.MOV_IM_REG, ax, null, null, valor, 3, bits );
			}
		mem = Traduccion.getMem( origen );		
		Traduccion.AgregaCode( salida, OpCodes.LEA_M_REG, diMem, null, mem, null, 0, null );
		valor = Traduccion.getValor( "10", TiposValoresIM.ent );
		Traduccion.AgregaCode( salida, OpCodes.MOV_IM_REG, cx, null, null, valor, 3, bits );
		
		etiq = Traduccion.AgregaEtiqueta( salida, descEtiq+nIteraciones );
		Traduccion.AgregaCode( salida, OpCodes.XOR, dx, dx, null, null, 3, bits );
		Traduccion.AgregaCode( salida, OpCodes.DIV_RM_REG, null, cx, null, null, 3, bits );
		valor = Traduccion.getValor( "0", TiposValoresIM.car );
		Traduccion.AgregaCode( salida, OpCodes.ADD_IM_RM, null, dx, null, valor, 3, bits );
		Traduccion.AgregaCode( salida, OpCodes.DEC_REG, null, diMem, null, null, 0, null );
		
		Traduccion.AgregaCode( salida, OpCodes.MOV_REG_RM, di, dl, null, null, 0, null );
		
		valor = Traduccion.getValor( "0", TiposValoresIM.ent );
		Traduccion.AgregaCode( salida, OpCodes.CMP_IM_RM, null, ax, null, valor, 3, null);
		Traduccion.AgregaCode( salida, OpCodes.JE_JZ, null, null, null, null, 3, null );
		Traduccion.AgregaSalto( salida, etiq );

		nIteraciones++;
	}

}
