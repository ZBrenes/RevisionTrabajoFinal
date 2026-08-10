/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectomundial;

import java.util.Random;

/**
 *
 * @author Mauricio
 */
public class SimuladorLlaves { 

private final Random generadorAleatorio = new Random();


//-----------------------------------------------------------------------------
public Pais[] extraerEquiposClasificados(Pais[][] matrizFaseGrupos) {
        if (matrizFaseGrupos == null) return new Pais[0];

        int totalGrupos = matrizFaseGrupos.length;
        Pais[] listaClasificados = new Pais[16];
        int indiceInsercion = 0;

        
        for (int i = 0; i < totalGrupos; i++) {
            if (indiceInsercion < 16 && matrizFaseGrupos[i][0] != null) {
                listaClasificados[indiceInsercion++] = matrizFaseGrupos[i][0];
            }
            if (indiceInsercion < 16 && matrizFaseGrupos[i][1] != null) {
                listaClasificados[indiceInsercion++] = matrizFaseGrupos[i][1];
            }
        }

        
        
        if (indiceInsercion < 16) {
            for (int i = 0; i < totalGrupos; i++) {
                for (int j = 2; j < matrizFaseGrupos[i].length; j++) {
                    if (indiceInsercion < 16 && matrizFaseGrupos[i][j] != null) {
                        listaClasificados[indiceInsercion++] = matrizFaseGrupos[i][j];
                    }
                }
            }
        }

        return listaClasificados;
    }



//------------------------------------------------------------------------------------------
    public ResultadoEncuentro simularPartido(Pais equipoLocal, Pais equipoVisitante) {
        int golesLocal = generadorAleatorio.nextInt(4);
        int golesVisitante = generadorAleatorio.nextInt(4);

        equipoLocal.registrarGoles(golesLocal, golesVisitante);
        equipoVisitante.registrarGoles(golesVisitante, golesLocal);

        if (golesLocal > golesVisitante) {
            return new ResultadoEncuentro(equipoLocal, golesLocal, golesVisitante, false, 0, 0);
        } else if (golesVisitante > golesLocal) {
            return new ResultadoEncuentro(equipoVisitante, golesLocal, golesVisitante, false, 0, 0);
        } else {
            boolean victoriaLocalEnPenales = generadorAleatorio.nextBoolean();
            int penalesLocal = 5 + (victoriaLocalEnPenales ? 1 : 0);
            int penalesVisitante = 5 + (!victoriaLocalEnPenales ? 1 : 0);
            
            Pais ganador = victoriaLocalEnPenales ? equipoLocal : equipoVisitante;
            return new ResultadoEncuentro(ganador, golesLocal, golesVisitante, true, penalesLocal, penalesVisitante);
        }
    }

    
    
    
    public static class ResultadoEncuentro {
        public final Pais ganador;
        public final int golesLocal;
        public final int golesVisitante;
        public final boolean huboPenales;
        public final int penalesLocal;
        public final int penalesVisitante;

        public ResultadoEncuentro(Pais ganador, int golesLocal, int golesVisitante, 
                                  boolean huboPenales, int penalesLocal, int penalesVisitante) {
            this.ganador = ganador;
            this.golesLocal = golesLocal;
            this.golesVisitante = golesVisitante;
            this.huboPenales = huboPenales;
            this.penalesLocal = penalesLocal;
            this.penalesVisitante = penalesVisitante;
        }
    }
}
