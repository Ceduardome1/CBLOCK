package lexemas;
public class Atributo extends Token {
	private int nivelBloque, iBloque; 
	private Alfabeto tipoDato;
	private Integer dirMem;
	private Integer bytesReservados;
	private boolean inicializado;
	private boolean ambitoLocal;
	public Atributo(Token t, Alfabeto tipoDato, int nivelBloque, int iBloque ){
		super( t ); 
		this.tipoDato = tipoDato;
		this.nivelBloque=nivelBloque;
		this.iBloque=iBloque;
		ambitoLocal = false;
		inicializado = false;
		bytesReservados=dirMem=null;
	}
	public Atributo( String id, Alfabeto token ) {
		super( id, token );
		this.tipoDato = token;
		this.nivelBloque=0;
		this.iBloque=0;
		ambitoLocal = false;
		inicializado = false;
		bytesReservados=dirMem=null;	
	}
	public Atributo(Atributo a){
		super( (Token) a );
		this.nivelBloque=a.nivelBloque;
		this.iBloque = a.iBloque;
		dirMem=a.getDirMem();
		bytesReservados = a.getBytesRes();
	}

	public String getInfo() { return "\""+lexema+"\" ( "+tipoDato+" )"; }
	public String toString() { return lexema; }
	public void setDirMem( Integer dir ) { dirMem = dir;}
	public Integer getDirMem() {return dirMem;}
	public void setBytesRes( Integer n ) { bytesReservados = n;}
	private Integer getBytesRes() {return bytesReservados;}
	public boolean isAmbitoLocal() {return ambitoLocal;}
	public void setAmbitoLocal() {this.ambitoLocal = true;}
	public boolean estaInicializada() { return inicializado;}
	public boolean inicializada() {return inicializado;}
	public void setInicializada() { inicializado=true;} 
	public int getIBloque() {return iBloque;}
	public int getNivelBloque() {return nivelBloque;}
	public String getClave() {return nivelBloque+""+iBloque+lexema; }
	public Alfabeto getTokenOriginal() { return token; }
	public Alfabeto getToken() { return tipoDato; }
	public Alfabeto getTipoDato() { return tipoDato; }

//ABSTRACTO:
	public Operadores getTipoOperador() { return Operadores.memIm; }
}