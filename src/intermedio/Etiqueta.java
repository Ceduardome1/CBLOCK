package intermedio;
import binario.Ensamblador;

public class Etiqueta implements Ensamblador{
	private String desc;
	private short dir;
	
	public Etiqueta( String desc, short dir ) { 
		this.desc = desc; this.dir = dir;
	}

	public Etiqueta(String desc) { this.desc = desc; }

	public String getDesc() { return desc; }

	public short getDir() { return dir; }
	
	public void setDir( short dir ) { this.dir = dir; }
	
	public String toString(){ return desc; }

	public String getBin() { return ""; }

	public String getHex() { return ""; }
}
