package lexemas;
//TOKENS QUE SI PERTENECEN AL ALFABETO
public class Token extends Tokens {

		public Token( String lexema, int renglon, int columna, Alfabeto token ) {
			super( lexema, renglon, columna, token );
		}
		public Token(Token t) {
			super( t.lexema, t.renglon, t.columna, t.token );
		}
		public Token( String id, Alfabeto token ) {
			this( id, -1,-1,token);
		}
//TO STRING:
		public String getInfo() {
			return "["+renglon+"]["+columna+"]: "+"\""+lexema+"\""+" ES "+token.toString().toUpperCase()+".";
		}
		public String toString() {
			return lexema;
		}
//ABSTRACTO:
	public boolean esAtributo() {return false;}

}