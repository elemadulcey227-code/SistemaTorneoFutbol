package torneofutbol.Modelo;

import javax.swing.JOptionPane;

public class Equipo 
{
    private String nombre;
    private String pais;
    private int puntos;
    private int golesFavor;
    private int golesContra;
    private int diferenciaGoles; 
    
    // Getter para obtener el nombre del equipo
    public String getNombre() 
    {
        return nombre;
    }

    // Setter para modificar el nombre si es necesario
    public void setNombre(String nombre) 
    {
        this.nombre = nombre;
    }

    // Getter para obtener el país del equipo
    public String getPais() 
    {
        return pais;
    }

    // Setter para modificar el país si es necesario
    public void setPais(String pais) 
    {
        this.pais = pais;
    }
    
    public int getPuntos()
    {
        return puntos;
    }
    
    public int getDiferenciaGoles()
    {
        return diferenciaGoles; 
    }
    
    public int getGolesFavor()
    {
        return golesFavor; 
    }
    
    public int getGolesContra()
    {
        return golesContra;
    }
    
    public Equipo(String nombre, String pais, int numeroEquipo) 
    {
        boolean entradaValida = false;

        while(!entradaValida) 
        { 
            try 
            {
                if (nombre.trim().isEmpty() || pais.trim().isEmpty()) 
                {
                    JOptionPane.showMessageDialog(null, "Error: El nombre y país del equipo " + (numeroEquipo+1) + " no pueden estar vacíos.", "Error de entrada", JOptionPane.ERROR_MESSAGE);
                    nombre = JOptionPane.showInputDialog("Ingrese nuevamente el nombre del equipo " + (numeroEquipo+1) + ":");
                    pais = JOptionPane.showInputDialog("Ingrese nuevamente el país del equipo " + (numeroEquipo+1) + ":");
                    continue; // 🔄 Vuelve a solicitar la entrada
                }

                if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+") || !pais.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) 
                {
                    JOptionPane.showMessageDialog(null, "Error: El nombre y país del equipo " + (numeroEquipo+1) + " deben contener solo letras.", "Error de entrada", JOptionPane.ERROR_MESSAGE);
                    nombre = JOptionPane.showInputDialog("Ingrese nuevamente el nombre del equipo " + (numeroEquipo+1) + ":");
                    pais = JOptionPane.showInputDialog("Ingrese nuevamente el país del equipo " + (numeroEquipo+1) + ":");
                    continue; // 🔄 Vuelve a solicitar la entrada
                }

                entradaValida = true; // ✅ Solo salimos del ciclo si los datos son correctos
            } catch (Exception e) 
            {
                JOptionPane.showMessageDialog(null, "Error inesperado: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        this.nombre = nombre;
        this.pais = pais;
        this.puntos = 0;
        this.golesFavor = 0;
        this.golesContra = 0;
        this.diferenciaGoles = 0;
    }
    
    public void actualizarEstadisticas(int golesMarcados, int golesRecibidos)
    {
        try
        {
            if(golesMarcados < 0 || golesRecibidos < 0)
            {
                JOptionPane.showMessageDialog(null, "Los goles no pueden ser negativos.", "Error de entrada:", JOptionPane.ERROR_MESSAGE);
            }
            else
            {
                this.golesFavor += golesMarcados;
                this.golesContra += golesRecibidos;
                this.diferenciaGoles = this.golesFavor - this.golesContra;
                
                if(golesMarcados > golesRecibidos)
                {
                    this.puntos += 3;
                }
                else if(golesMarcados == golesRecibidos)
                {
                    this.puntos += 1;
                }
            }
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null, "Intente de nuevo." + e.getMessage(), "Error al actualizar estadísticas", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    @Override
    public String toString()
    {
        return String.format("%s (%s) - Puntos: %d, GF: %d, GC: %d, Dif: %d", nombre, pais, puntos, golesFavor, golesContra, diferenciaGoles);
    }
}