package lexemas;

public abstract class Tokens implements Operable {
	protected String lexema;
	protected int renglon, columna;
	protected Alfabeto token;
//CONSTRUCTORES:
	public Tokens(String lexema, int renglon, int columna, Alfabeto token) {
		this.lexema=lexema;
		this.token=token;
		this.renglon=renglon;
		this.columna=columna;
	}
	
//METODOS BASE:
	public String getLexema() {
		return lexema;
	}
	public int getRenglon() {
		return renglon;
	}
	public int getColumna() {
		return columna;
	}
	public void setToken( Alfabeto token ) {
		this.token = token;
	}
	public Alfabeto getToken() {
		return token;
	}
	public byte getCodigo() {
		return token.getCodigo();
	}

//ABSTRACTOS:
	public Operadores getTipoOperador() { return Operadores.valorIm; }
}