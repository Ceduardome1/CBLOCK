package traduccion;
import compilador.Traduccion;
import estructuras.Cola;
import intermedio.*;
import lexemas.CompilException;

public class Code {
private static Seccion code;

	public static void GeneraCodigo( Cola<CodigoAL>.Nodo nodo ) throws CompilException {
		code = new Seccion( TiposSecciones.CODE );
			while( nodo!=null ) {
				CodigoAL inst = nodo.getDato();
					switch( inst.getTipoInst() ) {
						case TiposCodAL.ARIT :
							Aritmetica.AsignaOperacion( inst, code );
				 		break;
						case TiposCodAL.ASIG :
							Cadenas.AsignaCadena( inst, code );
						break;
						case TiposCodAL.IMPRIMIR :
							Impresion.IniciaImpresion( inst, code );
						break;
						case TiposCodAL.LEER :
							Lectura.IniciaLectura( inst, code );
						break;
						case TiposCodAL.IN_COND :
							Comparacion.IniciaCondicion( inst, code );
						break;
						case TiposCodAL.FIN_COND:
							Comparacion.SaltoFinal();
						break; default:
					}
				nodo = nodo.getSig();
			}	
		Salir.Fin( code );
		Traduccion.SigInstruccion( code );
		Traduccion.GuardaSeccion( code );
	}
}
