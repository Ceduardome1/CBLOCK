package binario;

public enum Registros implements Ensamblador {
//MM=3
	ACUM( new String[] { "AL", "AX", "EAX" }, 0),
    CONT( new String[] { "CL", "CX", "ECX" }, 1),
    DATA( new String[] { "DL", "DX", "EDX" }, 2),
    BASE( new String[] { "BL", "BX", "EBX" }, 3),
    SP( new String[] { "AH", "SP", "ESP" }, 4),
    BP( new String[] { "CH", "BP", "EBP"}, 5),
    SI( new String[] { "DH" , "SI", "ESI" }, 6),
    DI( new String[] { "BH", "DI", "EDI" }, 7),
//MM=0
    BX_SI( new String[] { "BX + SI" }, 0),
    BX_DI( new String[] { "BX + DI" }, 1),
    BP_SI( new String[] { "BP + SI" }, 2),
    BP_DI( new String[] { "BP + DI" }, 3),
	SI_MEM( new String[] { "SI" }, 4),
	DI_MEM( new String[] { "DI" }, 5),
	D16( new String[] { "MEMORIA" }, 6),
	BX_MEM( new String[] { "BX" }, 7);
	
    private String[] nemo;
    private byte cod;

    private Registros(String nemo[], int cod) {
        this.nemo = nemo;
        this.cod = (byte) cod;
    }

    public byte getCode() { return cod; }

	public String getBin() {
		return String.format("%3s", Integer.toBinaryString( cod ) ).replace(' ', '0');
	}

	public String getHex() { return ""; }

	public String getNemo( int pos ) { 
		return ( pos < nemo.length )? nemo[pos] : "" ; 
	}
}
