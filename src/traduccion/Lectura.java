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
import intermedio.CodigoAL;
import intermedio.Seccion;
import lexemas.Alfabeto;
import lexemas.Atributo;
import lexemas.Tokens;

public class Lectura {

	private static Registro regMain, regAux;
	private static Cola< BitsEspeciales > bits;

	public static void IniciaLectura(CodigoAL inst, Seccion code) {
			if( bits == null ) {
				bits = new Cola< BitsEspeciales >();
				bits.Mete( BitsEspeciales.d );
			}
			if( regMain == null )
				regMain = new Registro( Registros.SP, (byte)Ensamblador.nBytesDB );
			if( regAux == null )
				regAux = new Registro( Registros.ACUM, (byte)Ensamblador.nBytesDB );
		Cola<Tokens> args = inst.getArgumentos(); args.Saca(); args.Saca();
		Tokens destino = args.Saca();
		Atributo varDestino = Alfabeto.getAtributo( destino );
		
		ValorIM valor = Traduccion.getValorHex( "01", (byte)Ensamblador.nBytesDB );
		Traduccion.AgregaCode( code, OpCodes.MOV_IM_REG, regMain, null, null, valor, 3, null );
		valor = Traduccion.getValorHex( "21", (byte)Ensamblador.nBytesDB );
		Traduccion.AgregaCode( code, OpCodes.INT_IM, null, null, null, valor, 3, null );
			if( Alfabeto.esValorNum( varDestino.getToken() ) ) {
				valor = Traduccion.getValor( "0", TiposValoresIM.car );
				Traduccion.AgregaCode( code, OpCodes.SUB_IM_RM, regAux, null, null, valor, 3, null );
			}
		valor = Traduccion.getMem( varDestino );
		Traduccion.AgregaCode( code, OpCodes.MOV_IM_RM, regMain, null, valor, null, 0, bits );		
	}
	
}
