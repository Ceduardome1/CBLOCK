package estructuras;
public class Lista <T>{
//NODO:
public class Nodo{
	private T dato; 
	private int clave,frec;
	private Nodo sig;
	//CONSTRUCTORES:
		public Nodo(T dato, int clave) {
			this.clave=clave;
			this.dato=dato;
			this.frec=0;
			this.sig=null;
		}
		public Nodo(T dato) {
			this(dato,-1);
		}
		public 	Nodo(int clave) {
			this(null,clave);
		}
		public 	Nodo() {
			this(-1);
		}
	//GET/SET:
		public T getDato() {
			return dato;
		}
		public Nodo getSig() {
			return sig;
		}
		public int getClave() {
			return clave;
		}
		public void IncFrec() {
			frec++;
		}
		public int getFrec() {
			return frec;
		}
}
//LISTA:
	private Nodo inicio,fin;
		//CONSTRUCTORES:
			public  Lista(Nodo inicio) {
				//AÑADE PRIMER NODO:
				this.inicio=this.fin=inicio;
			}
			public Lista() {
				this(null);
			}
//METODOS:	
			public boolean Mete(Nodo nuevo) {
				Nodo sig,ant;
				//MIENTRAS ACTUAL SEA MAYOR AL SIGUIENTE RECORRE	
					for(sig=inicio,ant=null; (sig!=null && nuevo.clave>sig.clave); ant=sig,sig=sig.sig);
				//SI ANTERIOR ES DIFERENTE DE NULL
					if(sig!=inicio) ant.sig=nuevo;
					else inicio=nuevo;
				nuevo.sig=sig;	
				return true;
			}
			public boolean MeteSinRepeticion(Nodo nuevo) {
			//VERSION QUE VALIDA LOS 3 CASOS:
				//ES EL PRIMER DATO?
					if( inicio==null ) {
						this.inicio=this.fin=nuevo;
						return true;
					} //YA HAY DATOS.
				//LA CLAVE ES IGUAL AL INICIO O AL FINAL?
					if(nuevo.clave == this.inicio.clave ){
						inicio.IncFrec(); return false;
					}
					else if( nuevo.clave == this.fin.clave ) {
						fin.IncFrec(); return false;
					}
				//INSERCION AL INICIO?
					if( nuevo.clave < this.inicio.clave ) {
						nuevo.sig=inicio;
						inicio=nuevo;
					} 				
				//INSERCION AL FINAL?
					else if(nuevo.clave > this.fin.clave) {
						fin.sig=nuevo; fin=nuevo;
					}
					//INSERCION AL MEDIO:
					else {//COMO YA VALIDO LO ANTERIOR PUEDO ASUMIR QUE:
						Nodo sig=inicio.sig; Nodo ant=inicio;
						//MIENTRAS ACTUAL SEA MAYOR AL SIGUIENTE RECORRE	
							for(; nuevo.clave>sig.clave; ant=sig,sig=sig.sig);
						//SI LAS ULTIMAS 2 CLAVES SON IGUALES NO AGREGA EL NODO
							if(nuevo.clave==sig.clave) {
								sig.IncFrec(); return false;
							}
						ant.sig=nuevo;
						nuevo.sig=sig;
					}
				return true;
			}	
			
			public Nodo Busca(int clave) {
				Nodo nodo=inicio;
					for(; nodo!=null; nodo=nodo.sig)
						if(clave==nodo.clave) return nodo;
				return null;
			}
			public boolean Elimina(int clave) {
				Nodo actual=inicio,ant=null;
				for(;!(actual==null || clave==actual.clave); ant=actual, actual=actual.sig); 
			//ENCONTRO LA CLAVE?
				if(actual==null) return false;
			//RESCATA LO QUE HAY DESPUES DE SIG Y BORRA SIG
				if(ant!=null)ant.sig=actual.sig; 
				if(inicio==actual) inicio=actual.sig; 
			return true;
			}
//MOSTRAR:
			public String toString() {
				String salida=""; 
					if( inicio==null ) return salida+"La lista esta vacia.\n";
				Nodo auxNodo=inicio;
					for(int i=0; auxNodo!=null; auxNodo=auxNodo.sig,i++) {
						salida+="["+i+"]: ";
						salida+=auxNodo.dato+"\n";
					}
				return salida;
			}
	}
