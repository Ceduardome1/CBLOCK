package intermedio;
import estructuras.Cola;
import lexemas.Alfabeto;
import lexemas.Tokens;

public class CodigoAL {
private TiposCodAL tipoInstruccion;
private Alfabeto tipoDato;
private Cola<Tokens> argumentos;
	public CodigoAL( TiposCodAL tipo, Alfabeto tipoDato ) {
		this.tipoDato = tipoDato;
		this.tipoInstruccion = tipo;
	}
	public void setArgumentos( Cola<Tokens> args ) { argumentos=args; }
	public void setTipoInstruccion( TiposCodAL tipo ) { tipoInstruccion = tipo; }
	public TiposCodAL getTipoInst() {return tipoInstruccion;}
	public Alfabeto getTipoDato() {return tipoDato;}
	public Cola<Tokens> getArgumentos() {return argumentos;}
	public String toString() {
		String salida="INSTRUCCION: "+tipoInstruccion+" DATO: "+tipoDato+"\n";
			if(argumentos!=null) salida+=argumentos.getInfo();
		return salida;
	}
}