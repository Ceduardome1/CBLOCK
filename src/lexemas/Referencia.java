package lexemas;
public class Referencia extends Token {
private Atributo ref;
	public Referencia(Token t, Atributo ref ) {
		super( t.lexema, t.renglon, t.columna, t.token );
		this.ref = ref;
	}
	
	public Atributo getRef() { return ref; }
	
	public Operadores getTipoOperador() { return Operadores.memInd; }
}
