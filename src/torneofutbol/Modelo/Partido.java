
package torneofutbol.Modelo;

import javax.swing.JOptionPane; 

public class Partido 
{
    private Equipo equipoLocal; 
    private Equipo equipoVisitante; 
    private int golesLocal; 
    private int golesVisitante;
    
    public int getGolesLocal()
    {
        return golesLocal;
    }
    
    public int getGolesVisitante()
    {
        return golesVisitante;
    }
    
    public Equipo[] getEquipos() 
    {
        return new Equipo[]{equipoLocal, equipoVisitante};
    }
    
    public Equipo getEquipoLocal() 
    {
        return equipoLocal;
    }

    public Equipo getEquipoVisitante() 
    {
        return equipoVisitante;
    }

    
    public Partido(Equipo equipoLocal, Equipo equipoVisitante)
    {
        this.equipoLocal = equipoLocal; 
        this.equipoVisitante = equipoVisitante; 
        this.golesLocal = 0;
        this.golesVisitante = 0;
    }
    
    public void registrarResultado()
    {
        // Verificar que los equipos existen antes de continuar
        if(equipoLocal == null || equipoVisitante == null)
        {
            JOptionPane.showMessageDialog(null, "Error: Los equipos no han sido asignados correctamente.", "Error", JOptionPane.ERROR_MESSAGE);
            return; // Detener el método si los equipos son null
        }
        
        try
        {   
            do
            {
                golesLocal = validarEntradaNumerica(JOptionPane.showInputDialog(equipoLocal.getNombre() + " VS " + equipoVisitante.getNombre() + "\n" + "Ingrese goles de " + equipoLocal.getNombre() + ":"), equipoLocal, equipoVisitante, true);

            } while(golesLocal < 0);  
            
            do
            {
                golesVisitante = validarEntradaNumerica(JOptionPane.showInputDialog(equipoLocal.getNombre() + " VS " + equipoVisitante.getNombre() + "\n" + "Ingrese goles de " + equipoVisitante.getNombre() + ":"), equipoLocal, equipoVisitante, false);
            } while(golesVisitante < 0);   
            
            // Actualizamos las estadísticas de los equipos
            equipoLocal.actualizarEstadisticas(golesLocal, golesVisitante);
            equipoVisitante.actualizarEstadisticas(golesVisitante, golesLocal);
            
            JOptionPane.showMessageDialog(null, "Resultado registrado exitosamente:\n" + equipoLocal.getNombre() + " " + golesLocal + " - " + golesVisitante + " " + equipoVisitante.getNombre(),"Partido Finalizado", JOptionPane.INFORMATION_MESSAGE);
            
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null, "Error al registrar el resultado: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private int validarEntradaNumerica(String entrada, Equipo equipoLocal, Equipo equipoVisitante, boolean esLocal) {
        while(true)
        {
            try 
            {
                if(entrada == null || entrada.trim().isEmpty()) 
                {
                    JOptionPane.showMessageDialog(null, "Error: No puedes dejar el campo vacío.", "Error de entrada", JOptionPane.ERROR_MESSAGE);
                    entrada = JOptionPane.showInputDialog(equipoLocal.getNombre() + " VS " + equipoVisitante.getNombre() + "\n" +
                                                           "Ingrese goles de " + (esLocal ? equipoLocal.getNombre() : equipoVisitante.getNombre()) + ":");
                    continue; // 🔄 Vuelve a solicitar la entrada
                }

                int valor = Integer.parseInt(entrada.trim());

                if (valor < 0) 
                {
                    JOptionPane.showMessageDialog(null, "Error: No puedes ingresar números negativos.", "Error de entrada", JOptionPane.ERROR_MESSAGE);
                    entrada = JOptionPane.showInputDialog(equipoLocal.getNombre() + " VS " + equipoVisitante.getNombre() + "\n" +
                                                           "Ingrese goles de " + (esLocal ? equipoLocal.getNombre() : equipoVisitante.getNombre()) + ":");
                    continue; // 🔄 Vuelve a solicitar la entrada
                }

                return valor; // ✅ Solo devuelve el valor si es correcto
            } catch (NumberFormatException e) 
            {
                JOptionPane.showMessageDialog(null, "Error: Debes ingresar un número válido.", "Error de entrada", JOptionPane.ERROR_MESSAGE);
                entrada = JOptionPane.showInputDialog(equipoLocal.getNombre() + " VS " + equipoVisitante.getNombre() + "\n" +
                                                       "Ingrese goles de " + (esLocal ? equipoLocal.getNombre() : equipoVisitante.getNombre()) + ":");
            }
        }
    }
    
    @Override
    public String toString()
    {
        return String.format("%s %d - %d %s",equipoLocal.getNombre(), golesLocal, golesVisitante, equipoVisitante.getNombre());
    }
}