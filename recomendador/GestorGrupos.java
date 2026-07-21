package com.recomendador;

import java.util.*;

/**
 * Gestor contenedor del grafo en memoria.
 * Provee únicamente operaciones elementales de almacenamiento de datos (CRUD).
 */
public class GestorGrupos {
    private List<Estudiante> estudiantes;

    public GestorGrupos() {
        this.estudiantes = new ArrayList<>();
    }

    public List<Estudiante> getEstudiantes() { return estudiantes; }

    public Estudiante obtenerEstudiantePorId(String id) {
        for (Estudiante e : estudiantes) {
            if (e.getId().equals(id)) return e;
        }
        return null;
    }

    public void agregarEstudiante(Estudiante e) {
        if (obtenerEstudiantePorId(e.getId()) == null) {
            estudiantes.add(e);
        }
    }

    public void eliminarEstudiante(String id) {
        estudiantes.removeIf(e -> e.getId().equals(id));
    }

    public void modificarEstudiante(String id, String nombre, Set<String> strengths, Set<String> weaknesses, boolean[] horario) {
        Estudiante e = obtenerEstudiantePorId(id);
        if (e != null) {
            e.setNombre(nombre);
            e.setStrengths(strengths);
            e.setWeaknesses(weaknesses);
            e.setHorarioLibre(horario);
        }
    }

    public static class Arista implements Comparable<Arista> {
        private Estudiante e1;
        private Estudiante e2;
        private double peso;

        public Arista(Estudiante e1, Estudiante e2, double peso) {
            this.e1 = e1;
            this.e2 = e2;
            this.peso = peso;
        }

        public Estudiante getE1() { return e1; }
        public Estudiante getE2() { return e2; }
        public double getPeso() { return peso; }

        @Override
        public int compareTo(Arista otra) {
            return Double.compare(otra.peso, this.peso);
        }
    }

    public static class Grupo {
        private List<Estudiante> integrantes;
        private double afinidadInterna;

        public Grupo() {
            this.integrantes = new ArrayList<>();
            this.afinidadInterna = 0.0;
        }

        public void agregarIntegrante(Estudiante e) {
            if (!integrantes.contains(e)) {
                for (Estudiante ing : integrantes) {
                    afinidadInterna += Funciones.calcularAfinidad(e, ing);
                }
                integrantes.add(e);
            }
        }

        public List<Estudiante> getIntegrantes() { return integrantes; }
        public double getAfinidadInterna() { return afinidadInterna; }

        public boolean[] getHorarioComun() {
            boolean[] comun = new boolean[20];
            if (integrantes.isEmpty()) return comun;

            System.arraycopy(integrantes.get(0).getHorarioLibre(), 0, comun, 0, 20);
            for (int i = 1; i < integrantes.size(); i++) {
                boolean[] horarioOtro = integrantes.get(i).getHorarioLibre();
                for (int j = 0; j < 20; j++) {
                    comun[j] = comun[j] && horarioOtro[j];
                }
            }
            return comun;
        }

        public List<String> obtenerDetallesComplemento() {
            List<String> detalles = new ArrayList<>();
            for (int i = 0; i < integrantes.size(); i++) {
                Estudiante a = integrantes.get(i);
                for (int j = i + 1; j < integrantes.size(); j++) {
                    Estudiante b = integrantes.get(j);

                    List<String> ayudaAaB = new ArrayList<>();
                    for (String fortA : a.getStrengths()) {
                        if (b.getWeaknesses().contains(fortA)) ayudaAaB.add(fortA);
                    }

                    List<String> ayudaBaA = new ArrayList<>();
                    for (String fortB : b.getStrengths()) {
                        if (a.getWeaknesses().contains(fortB)) ayudaBaA.add(fortB);
                    }

                    if (!ayudaAaB.isEmpty() || !ayudaBaA.isEmpty()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("   • ").append(a.getNombre()).append(" & ").append(b.getNombre()).append(": ");
                        if (!ayudaAaB.isEmpty()) {
                            sb.append(a.getNombre()).append(" ayuda en [").append(String.join(", ", ayudaAaB)).append("]. ");
                        }
                        if (!ayudaBaA.isEmpty()) {
                            sb.append(b.getNombre()).append(" ayuda en [").append(String.join(", ", ayudaBaA)).append("]. ");
                        }
                        detalles.add(sb.toString());
                    }
                }
            }
            return detalles;
        }
    }
}