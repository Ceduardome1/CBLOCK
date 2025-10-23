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
import lexemas.Alfabeto;
import lexemas.Atributo;
import lexemas.Tokens;

public class Comparacion {
	
private static Seccion salida;
private static Registro regMain, regAux;
private static Cola< BitsEspeciales > bits;
private static Etiqueta etiq;
private static final String nomEtiqs="etiqCond";
private static int nCondiciones=0;
	public static void IniciaCondicion( CodigoAL inst, Seccion code ) {
			if( bits == null ) {
				bits = new Cola< BitsEspeciales >();
				bits.Mete( BitsEspeciales.w2 );
			}
			if( regMain == null )
				regMain = new Registro( Registros.ACUM, (byte)Ensamblador.nBytesDW );
			if( regAux == null )
				regAux = new Registro( Registros.BASE, (byte)Ensamblador.nBytesDW );
		salida = code;
		Cola<Tokens>.Nodo nodo = inst.getArgumentos().getInicio();
		nodo=nodo.getSig();
		Tokens primero = nodo.getDato();
		nodo=nodo.getSig();
		Tokens operador = nodo.getDato();
		nodo=nodo.getSig();
		Tokens segundo = nodo.getDato();
		
		MueveReg( primero, regMain );
		MueveReg( segundo, regAux );
		
		Traduccion.AgregaCode( salida, OpCodes.CMP_REG_RM, regAux, regMain, null, null, 3, bits );
		OpCodes operacion=null;
			switch( operador.getToken() ) {
				case MAY:
					operacion = OpCodes.JLE;
				break;
				case MAY_IGUAL:
					operacion = OpCodes.JL;
				break;
				case MEN:
					operacion = OpCodes.JGE;
				break;
				case MEN_IGUAL:
					operacion = OpCodes.JG;
				break;
				case IGUAL:
					operacion = OpCodes.JNE_JNZ;
				break;
				case DIF:
					operacion = OpCodes.JE_JZ;
				break;
				default:
			}
		etiq = new Etiqueta( nomEtiqs+nCondiciones );
		Traduccion.AgregaCode( salida, operacion, null, null, null, null, 3, bits );
		Traduccion.AgregaSalto( salida, etiq);
	}

	private static void MueveReg( Tokens token, Registro reg ) {
		Atributo var = Alfabeto.getAtributo( token );
			if( var == null ) {
				ValorIM valor = Traduccion.getValor( token, 
					token.getToken()==Alfabeto.ENTERO? TiposValoresIM.ent : TiposValoresIM.dec );		
				Traduccion.AgregaCode( salida, OpCodes.MOV_IM_REG, reg, null, null, valor, 3, bits );
			}
			else {
				ValorIM mem = Traduccion.getMem( var );		
				Traduccion.AgregaCode( salida, OpCodes.MOV_REG_RM, reg, null, mem, null, 0, bits );
			}
	}
	
	public static void SaltoFinal() {
		Traduccion.AgregaEtiqueta( salida, etiq);
		nCondiciones++;
	}
}
