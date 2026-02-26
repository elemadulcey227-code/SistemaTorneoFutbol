package torneofutbol.Controlador;

import torneofutbol.Modelo.Torneo;
import torneofutbol.Vista.VistaTorneo;

public class ControladorTorneo 
{
    private Torneo torneo;
    private VistaTorneo vista;

    public ControladorTorneo(Torneo torneo, VistaTorneo vista) 
    {
        this.torneo = torneo;
        this.vista = vista;
    }

    public void iniciarTorneo() 
    {
        vista.mostrarMensaje("¡Bienvenido al Torneo de Fútbol!");
        torneo.registrarEquipos();

        if (vista.confirmarAccion("¿Deseas jugar la fase 'Todos contra todos'?")) 
        {
            torneo.jugarTodosContraTodos();
        }

        if (vista.confirmarAccion("¿Listo para formar los grupos?")) 
        {
            torneo.clasificarYFormarGrupos();
        }

        if (vista.confirmarAccion("¿Jugar la fase de grupos?")) 
        {
            torneo.jugarFaseDeGrupos();
        }

        vista.mostrarMensaje("¡Torneo Finalizado! Gracias por participar.");
    }
}