
package torneofutbol.Modelo;

import javax.swing.JOptionPane;
import java.util.Random;

public class Torneo 
{
    private Equipo[] equipos; // Arreglo de equipos
    
    public Torneo()
    {
        equipos = new Equipo[10]; // El torneo inicia 10 equipos
    }
    
    public void registrarEquipos()
    {
        for(int i = 0; i < equipos.length; i++)
        {
            String nombre = JOptionPane.showInputDialog("Ingrese el nombre del equipo " + (i + 1) + ":");
            String pais = JOptionPane.showInputDialog("Ingrese el país del equipo " + (i + 1) + ":");
            equipos[i] = new Equipo(nombre, pais, i);
        }
    }
    
    public void jugarTodosContraTodos() 
    {
        JOptionPane.showMessageDialog(null, "¡Comienza la fase 'Todos contra todos' con enfrentamientos aleatorios!", "Inicio", JOptionPane.INFORMATION_MESSAGE);

        int totalPartidos = (equipos.length * (equipos.length - 1)) / 2;
        Partido[] partidos = new Partido[totalPartidos];

        // 1️⃣ Generar todas las combinaciones únicas (sin repeticiones)
        int index = 0;
        for(int i = 0; i < equipos.length; i++) 
        {
            for(int j = i + 1; j < equipos.length; j++) 
            {
                partidos[index] = new Partido(equipos[i], equipos[j]);
                index++;
            }
        }

        // 2️⃣ Mezclar los partidos (Fisher-Yates shuffle)
        Random rand = new Random();
        for(int i = totalPartidos - 1; i > 0; i--) 
        {
            int j = rand.nextInt(i + 1);
            Partido temp = partidos[i];
            partidos[i] = partidos[j];
            partidos[j] = temp;
        }

        // 3️⃣ Jugar partidos y mostrar la tabla tras cada uno
        for(int i = 0; i < totalPartidos; i++) 
        {
            Partido partido = partidos[i];
            partido.registrarResultado(); // ← Asumimos que este método actualiza estadísticas del equipo

            JOptionPane.showMessageDialog(null, "Partido jugado: " + 
                partido.getEquipoLocal().getNombre() + " vs " + 
                partido.getEquipoVisitante().getNombre(), "Resultado", JOptionPane.INFORMATION_MESSAGE);

            generarTablaPosiciones(); // 📊 Mostrar tabla después de cada partido
        }

        JOptionPane.showMessageDialog(null, "¡Fase 'Todos contra todos' completada!", "Fin de fase", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public void generarTablaPosiciones() 
    {
        // Ordenar los equipos usando un algoritmo de selección o burbuja
        for(int i = 0; i < equipos.length - 1; i++) 
        {
            for(int j = i + 1; j < equipos.length; j++) 
            {
                if(equipos[j].getPuntos() > equipos[i].getPuntos() || (equipos[j].getPuntos() == equipos[i].getPuntos() && equipos[j].getDiferenciaGoles() > equipos[i].getDiferenciaGoles()) || (equipos[j].getPuntos() == equipos[i].getPuntos() && equipos[j].getDiferenciaGoles() == equipos[i].getDiferenciaGoles() && equipos[j].getGolesFavor() > equipos[i].getGolesFavor())) 
                {
                    // Intercambiar equipos para ordenarlos
                    Equipo temp = equipos[i];
                    equipos[i] = equipos[j];
                    equipos[j] = temp;
                }
            }
        }

        // Mostrar la tabla de posiciones actualizada
        StringBuilder tabla = new StringBuilder("Tabla de Posiciones:\n");

        for (int i = 0; i < equipos.length; i++) 
        {
            tabla.append((i + 1)).append(". ").append(equipos[i].toString()).append("\n");
        }

        JOptionPane.showMessageDialog(null, tabla.toString(), "Tabla de Posiciones", JOptionPane.INFORMATION_MESSAGE);
        System.out.println(tabla.toString());
    }
    
    public void clasificarYFormarGrupos()
    {
        Equipo[] clasificados = new Equipo[8]; // Los 8 mejores equipos del todos contra todos
        
        // Aquí se debe ordenar y seleccionar los mejores 8 (pendiente)
        for(int i = 0; i < 8; i++)
        {
            clasificados[i] = equipos[i];
        }
        
        Equipo[][] grupos = new Equipo[2][4]; // Dos grupos de 4 equipos cada uno
        
        for(int i = 0; i < 8; i++)
        {
            if(i % 2 == 0) // Posiciones pares al grupo A
            {
                grupos[0][i / 2] = clasificados[i];
            }
            else // Posiciones impares al grupo B
            {
                grupos[1][i / 2] = clasificados[i];
            }
        }
        
        // Mostramos los grupos formados
        StringBuilder mensajeGrupos = new StringBuilder("Grupos formados:\n\nGrupo A:\n");
        for (Equipo equipo : grupos[0]) 
        {
            mensajeGrupos.append(equipo.getNombre()).append("\n");
        }

        mensajeGrupos.append("\nGrupo B:\n");
        for (Equipo equipo : grupos[1]) 
        {
            mensajeGrupos.append(equipo.getNombre()).append("\n");
        }

        JOptionPane.showMessageDialog(null, mensajeGrupos.toString(), "Fase de Grupos", JOptionPane.INFORMATION_MESSAGE);
    }

    
    public void jugarFaseDeGrupos()
    {
        JOptionPane.showMessageDialog(null, "¡Comienza la fase de grupos!");
        
        Equipo[][] grupos = new Equipo[2][4]; // Grupo A y grupo B
        
        //Recuperamos los grupos formados anteriormente
        for(int i = 0; i < 8; i++)
        {
            if(i % 2 == 0)
            {
                grupos[0][i / 2] = equipos[i]; //Grupo A
            }
            else
            {
                grupos[1][i / 2] = equipos[i]; //Grupo B
            }
        }
        
        // Jugar todos contra todos dentro de cada grupo
        for(int g = 0; g < 2; g++) //Grupo A y Grupo B
        {
            for(int i = 0; i < 4; i++)
            {
                for(int j = i + 1; j < 4; j++)
                {
                    Partido partido = new Partido(grupos[g][i], grupos[g][j]);
                    partido.registrarResultado();
                    generarTablaPosiciones(); //Actualizar tabla en tiempo real
                }
            }
        }
        
        //Determinar los ganadores de cada grupo
        Equipo ganadorGrupoA = grupos[0][0]; //Suponemos que está en la primera posción tras iniciar
        Equipo ganadorGrupoB = grupos[1][0];
        
        JOptionPane.showMessageDialog(null, "¡Clasificados a la final!\nGrupo A: " + ganadorGrupoA.getNombre() + "\nGrupo B: " + ganadorGrupoB.getNombre(), "Final del torneo", JOptionPane.INFORMATION_MESSAGE);

        jugarFinalDelTorneo(ganadorGrupoA, ganadorGrupoB); // Pasamos a la final
    }
    
    public void jugarFinalDelTorneo(Equipo equipoFinalistaA, Equipo equipoFinalistaB) 
    {
        JOptionPane.showMessageDialog(null, "¡Gran Final!\n" + equipoFinalistaA.getNombre() + " vs " + equipoFinalistaB.getNombre(), "Final del Torneo", JOptionPane.INFORMATION_MESSAGE);

        Partido finalPartido = new Partido(equipoFinalistaA, equipoFinalistaB);
        finalPartido.registrarResultado();

        // Aquí agregamos la lógica para penaltis en caso de empate
        if (finalPartido.getGolesLocal() == finalPartido.getGolesVisitante()) 
        {   
            JOptionPane.showMessageDialog(null, "¡Empate! Se define por penaltis.", "Final del Torneo", JOptionPane.WARNING_MESSAGE);
            jugarPenaltis(equipoFinalistaA, equipoFinalistaB);
        } 
        else 
        {
            Equipo campeon = finalPartido.getGolesLocal() > finalPartido.getGolesVisitante() ? equipoFinalistaA : equipoFinalistaB;
            mostrarEstadisticasCampeon(campeon);
        }
    }
    
    private void jugarPenaltis(Equipo equipoA, Equipo equipoB)
    {
        int golesPenalesA = 0;
        int golesPenalesB = 0;
        
        JOptionPane.showMessageDialog(null, "¡Se juega la tanda de penaltis!", "Desempate", JOptionPane.INFORMATION_MESSAGE);

        // Se lanzan 5 penaltis por equipo
        for(int i = 1; i <= 5; i++)
        {
            int golA = JOptionPane.showConfirmDialog(null, "¿" + equipoA.getNombre() + " anotó el penal " + i + "?", "Penaltis", JOptionPane.YES_NO_OPTION);
            if (golA == JOptionPane.YES_OPTION) golesPenalesA++;

            int golB = JOptionPane.showConfirmDialog(null, "¿" + equipoB.getNombre() + " anotó el penal " + i + "?", "Penaltis", JOptionPane.YES_NO_OPTION);
            if (golB == JOptionPane.YES_OPTION) golesPenalesB++;
        }
        
        // Si sigue el empate, se lanzan penales individuales hasta que haya un ganador
        while(golesPenalesA == golesPenalesB)
        {
            JOptionPane.showMessageDialog(null, "¡Sigue el empate! Se define por penaltis adicionales.");
            int golExtraA = JOptionPane.showConfirmDialog(null, "¿" + equipoA.getNombre() + " anotó su penal?", "Penaltis Extra", JOptionPane.YES_NO_OPTION);
            int golExtraB = JOptionPane.showConfirmDialog(null, "¿" + equipoB.getNombre() + " anotó su penal?", "Penaltis Extra", JOptionPane.YES_NO_OPTION);
            
            if(golExtraA == JOptionPane.YES_OPTION && golExtraB == JOptionPane.NO_OPTION)
            {
                mostrarEstadisticasCampeon(equipoA);
                return; 
            }
            else if(golExtraB == JOptionPane.YES_OPTION && golExtraA == JOptionPane.NO_OPTION)
            {
                mostrarEstadisticasCampeon(equipoB);
                return; 
            }
        }
        
        // Si hay ganador en penales
        Equipo campeon = golesPenalesA > golesPenalesB ? equipoA : equipoB;
        mostrarEstadisticasCampeon(campeon);
    }
    
    private void mostrarEstadisticasCampeon(Equipo campeon)
    {
        String mensaje = "¡" + campeon.getNombre() + " es el campeón del torneo!\n\n" + 
                         "🏆 Estadísticas del campeón:\n" + 
                         "- Puntos obtenidos: " + campeon.getPuntos() + "\n" + 
                         "- Goles marcados: " + campeon.getGolesFavor() + "\n" + 
                         "- Diferencia de goles: " + campeon.getDiferenciaGoles();
                         
        JOptionPane.showMessageDialog(null, mensaje, "Campeón del torneo", JOptionPane.INFORMATION_MESSAGE);
    }

}