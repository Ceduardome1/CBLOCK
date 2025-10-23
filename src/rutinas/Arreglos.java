/*
 * ID: 22170724.
 * ALUMNO: MEZA ESCOBAR CÉSAR EDUARDO
 * DOCENTE: DR.CLEMENTE GARCIA GERARDO.
 * ENTREGA: 24/02/25. 
 * DESCRIPCION: RUTINAS DE ARREGLOS
 */
package rutinas;
public class Arreglos {

	public static < Dato extends Comparable<Dato> > boolean BusquedaSecuencial ( Dato [] arreglo, Dato dato  ) {
			if( dato==null ) return false;
			
			for( int i=arreglo.length-1; i>=0; i-- ) {
				if(arreglo[i]==null) continue;
				if( dato.compareTo( arreglo[i] )==0 ) return true;
			}
			
		return false;
	}
	
}