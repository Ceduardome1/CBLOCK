package compilador;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import estructuras.*;
import graficos.*;
import intermedio.Seccion;
import lexemas.*;

public class Compilador extends JFrame implements Formato {
	private static final long serialVersionUID = 1L;
	private static int iter;
	private Dimension dimVentMax;
	private Dimension dimVentMin;
	private Dimension dimVentAct;		
	private Control panelControl;
	private Editor panelEditor;
	private JTextArea entradaTxt;
	private JTextPane salidaTxt;
	private JButton botones[];
	private Tabla tablas[];

//COMPONENTES:
	public Compilador( int xVent, int yVent ){
		super("C BLOCK");
		setLayout( new BorderLayout() );
		inVars();
		setDimVentana( xVent, yVent );
		construirComps();
		comportamientoBotones();
		existenErrores=false;
		setLocationRelativeTo( null );
		setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
		setVisible(true);
	}
	public Compilador(){
		this(0,0);
	}
	private void inVars() {
		dimVentMax = new Dimension();
		dimVentMin = new Dimension();
		dimVentAct = new Dimension();
		dimVentMax=java.awt.Toolkit.getDefaultToolkit().getScreenSize();
		dimVentMin.setSize( dimVentMax.getWidth() * propMinVentXY[0], dimVentMax.getHeight() * propMinVentXY[1] );
		dimVentMax.setSize( dimVentMax.getWidth()*propMaxVentXY[1], dimVentMax.getHeight()*propMaxVentXY[1]);
	}
	private void setDimVentana(int wVent, int hVent) {
		setSize(wVent, hVent);	
		if ( wVent < dimVentMin.getWidth() ) setSize( (int)dimVentMax.getWidth(), (int)dimVentMax.getHeight());  
		else if ( wVent > dimVentMax.getWidth() ) setSize( (int)dimVentMax.getWidth(), (int)dimVentAct.getHeight());  
		else if ( hVent < dimVentMin.getHeight() ) setSize( (int)dimVentMax.getWidth(), (int)dimVentMax.getHeight());
		else if ( hVent > dimVentMax.getHeight() ) setSize( (int)dimVentAct.getWidth(), (int)dimVentMax.getHeight());
		setPreferredSize(dimVentAct);
	}

private JPanel panelResultados, panelTablas;
private Tabla panelTablaSimbolos;
private Resultado resultado;
private ResultadoIntermedio resInterm;

	private void construirComps() {
		JPanel contenido = new JPanel( new GridBagLayout() );
		panelResultados = new JPanel( new GridLayout(0,1) );
		panelTablas = new JPanel( new GridLayout(0,1) );
		panelControl = new Control();
		tablas = new Tabla[2];  //[0]->Tokens, [1]->SIMBOLOS
		String[][] encabezados= {
			{"Renglon", "Columna", "Lexema", "Token"},
			{"Clave Generada", "Tipo dato", "Direccion de memoria"}
		};
		String[]descripciones= { "Tokens" , "Tabla de Simbolos" };
			for( iter=0; iter<tablas.length; iter++ )
				tablas[ iter ] = new Tabla( encabezados[iter], descripciones[iter], colorFondoSubtitulo, null );	
		panelTablas.add( tablas[0] );
		panelTablaSimbolos = tablas[1];
		
		panelEditor = new Editor( panelControl );
		entradaTxt = panelEditor.getEntradaTxt();
		botones = panelControl.getBotones();
		salidaTxt = panelControl.getSalida();
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.fill = GridBagConstraints.BOTH;
		gbc.anchor = GridBagConstraints.CENTER;
		gbc.insets = new Insets(pxMargen, pxMargen, pxMargen, pxMargen);
		gbc.gridx=0; gbc.gridy=0; gbc.weighty=1; gbc.weightx=1;
		contenido.add(panelEditor, gbc);
		
		gbc.gridx=1; gbc.weightx=49;
		panelResultados.add( panelTablas );
		contenido.add(panelResultados, gbc);  
		add( contenido, BorderLayout.CENTER );
		add( panelControl, BorderLayout.SOUTH );
	}
	public Control getPanelControl(){return panelControl;}
//BOTONES:
		public static Cola<lexemas.Error> errores; 
		public static Cola<Tokens> tokens;
		public static Cola< Seccion > codTraducido;
		public static HashMap<String, Atributo> tablaSimbolos;
		private static boolean existenErrores; 
		private static String errorComp;
		private static Color color;
	
