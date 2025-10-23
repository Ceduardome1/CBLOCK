package binario;

import lexemas.Operable;
import lexemas.Operadores;

public class Registro implements Ensamblador, Operable {
	private final Registros reg;
	private final byte tam;
	public Registro(Registros reg, byte tam) {
		this.reg = reg;
		this.tam = tam;
	}
	public Registros getReg() {
		return reg;
	}
	public byte getTam() {
		return tam;
	}
	public String toString() {
			if( tam == Ensamblador.nBytesDW )
				return reg.getNemo( 1 );
			if( tam == Ensamblador.nBytesDD )
				return reg.getNemo( 2 );
		return reg.getNemo( 0 );
	}

//ABSTRACTOS:
	public String getBin() { return reg.getBin(); }
	public String getHex() { return reg.getHex(); }
	public Operadores getTipoOperador() { return Operadores.reg; }
	
}
