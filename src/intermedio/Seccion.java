package intermedio;
import binario.InstruccionLL;
import estructuras.Cola;

public class Seccion {
	private TiposSecciones seccion;
	private Cola < InstruccionLL > instrucciones;

	public Seccion( TiposSecciones seccion ) {
		this.seccion = seccion;
		this.instrucciones = new Cola< InstruccionLL >();
	}
	public void AgregaInstruccion( InstruccionLL instruccion ) { instrucciones.Mete( instruccion ); }
	public Cola< InstruccionLL > getInstrucciones() { return instrucciones; }
	public TiposSecciones getTipo() { return seccion; }
	public String toString() { return instrucciones.toString(); }
}
