
package torneofutbol;

import torneofutbol.Modelo.Torneo;
import torneofutbol.Controlador.ControladorTorneo;
import torneofutbol.Vista.VistaTorneo;

public class TorneoFutbol 
{

    public static void main(String[] args) 
    {
        // Inicializar la vista y el torneo
        VistaTorneo vista = new VistaTorneo();
        Torneo torneo = new Torneo();
        
        //Crear el controlador y ejecutar el torneo
        ControladorTorneo controlador = new ControladorTorneo(torneo, vista);
        controlador.iniciarTorneo();
    }
    
}