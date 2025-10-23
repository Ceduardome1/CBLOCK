package intermedio;

import binario.Ensamblador;

public class Salto implements Ensamblador {

	private final short dirAct;
	private final Etiqueta fin;
	
	public Salto(short dirAct, Etiqueta fin) {
		this.dirAct = dirAct;
		this.fin = fin;
	}

	public short getDirAct() { return dirAct; }

	public Etiqueta getFin() { return fin; }

	public String toString() { return fin.toString(); }
	
	@Override
	public String getBin() {
		return BytesDirBin( (short) ( fin.getDir() - dirAct), (byte)4 );
	}

	@Override
	public String getHex() {
		return BytesDirHex( (short) ( fin.getDir() - dirAct), (byte)2 );
	}
	
}
