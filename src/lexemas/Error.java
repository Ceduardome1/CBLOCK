package lexemas;
public class Error {
private static String tiposErr[] = { "Léxico", "Sintactico", "Semantico", "Compilacion" };
private Tokens token;
private String detalles;
private byte tipoErr;
	public Error(Tokens token,byte tipoErr,String detalles) {
		this.token=token;
		this.tipoErr=tipoErr;
		this.detalles=detalles;
	}

//METODOS PROPIOS:
	public String getTipoErr() {
		return tiposErr[ tipoErr ];
	}
	public String vEsperado() {
		return detalles;
	}
	public String toString() {
		String secuencia;
			if(token!=null) {
				secuencia="LINEA: [%04d][%04d]. ERROR: %s\nLEXEMA: %s TOKEN: %s\nDETALLES: %s";
					return String.format(secuencia,token.getRenglon(),token.getColumna(),getTipoErr()+'.',"\""+token.getLexema()+"\".", token.getToken().toString() +'.',detalles+".\n");
			}
			else {
				secuencia="ERROR: %s\nDETALLES: %s";
					return String.format( secuencia, getTipoErr()+'.', detalles+".\n");
			}
	}
}
