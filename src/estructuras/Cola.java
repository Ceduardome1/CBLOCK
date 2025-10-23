package estructuras;
public class Cola <T>{
//NODO:
	public class Nodo {
		private T dato; 
		private Nodo sig;
			public Nodo(T dato) {
				this.dato=dato;
				this.sig=null;
			}
		//GET/SET:
			public Nodo getSig() {
				return sig;
			}
			public T getDato() {
				return dato;
			}
			public void setSig(Nodo n) {
				this.sig=n;
			}
	}
//COLA:
private Nodo inicio,fin;
	public Cola(Nodo inicio) {
		this.inicio=this.fin=inicio;
	}
	public Cola() {
		this(null);
	}
//METODOS:	
	public void Mete( T dato ) {
		Nodo nuevo = new Nodo( dato );
				if( inicio==null ) this.inicio=nuevo; 
				else fin.sig=nuevo;
			this.fin=nuevo;
	}
	public T Saca() {
			if( inicio==null ) return null;
		T auxDato=inicio.dato;
		inicio=inicio.sig;	
		return auxDato;
	}
	public T Tope() {
			if( inicio==null ) return null;
		return inicio.dato;
	}
	public boolean ultimoElemento() {
		return (inicio==fin);
	}
	public void BorraTope() {
			if( inicio==null ) return;
		inicio=inicio.sig;	
	}
	public void VaciaCola() {
		inicio=fin=null;
	}
//GET:
	public Nodo getInicio() {
		return inicio;
	}
	public Nodo getFin() {
		return fin;
	}
	public String getInfo() {
		String salida=""; 
			if( inicio==null ) return salida+"La cola esta vacia.\n";
		Nodo auxNodo=inicio;
			for( int i=0; auxNodo!=null; auxNodo=auxNodo.sig,i++ ) {
				salida+="["+i+"]: ";
				salida+=auxNodo.dato+" ";
				salida+="\n";
			}
		return salida;
	}
//TO STRING:
	public String toString() {
		String salida=" "; 
			if( inicio==null ) return salida+"La cola esta vacia.\n";
		Nodo auxNodo=inicio;
			for( ; auxNodo!=null; auxNodo=auxNodo.sig )
				salida+=auxNodo.dato+" ";
		return salida;
	}
}