	private void comportamientoBotones() {
		
	//LEXICO:
		botones[0].addActionListener( new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				analisisLexico();
					if(!existenErrores) 
						errorComp+="No existen errores léxicos.";
				
				panelTablas.remove( panelTablaSimbolos );
				panelTablas.revalidate();
				resultadosAnalisis();
			}
		});
		
	//SINTACTICO:
		botones[1].addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				analisisSintactico();
					if (!existenErrores) 
						errorComp="No existen errores sintacticos.";
				
				panelTablas.remove( panelTablaSimbolos );
				panelTablas.revalidate();
				resultadosAnalisis();
			}
		});
		
	//SEMANTICO:
		botones[2].addActionListener( new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				analisisSemantico();
					if (!existenErrores) {
						errorComp="No existen errores semanticos.";
						panelTablas.add( panelTablaSimbolos );
					}
				resultadosAnalisis();
			}
		});
	
	//INTERMEDIO:
		botones[3].addActionListener( new ActionListener() {
			public void actionPerformed(ActionEvent e) {
					if (! GenerarIntermedio() ) return;
			//RESULTADO:
				resultadosAnalisis();
				resInterm = new ResultadoIntermedio( codTraducido );
				panelResultados.removeAll();
				panelResultados.add( resInterm );
				panelResultados.add( panelTablaSimbolos );
				panelResultados.revalidate();
			}
		});
		
	//MAQUINA:
		botones[4].addActionListener( new ActionListener() {
			public void actionPerformed(ActionEvent e) {
					if ( !GenerarIntermedio() ) return;
			//RESULTADO:
				resultadosAnalisis();
				resultado = new Resultado( codTraducido );
				panelResultados.removeAll();
				panelResultados.add( resultado );
				panelResultados.revalidate();
			}
		});
		
	//REINICIAR:
		botones[5].addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				reiniciar();
			}
		});
		
	//SALIR:
		botones[6].addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
	}
	private void reiniciar() {
		panelResultados.removeAll();
		panelResultados.add( panelTablas );
		panelResultados.revalidate();
		  salidaTxt.setText("");
			for( iter=tablas.length-1; iter>-1; iter--)
				tablas[iter].reiniciar();
	}
	
//ANALISIS:
	private void analisisLexico(){
	 	String codigo=entradaTxt.getText().replace("“", "\"").replace("”", "\""); 
	 	lexemas.Error err; errorComp="";
	 		try {
	 			Lexico.Analisis( codigo ); 
					if((existenErrores=(errores.getInicio()!=null))) 
						while( (err=errores.Saca())!=null ) errorComp+=err+"\n";	
			} catch(CompilException cE) {
				existenErrores=true;
				errorComp+=cE.getError();
			}
	}
	private void analisisSintactico() {
		analisisLexico();
			if(existenErrores) { 
				resultadosAnalisis();
				return;
			}
			try {
				Sintactico.Analisis( tokens.getInicio() );
			} catch( CompilException cE ) {
				existenErrores=true;
				errorComp=""+cE.getError();
			}
	}
	private void analisisSemantico() {
		analisisSintactico();
			if(existenErrores) { 
				resultadosAnalisis();
				return;
			}
			try {
				Semantico.Analisis( tokens );
			} catch( CompilException cE ) {
				existenErrores=true;
				tokens = null;
				errorComp=""+cE.getError();
			}
	}
	
	private boolean GenerarIntermedio() {
		analisisSemantico();
			if (existenErrores) {
				MostrarErrores();
				return false;
			}
			try {
				Traduccion.GeneraIntermedio( tokens );
			} catch( CompilException cE) {
				existenErrores=true;
				errorComp=""+cE.getError();
				return false;
			}
			
			if (existenErrores) {
				resultadosAnalisis();
				return false;
			}
			
		errorComp="Código traducido exitosamente.";	
		return true;
	}
	
//MOSTRAR DATOS:
		private void resultadosAnalisis() {
			reiniciar();
			MostrarErrores();
				if(tokens==null) return;		
			mostrarTokens();
			mostrarSimbolos();
		}
		
		private void MostrarErrores() {
				if(existenErrores) color = colorAdvertencia ;
				else color = colorCorrecto;
			panelControl.CambiaColorSalida( color, errorComp );
		}
		
		private void mostrarTokens( ) {
			Tokens token; String renglon,columna,nom,tipo;
			Cola<Tokens>.Nodo nodo = tokens.getInicio();
				while(nodo!=null){
					token=nodo.getDato(); nodo=nodo.getSig();
					renglon=""+token.getRenglon();
					columna=""+token.getColumna();
					nom=token.getLexema();
					tipo=token.getToken().toString();
					tablas[0].agregaRenglon( new String[]{ renglon, columna, nom, tipo} );
				}
		}	
		private void mostrarSimbolos() { 
			if(tablaSimbolos==null) return;
				for(Map.Entry<String, Atributo> token: tablaSimbolos.entrySet()) {
					String clave = token.getKey();
					Atributo atrib = token.getValue();
					Alfabeto tipo = atrib.getTipoDato();
					Integer dirMem = atrib.getDirMem();
					String mem = (dirMem==null)? "SIN ASIGNAR" : Integer.toHexString( dirMem ).toUpperCase();
					tablas[1].agregaRenglon( new String[]{clave, tipo.toString(), mem });
				}
			tablaSimbolos.clear();
		}

//IMPLEMENTACION:
	public static void main(String args[]) {
		  SwingUtilities.invokeLater(() -> {
				new Compilador();	
		  });
	}
	
}