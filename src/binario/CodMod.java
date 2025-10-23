package binario;
import estructuras.Cola;
import rutinas.Validaciones;

public class CodMod implements Ensamblador {
private OpCodes code;
private Registro destino;
private Registro origen;
private ValorIM memoria;
private ValorIM valor;
private Cola< BitsEspeciales > encendidos;
private char mm, opCode;

	public CodMod( OpCodes code, Registro reg, Registro r_m, int mm, Cola< BitsEspeciales > especiales, ValorIM memoria, ValorIM valor ) {
		this.code = code;
		this.destino = this.reg = reg;
		this.origen = this.rm = r_m;
		this.memoria = memoria;
		this.valor = valor; 
		this.mm = (char)mm;
		encendidos = especiales;
		ArmaCode();
	}
	public CodMod( OpCodes code, Registro reg, Registro r_m, int mm, Cola< BitsEspeciales > especiales ) {
		this(code, reg, r_m, mm,  especiales, null, null );
	}
	public CodMod( OpCodes code, Registro reg, Registro r_m, int mm ) {
		this(code, reg, r_m, mm,  new Cola<BitsEspeciales>() );
	}
	public CodMod( OpCodes code, Registro reg, Registro r_m ) {
		this(code, reg, r_m, 0,  new Cola<BitsEspeciales>() );
	}

	public void AgregaEspecial( BitsEspeciales bit ) { encendidos.Mete( bit ); }
	
	public void ArmaCode() {
		opCode = code.getOpCode();
		Cola<BitsEspeciales>.Nodo nodo = (encendidos==null)? null : encendidos.getInicio();			
			for(; nodo!=null; nodo=nodo.getSig() ) {
				BitsEspeciales bit = nodo.getDato();
				opCode |= (1 << bit.getIBit());
					if( bit == BitsEspeciales.d ) {
						Registro aux = origen;
						origen = destino;
						destino = aux;
					}
			}	
	}
	
	private Registro reg, rm;
	public String getCode() {
		String mod="";
		if( code.GetTipoOp() != TiposOpCode.xxxx_wreg
		&& code.GetTipoOp() != TiposOpCode.xxxx_xreg
		&& code.GetTipoOp() != TiposOpCode.xxxx_xxxx
		&& code.GetTipoOp() != TiposOpCode.xxxx_xxxx
		) { //<-CODIGO CON MODALIDAD
			String binMod = String.format("%2s", Integer.toBinaryString( mm ) ).replace(" ","0");
			String binReg;
				if( code.GetTipoOp() == TiposOpCode.xxxx_xxxw_mm_sub_r_m )
					binReg =  OpCodes.getSubOpCode( code );
				else binReg = ( reg == null )? Registros.D16.getBin() : reg.getBin();
			String binR_M = ( rm == null )? Registros.D16.getBin() : rm.getBin();
			mod = binMod+ sepByte + binReg + sepByte + binR_M+ sepByte;
		} //CODIGO DIRECTO
		else if( destino!=null ) opCode |= destino.getReg().getCode() & 0b111; //xxxx xrrr
		String salida = BytesBin( opCode, (byte)8 );
		return salida+mod;
	}
	
	public String getArgs() {
		String salida ="";
			if( memoria!=null ) salida += memoria.getBin();
			if( valor!=null ) salida += valor.getBin();
		return salida;
	}
	
	public String getBin() {
		return getCode() + getArgs();
	}

	public String getHex() {
		int bin = (int)Integer.parseInt( 
			Validaciones.ParteNumerica( getCode() ), 2 
		);
		String hex = BytesHex( bin, (byte)2 );
			if ( memoria != null )
				hex += memoria.getHex() + sepByte;
			if( valor != null )
				hex += valor.getHex() + sepByte;
		return hex; 
	}
	
	public String toString() {
		String salida = code.toString()+" ";
			if(destino!=null) salida += destino.toString()+ sepByte;
			if(memoria!=null) salida += memoria.toString()+ sepByte;
			if(origen!=null) salida += origen.toString()+ sepByte;
			if(valor!=null) salida += valor.toString()+ sepByte;
		return salida;
	}

	public int getTam() {
		int tam = 
			( code.GetTipoOp() != TiposOpCode.xxxx_wreg
			&& code.GetTipoOp() != TiposOpCode.xxxx_xreg
			&& code.GetTipoOp() != TiposOpCode.xxxx_xxxx
			&& code.GetTipoOp() != TiposOpCode.xxxx_xxxx )? 2 : 1;
		
			if( memoria!=null ) tam+=memoria.getTam();
			if( valor!=null ) tam+=valor.getTam();
		return tam;
	}
}
