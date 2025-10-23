package intermedio;
public enum TiposCodAL {
	ASIG("ASIGNACION"),
	ARIT("ARITMETICA"),
	IMPRIMIR("IMPRIMIR"),
	LEER("LEER"),
	IN_COND("CONDICION"),
	FIN_COND("FIN CONDICION")
	;
	private String clave;
	private TiposCodAL( String clave ) {this.clave = clave;}
	public String toString() {return clave;}
}
