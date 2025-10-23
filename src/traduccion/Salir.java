package traduccion;

import binario.*;
import compilador.Traduccion;
import intermedio.Seccion;

public class Salir {
	private static Registro ah;

	public static void Fin( Seccion salida ) {
			if( ah==null )
				ah = new Registro( Registros.SP, (byte)Ensamblador.nBytesDB );			
		ValorIM valor = Traduccion.getValorHex( "4C", (byte)Ensamblador.nBytesDB );
		Traduccion.AgregaCode( salida, OpCodes.MOV_IM_REG, ah, null, null, valor, 3, null );
		valor = Traduccion.getValorHex( "21", (byte)Ensamblador.nBytesDB );
		Traduccion.AgregaCode( salida, OpCodes.INT_IM, null, null, null, valor, 3, null );
	}
}
