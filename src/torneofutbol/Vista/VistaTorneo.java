
package torneofutbol.Vista;

import javax.swing.JOptionPane;

public class VistaTorneo 
{

    public void mostrarMensaje(String mensaje) 
    {
        JOptionPane.showMessageDialog(null, mensaje, "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    public boolean confirmarAccion(String pregunta) 
    {
        int opcion = JOptionPane.showConfirmDialog(null, pregunta, "Confirmación", JOptionPane.YES_NO_OPTION);
        return opcion == JOptionPane.YES_OPTION;
    }
}