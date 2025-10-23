package intermedio;
public enum TiposNemotecnicos {
	NEMO("Nemotecnico"),
	REG("Registro"),
	CAR("Caracter"),
	NUM("Numero"),
	MEM("Memoria"),
	PUNT("Puntuacion"),
	ETIQ("Etiqueta"),
	FIN("Fin Seccion"); 
	
	private String desc;
	private TiposNemotecnicos( String desc ) {this.desc = desc;}
	public String toString() { return desc; }
}
