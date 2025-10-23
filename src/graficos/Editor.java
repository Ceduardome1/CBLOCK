package graficos;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.undo.UndoManager;

import archivos.Secuencial;

public class Editor extends JPanel implements Formato {
private static final long serialVersionUID = 1L;
private Control panelControl;
private JTextArea entradaTxt;
private JButton botonGrabar, botonCarga, botonBorrar;
	public Editor( Control control ) {
		super( new GridBagLayout()  );
		this.panelControl = control;
		HazInterfaz();
		HazEscuchas(); 
		habilitarComandos();
	}
	
	private void HazInterfaz() {
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.fill = GridBagConstraints.BOTH;
		gbc.anchor = GridBagConstraints.CENTER;
		gbc.insets = new Insets(pxMargen, pxMargen, pxMargen, pxMargen);
		JLabel label = new JLabel ("Entrada", JLabel.CENTER );
		label.setFont( fontTitulo );
		label.setForeground( colorLetraTitulo );
		label.setBackground( colorFondoTitulo );
		label.setBorder( bordeContenedor );
		label.setOpaque(true);
		gbc.gridx=0; gbc.gridy=0; gbc.weightx=1; gbc.weighty=1; 
		add( label, gbc );	
		
		entradaTxt = new JTextArea();
		entradaTxt.setLineWrap(false);
		entradaTxt.setWrapStyleWord(true);
		entradaTxt.setBorder( bordeContenedor );
		entradaTxt.setFont( fontContenido );
		entradaTxt.setEditable( true );
		gbc.gridy=1; gbc.weighty=47;	
		
		PanelLinea panelLinea = new PanelLinea(entradaTxt);
		JScrollPane scroll = new JScrollPane( entradaTxt );
		scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
		scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		scroll.setRowHeaderView(panelLinea);
		add( scroll, gbc );
		gbc.gridy=2; gbc.weighty=1;
		botonCarga = new JButton( "Cargar Archivo" );
		botonCarga.setFont( fontBoton );
		botonGrabar = new JButton( "Guardar Archivo" );
		botonGrabar.setFont( fontBoton );
		JPanel panel = new JPanel( new GridLayout(1,2) );
		panel.add( botonCarga );
		panel.add( botonGrabar );
		add( panel, gbc );
		
		gbc.gridy=3; gbc.weighty=1;
		botonBorrar= new JButton( "Limpiar Texto" );
		botonBorrar.setFont( fontBoton );
		panel = new JPanel( new BorderLayout() );
		panel.add( botonBorrar );
		add( panel, gbc );
	}
	
	private void HazEscuchas() {
//BORRAR:
		botonBorrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				entradaTxt.setText("");
			}
		});
	//CARGAR:
		botonCarga.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String codigo = Secuencial.Leer();
					if( codigo==null ) {
						panelControl.CambiaColorSalida( colorAdvertencia, Secuencial.msg );
						return; 
					}
				entradaTxt.setText( codigo );
			}
		});
	//GUARDAR:
		botonGrabar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Color color;
				String codigo = entradaTxt.getText();
				if ( !Secuencial.Guardar( codigo ) ) color = colorAdvertencia;
				else color = colorCorrecto;
				panelControl.CambiaColorSalida( color, Secuencial.msg );
			}
		});
	}

    private void habilitarComandos() {
        // Creamos un UndoManager
        UndoManager undoManager = new UndoManager();
        entradaTxt.getDocument().addUndoableEditListener(new UndoableEditListener() {
        @Override
            public void undoableEditHappened(UndoableEditEvent e) {
                undoManager.addEdit(e.getEdit());
            }
        });

        // Comando Ctrl + Z (Deshacer)
        entradaTxt.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_Z, InputEvent.CTRL_DOWN_MASK), "Deshacer");
        entradaTxt.getActionMap().put("Deshacer", new AbstractAction() {
        private static final long serialVersionUID = 1L;

			@Override
            public void actionPerformed(ActionEvent e) {
                if (undoManager.canUndo()) {
                    undoManager.undo();
                }
            }
        });

        // Comando Ctrl + Y (Rehacer)
        entradaTxt.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_Y, InputEvent.CTRL_DOWN_MASK), "Rehacer");
        entradaTxt.getActionMap().put("Rehacer", new AbstractAction() {
            private static final long serialVersionUID = 1L;
        	@Override
            public void actionPerformed(ActionEvent e) {
                if (undoManager.canRedo()) {
                    undoManager.redo();
                }
            }
        });

    }
	public JTextArea getEntradaTxt() {return entradaTxt;}
}