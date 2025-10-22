package com.ejercicio2.rutametro.model;
 public class RutaMetro{
    private String linea;
    private String estacionFin;
    private String estacionInicio;

    public RutaMetro(String linea, String estacionFin, String estacionInicio) {
        this.linea = linea;
        this.estacionFin = estacionFin;
        this.estacionInicio = estacionInicio;
    }

    public String getLinea() {
        return linea;
    }

    public String getEstacionFin() {
        return estacionFin;
    }

    public String getEstacionInicio() {
        return estacionInicio;
    }

 }