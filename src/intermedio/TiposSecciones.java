package intermedio;
public enum TiposSecciones {
	TITULO("TITLE"),
	DATA("DATA"),
	CODE("CODE"),
	INICIO("STARTUP"),
	TEXT("TEXT")
	;
	private String clave;
	private TiposSecciones( String clave ) {this.clave = clave;}
	public String toString() {return "."+clave;}
}
