package binario;
import estructuras.Cola;

public class InstruccionLL implements Ensamblador {
private final short dir;
private final Cola< Ensamblador > argumentos;
	public InstruccionLL( Cola< Ensamblador > argumentos, short dir) {
		this.argumentos = argumentos;
		this.dir = dir;
	}	
	public InstruccionLL ( short dir ) { this( new Cola<Ensamblador>(), dir ); }
	public void AgregaArgummento( Ensamblador arg ) { argumentos.Mete( arg ); }
	public short getDir() { return dir; }
	public Cola< Ensamblador > getArgumentos(){ return argumentos; }
	
	public String getDirBin() {
		return BytesBin( dir, (byte)2, (byte)4 );
	}

	public String getDirHex() {
		return BytesHex( dir, (byte)2, (byte)2 );
	}

	public String getBin() {
		String salida="";
		Cola<Ensamblador>.Nodo nodo = argumentos.getInicio();
			for(; nodo!=null; nodo = nodo.getSig() )
				salida+=nodo.getDato().getBin();
		return salida;
	}
	
	public String getHex() {
		String salida="";
		Cola<Ensamblador>.Nodo nodo = argumentos.getInicio();
			for(; nodo!=null; nodo = nodo.getSig() )
				salida+=nodo.getDato().getHex();
		return salida;
	}
	
	public String toString() {  return (argumentos.getInicio()==null)? "":argumentos.toString(); }
}