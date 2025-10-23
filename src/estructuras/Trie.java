package estructuras;
import java.util.HashMap;
public class Trie {
//NODOS:
	private class Nodo {
		private final HashMap< Character, Nodo > caracteres;
		private boolean finPalabra;
			public Nodo() {
				caracteres = new HashMap< Character, Nodo>();
				finPalabra = false;
			}
	}

//TRIE:
private Nodo raiz, actual;
	public Trie() {
		actual = raiz = new Nodo();
	}
	
	public void Mete( String palabra ) {
		Nodo actual = raiz, sig; 
			for( Character c : palabra.toCharArray() ) {
				sig = actual.caracteres.get( c );
					if( sig == null ) {
						Nodo nuevo = new Nodo();
						actual.caracteres.put( c, nuevo );
						sig = nuevo;
					} 
				actual = sig;
			}
		actual.finPalabra = true;
	}
	
	public void ReiniciaActual() {
		actual=raiz;
	}
	public byte BuscaPalabra( char c ) {
			if( ( actual = actual.caracteres.get( c ) ) != null ) {
					if( actual.finPalabra ) {
						//actual=raiz;
						return 0; //EXISTENTE
					}
				return 1; //PARCIAL
			}
		//actual=raiz;	
		return -1; //INEXISTENTE
	}
	
}
