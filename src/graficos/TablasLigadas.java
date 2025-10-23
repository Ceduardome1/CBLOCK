package graficos;

import javax.swing.JTable;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class TablasLigadas implements ListSelectionListener {
    private JTable[] tablas;
    private boolean sincronizando = false;

    public TablasLigadas(JTable[] tablas) {
        this.tablas = tablas;
        for (JTable tabla : tablas)
            tabla.getSelectionModel().addListSelectionListener(this);
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (e.getValueIsAdjusting() || sincronizando) return;

        sincronizando = true;
        try {
            int fila = ((javax.swing.ListSelectionModel) e.getSource()).getMinSelectionIndex();
            if (fila == -1) return;

            // Ver si la fila está seleccionada en todas
            boolean yaSeleccionada = true;
            for (JTable tabla : tablas) {
                if (fila >= tabla.getRowCount() || !tabla.getSelectionModel().isSelectedIndex(fila)) {
                    yaSeleccionada = false;
                    break;
                }
            }

            if (yaSeleccionada) {
                for (JTable tabla : tablas) {
                    tabla.clearSelection();
                }
            } else {
                for (JTable tabla : tablas) {
                    if (fila < tabla.getRowCount()) {
                        tabla.setRowSelectionInterval(fila, fila);
                    }
                }
            }
        } finally {
            sincronizando = false;
        }
    }
}