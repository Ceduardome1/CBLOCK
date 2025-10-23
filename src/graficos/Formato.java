package graficos;

import java.awt.Color;
import java.awt.Font;

import javax.swing.border.LineBorder;

public interface Formato {
	public static final Font fontTitulo = new Font("Consolas",Font.BOLD,22)		
	, fontSubtitulo = new Font("Arial", Font.BOLD, 20)
	, fontContenido = new Font("Consolas", Font.PLAIN, 18)
	, fontBoton = new Font("Consola",Font.BOLD,18);

	public static final Color colorFondoTitulo = Color.LIGHT_GRAY
	, colorFondoSubtitulo = Color.LIGHT_GRAY
	, colorFondoContenido = Color.WHITE
	, colorLetraTitulo = Color.BLACK, 
	colorLetraSubtitulo = Color.BLACK
	, colorLetraContenido = Color.BLACK,
	colorAdvertencia = Color.RED,
	colorCorrecto = new Color(80, 200, 120),
	colorSeleccionado =  new Color(255, 255, 180), //new Color (0, 102, 204),
	letraSeleccionado = Color.BLACK;
	
	public static final LineBorder bordeContenedor = new LineBorder(Color.GRAY, 2);
	public static final float [] propMinVentXY= {(2f/3), (2f/3)}; 
	public static final float [] propMaxVentXY= {0.9f, 0.9f}; 
	public static final int pxMargen = 4;
}
