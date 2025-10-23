package binario;

import intermedio.Nemotecnicos;

public enum OpCodes {
	MOV_REG_RM( Nemotecnicos.MUEVE, 0b1000_1000, TiposOpCode.xxxx_xxdw_mmregr_m ), 
	MOV_IM_RM( Nemotecnicos.MUEVE, 0b1100_0110, TiposOpCode.xxxx_xxxw_mm_sub_r_m ),
	MOV_IM_REG( Nemotecnicos.MUEVE, 0b0101_0000, TiposOpCode.xxxx_wreg ),
	LEA_M_REG( Nemotecnicos.CARGAR_DIR, 0b1000_1101, TiposOpCode.xxxx_xxxx_mmregr_m ),
	INC_REG( Nemotecnicos.INCREMENTA_INDICE, 0b0100_0000, TiposOpCode.xxxx_xreg ),
	DEC_REG( Nemotecnicos.DECREMENTA_INDICE, 0b0100_1000, TiposOpCode.xxxx_xreg ),
	INT_IM( Nemotecnicos.INT, 0b1100_1101, TiposOpCode.xxxx_xxxx ),
	CALL_SIS( Nemotecnicos.CALL_SIS, 0b10011000, TiposOpCode.xxxx_xxxx ), 
	XOR( Nemotecnicos.XOR, 0b0011_0000, TiposOpCode.xxxx_xxdw_mmregr_m ),
	ADD_REG_RM( Nemotecnicos.SUMA, 0b0000_0000, TiposOpCode.xxxx_xxdw_mmregr_m ), 
	ADD_IM_RM( Nemotecnicos.SUMA, 0b1000_0000, TiposOpCode.xxxx_xxsw_mm_reg_r_m ),
	SUB_REG_RM( Nemotecnicos.RESTA, 0b0010_1000, TiposOpCode.xxxx_xxdw_mmregr_m ), 
	SUB_IM_RM( Nemotecnicos.RESTA, 0b1000_0000, TiposOpCode.xxxx_xxsw_mm_reg_r_m ),
	CMP_REG_RM( Nemotecnicos.COMPARA, 0b0011_1000, TiposOpCode.xxxx_xxdw_mmregr_m ),
	CMP_IM_RM( Nemotecnicos.COMPARA, 0b1000_0000, TiposOpCode.xxxx_xxxw_mm_sub_r_m ),
	MUL_RM_REG( Nemotecnicos.MULT, 0b1111_0110, TiposOpCode.xxxx_xxxw_mm_sub_r_m ),
	DIV_RM_REG( Nemotecnicos.DIV, 0b1111_0110, TiposOpCode.xxxx_xxxw_mm_sub_r_m ),
	
	JE_JZ( Nemotecnicos.IG, 0x74, TiposOpCode.xxxx_xxxx ),
	JNE_JNZ( Nemotecnicos.DIF, 0x75, TiposOpCode.xxxx_xxxx ),
	JL( Nemotecnicos.MENOR, 0x7C, TiposOpCode.xxxx_xxxx ),
	JGE( Nemotecnicos.MAYOR_IG, 0x7D, TiposOpCode.xxxx_xxxx ),
	JLE( Nemotecnicos.MENOR_IG, 0x7E, TiposOpCode.xxxx_xxxx ),
	JG( Nemotecnicos.MAYOR, 0x7F, TiposOpCode.xxxx_xxxx ),
	JMP( Nemotecnicos.SALTO, 0xE9, TiposOpCode.xxxx_xxxx );
	
	public boolean usaDireccionamiento( OpCodes op) {
		switch(op) {
				case MOV_REG_RM: case MOV_IM_RM: 
				case LEA_M_REG:  case XOR:
				case ADD_REG_RM: case ADD_IM_RM: 
				case SUB_REG_RM: case SUB_IM_RM:
				case CMP_REG_RM: case CMP_IM_RM: 
				case MUL_RM_REG: case DIV_RM_REG:
					return true;
				default:
			}
		return false;
	}
	
	public static String getSubOpCode( OpCodes op ) {
		int sub=0;
		switch(op) {
			case MOV_IM_RM: sub=0; break;	
			case ADD_IM_RM: sub=0; break;
			case SUB_IM_RM: sub=5; break;
			case CMP_IM_RM: sub=7; break;
			case MUL_RM_REG: sub=4; break;
			case DIV_RM_REG: sub=6; break;
			default: return "";
		}
		return String.format("%3s", Integer.toBinaryString( sub ) ).replace(" ","0");
	}
	
	private char cod;
	private TiposOpCode tipo;
	private Nemotecnicos nemo;
	private OpCodes( Nemotecnicos nemo, int cod, TiposOpCode tipo ) { this.nemo = nemo; this.cod = (char)cod; this.tipo = tipo; }	
	public TiposOpCode GetTipoOp() { return tipo; }
	
	public char getOpCode() { return cod; }
	
	public String getBin() { return Integer.toBinaryString(cod); }

	public String getHex() { return ""; }
	
	public String toString() { return nemo.toString(); }
}
