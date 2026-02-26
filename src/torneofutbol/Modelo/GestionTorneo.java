
package torneofutbol.Modelo;

import javax.swing.JOptionPane;

public class GestionTorneo 
{
    private Torneo torneo;

    public GestionTorneo() 
    {
        torneo = new Torneo();
    }

    public void iniciarTorneo() 
    {
        JOptionPane.showMessageDialog(null, "¡Bienvenido al Torneo de Fútbol!", "Inicio", JOptionPane.INFORMATION_MESSAGE);

        torneo.registrarEquipos(); // Registro de equipos

        int opcion = JOptionPane.showConfirmDialog(null, "¿Deseas jugar la fase 'Todos contra todos'?", "Confirmación", JOptionPane.YES_NO_OPTION);
        if (opcion == JOptionPane.YES_OPTION) 
        {
            torneo.jugarTodosContraTodos();
        }

        opcion = JOptionPane.showConfirmDialog(null, "¿Listo para formar los grupos?", "Confirmación", JOptionPane.YES_NO_OPTION);
        if (opcion == JOptionPane.YES_OPTION) 
        {
            torneo.clasificarYFormarGrupos();
        }

        opcion = JOptionPane.showConfirmDialog(null, "¿Jugar la fase de grupos?", "Confirmación", JOptionPane.YES_NO_OPTION);
        if (opcion == JOptionPane.YES_OPTION) 
        {
            torneo.jugarFaseDeGrupos();
        }

        JOptionPane.showMessageDialog(null, "Torneo Finalizado. ¡Gracias por participar!", "Fin del torneo", JOptionPane.INFORMATION_MESSAGE);
    }
}