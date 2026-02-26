
package torneofutbol.Modelo;

import javax.swing.JOptionPane;
import java.util.Random;

public class TablaPosiciones 
{
    private Equipo[] equipos; // Vector de quipos
    
    public TablaPosiciones(Equipo[] equipos)
    {
        this.equipos = equipos;
    }
    
    public void actualizarTabla()
    {
        //Algoritmo de ordenamiento manual (Burbuja)
        for(int i = 0; i < equipos.length - 1; i++)
        {
            for(int j = i + 1; j < equipos.length; j++)
            {
                if(equipos[j].getPuntos() > equipos[i].getPuntos() || 
                  (equipos[j].getPuntos() == equipos[i].getPuntos() && equipos[j].getDiferenciaGoles() > equipos[i].getDiferenciaGoles()) || 
                  (equipos[j].getPuntos() == equipos[i].getPuntos() && equipos[j].getDiferenciaGoles() == equipos[i].getDiferenciaGoles() && equipos[j].getGolesFavor() > equipos[i].getGolesFavor()))
                {
                    // Intercambiar posiciones en el vector
                    Equipo temp = equipos[i];
                    equipos[i] = equipos[j];
                    equipos[j] = temp;
                }    
            }
        }
        
        // Mostrar tabla en JOptionPane y consola
        StringBuilder tabla = new StringBuilder("🏆 Tabla de Posiciones 🏆\n\n");
        for (int i = 0; i < equipos.length; i++) 
        {
            tabla.append((i + 1)).append(". ").append(equipos[i].toString()).append("\n");
        }

        JOptionPane.showMessageDialog(null, tabla.toString(), "Tabla de Posiciones", JOptionPane.INFORMATION_MESSAGE);
        System.out.println(tabla.toString());
    }
    
    public Equipo[] obtenerClasificados(int cantidad)
    {
        if(cantidad > equipos.length)
        {
            cantidad = equipos.length; //Evitar acceso fuera de rango
        }
        
        Equipo[] clasificados = new Equipo[cantidad];
        for(int i = 0; i < cantidad; i++)
        {
            clasificados[i] = equipos[i];
        }
        
        return clasificados;
    }
}