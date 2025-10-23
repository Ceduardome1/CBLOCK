package intermedio;
public enum Nemotecnicos {
	
	FIN_SEG( "", TiposNemotecnicos.FIN ),
	FIN_INST( ";", TiposNemotecnicos.PUNT ),
	SEGMENTO( ":", TiposNemotecnicos.PUNT ),
	SIN_IN( "?", TiposNemotecnicos.PUNT ),
	IN_GRUP ( "(", TiposNemotecnicos.PUNT ),
	FIN_GRUP ( ")", TiposNemotecnicos.PUNT ), 
	IN_CORCH ( "[", TiposNemotecnicos.PUNT ),
	FIN_CORCH ( "]", TiposNemotecnicos.PUNT ),
	CAR ( "'", TiposNemotecnicos.PUNT ),
	SEPARADOR( ",", TiposNemotecnicos.PUNT ),
	
	RES_8("DB", TiposNemotecnicos.NEMO ),         
	RES_16("DW", TiposNemotecnicos.NEMO ),       
	RES_32("DD", TiposNemotecnicos.NEMO ),      
	SUMA("ADD", TiposNemotecnicos.NEMO ),          
	RESTA("SUS", TiposNemotecnicos.NEMO ),   
	MULT("MUL", TiposNemotecnicos.NEMO ), 
	DIV("DIV", TiposNemotecnicos.NEMO), 
	MUEVE("MOV", TiposNemotecnicos.NEMO),
	COMPARA("CMP", TiposNemotecnicos.NEMO),
	MAYOR("JG", TiposNemotecnicos.NEMO),
	MAYOR_IG("JGE", TiposNemotecnicos.NEMO),
	MENOR("JL", TiposNemotecnicos.NEMO),
	MENOR_IG("JLE", TiposNemotecnicos.NEMO),
	IG("JE", TiposNemotecnicos.NEMO),
	DIF("JNE", TiposNemotecnicos.NEMO),
	SALTO("JMP", TiposNemotecnicos.NEMO),
	MUEVE_BYTE("MOV BYTE", TiposNemotecnicos.NEMO),
	CARGAR_DIR("LEA", TiposNemotecnicos.NEMO),
	RELLENA("DUP", TiposNemotecnicos.NEMO), 
	INCREMENTA_INDICE("INC", TiposNemotecnicos.NEMO),
	DECREMENTA_INDICE("DEC", TiposNemotecnicos.NEMO),
	INT("INT", TiposNemotecnicos.NEMO ),
	CALL_SIS("SYSCALL", TiposNemotecnicos.NEMO ), 
	XOR("XOR", TiposNemotecnicos.NEMO),
	
	BASE_16("BX", TiposNemotecnicos.REG),
    BASE_32("EBX", TiposNemotecnicos.REG),
    BASE_64("RBX", TiposNemotecnicos.REG),
    ACUM_16("AX", TiposNemotecnicos.REG),
    ACUM_32("EAX", TiposNemotecnicos.REG),
    ACUM_64("RAX", TiposNemotecnicos.REG),
    H_ACUM("AH", TiposNemotecnicos.REG),
    DATA_16("DX", TiposNemotecnicos.REG),
    DATA_64("RDX", TiposNemotecnicos.REG),
    INDICE_16("SI", TiposNemotecnicos.REG),
    INDICE_64("RSI", TiposNemotecnicos.REG),
    DEST_INDICE_64("RDI", TiposNemotecnicos.REG)
    ;
	
	private String desc;
	private TiposNemotecnicos tipo;
	private Nemotecnicos( String desc, TiposNemotecnicos tipo ) { 
		this.desc = desc;
		this.tipo = tipo;		
	}
	public String toString() { return desc; }
	public TiposNemotecnicos getTipo() { return tipo; }

}
