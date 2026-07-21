package com.recomendador;

import java.util.HashSet;
import java.util.Set;


public class Estudiante {
    private String id;
    private String nombre;
    private Set<String> strengths;
    private Set<String> weaknesses;
    // 20 posiciones: 4 bloques diarios de Lunes a Viernes
    private boolean[] horarioLibre;

    public Estudiante(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.strengths = new HashSet<>();
        this.weaknesses = new HashSet<>();
        this.horarioLibre = new boolean[20];
    }

    public Estudiante(String id, String nombre, Set<String> strengths, Set<String> weaknesses, boolean[] horarioLibre) {
        this.id = id;
        this.nombre = nombre;
        this.strengths = new HashSet<>(strengths);
        this.weaknesses = new HashSet<>(weaknesses);
        this.horarioLibre = new boolean[20];
        if (horarioLibre != null) {
            System.arraycopy(horarioLibre, 0, this.horarioLibre, 0, Math.min(horarioLibre.length, 20));
        }
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Set<String> getStrengths() { return strengths; }
    public void setStrengths(Set<String> strengths) { this.strengths = strengths; }

    public Set<String> getWeaknesses() { return weaknesses; }
    public void setWeaknesses(Set<String> weaknesses) { this.weaknesses = weaknesses; }

    public boolean[] getHorarioLibre() { return horarioLibre; }
    public void setHorarioLibre(boolean[] horarioLibre) {
        if (horarioLibre != null && horarioLibre.length == 20) {
            this.horarioLibre = horarioLibre;
        }
    }

    @Override
    public String toString() {
        return nombre + " (" + id + ")";
    }
}