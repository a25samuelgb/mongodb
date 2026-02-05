package com.example;

public class Partida {

    private String xogador;
    private String xogo;
    private int puntuacion;
    private int duracion;
    private int nivel;
    
    public Partida(String xogador, String xogo, int puntuacion, int duracion, int nivel) {
        this.xogador = xogador;
        this.xogo = xogo;
        this.puntuacion = puntuacion;
        this.duracion = duracion;
        this.nivel = nivel;
    }

    public String getXogador() {
        return xogador;
    }

    public String getXogo() {
        return xogo;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public int getDuracion() {
        return duracion;
    }

    public int getNivel() {
        return nivel;
    }

    public void setXogador(String xogador) {
        this.xogador = xogador;
    }

    public void setXogo(String xogo) {
        this.xogo = xogo;
    }

    public void setPuntuacion(int puntuacion) {
        this.puntuacion = puntuacion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    @Override
    public String toString() {
        return "Xogador: " + getXogador()
            + ".\nXogo: " + getXogo()
            + ".\nPuntuación: " + getPuntuacion()
            + ".\nDuración: " + getDuracion()
            + ".\nNivel: " + getNivel() + ".";
    }

}