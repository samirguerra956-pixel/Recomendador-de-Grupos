package com.recomendador;

import java.util.*;
import java.util.stream.Collectors;


public class Funciones {


     //Calcula la afinidad conjunta entre dos estudiantes.
    public static double calcularAfinidad(Estudiante a, Estudiante b) {
        if (a == null || b == null || a.getId().equals(b.getId())) {
            return 0.0;
        }

        // 1. Puntos académicos
        int puntosAcademicos = 0;
        for (String fortaleza : a.getStrengths()) {
            if (b.getWeaknesses().contains(fortaleza)) {
                puntosAcademicos++;
            }
        }
        for (String fortalezaOtro : b.getStrengths()) {
            if (a.getWeaknesses().contains(fortalezaOtro)) {
                puntosAcademicos++;
            }
        }

        // 2. Puntos de horario
        int puntosHorario = 0;
        for (int i = 0; i < 20; i++) {
            if (a.getHorarioLibre()[i] && b.getHorarioLibre()[i]) {
                puntosHorario++;
            }
        }

        if (puntosHorario == 0) {
            return 0.0;
        }

        return puntosAcademicos * puntosHorario;
    }


    //Algoritmo Heurístico Greedy para agrupar estudiantes mediante particionamiento de grafos.

    public static List<GestorGrupos.Grupo> generarGruposDeEstudio(List<Estudiante> estudiantes) {
        List<GestorGrupos.Grupo> grupos = new ArrayList<>();
        if (estudiantes.isEmpty()) return grupos;

        Set<Estudiante> noAgrupados = new HashSet<>(estudiantes);
        List<GestorGrupos.Arista> aristas = new ArrayList<>();

        // Construir el grafo de afinidades
        for (int i = 0; i < estudiantes.size(); i++) {
            Estudiante a = estudiantes.get(i);
            for (int j = i + 1; j < estudiantes.size(); j++) {
                Estudiante b = estudiantes.get(j);
                double peso = calcularAfinidad(a, b);
                if (peso > 0) {
                    aristas.add(new GestorGrupos.Arista(a, b, peso));
                }
            }
        }
        Collections.sort(aristas);

        // Agrupamiento Greedy
        for (GestorGrupos.Arista arista : aristas) {
            Estudiante e1 = arista.getE1();
            Estudiante e2 = arista.getE2();

            if (noAgrupados.contains(e1) && noAgrupados.contains(e2)) {
                GestorGrupos.Grupo nuevoGrupo = new GestorGrupos.Grupo();
                nuevoGrupo.agregarIntegrante(e1);
                nuevoGrupo.agregarIntegrante(e2);

                noAgrupados.remove(e1);
                noAgrupados.remove(e2);

                while (nuevoGrupo.getIntegrantes().size() < 4) {
                    Estudiante mejorCandidato = null;
                    double maxAfinidadAcumulada = 0.0;

                    for (Estudiante candidato : noAgrupados) {
                        double afinidadConGrupo = 0.0;
                        for (Estudiante integrante : nuevoGrupo.getIntegrantes()) {
                            afinidadConGrupo += calcularAfinidad(candidato, integrante);
                        }

                        if (afinidadConGrupo > maxAfinidadAcumulada) {
                            maxAfinidadAcumulada = afinidadConGrupo;
                            mejorCandidato = candidato;
                        }
                    }

                    if (mejorCandidato != null && maxAfinidadAcumulada > 0) {
                        nuevoGrupo.agregarIntegrante(mejorCandidato);
                        noAgrupados.remove(mejorCandidato);
                    } else {
                        break;
                    }
                }
                grupos.add(nuevoGrupo);
            }
        }

        // Resolver estudiantes huérfanos
        List<Estudiante> huerfanos = new ArrayList<>(noAgrupados);
        for (Estudiante huerfano : huerfanos) {
            GestorGrupos.Grupo mejorGrupo = null;
            double maxAfinidad = 0.0;

            for (GestorGrupos.Grupo g : grupos) {
                if (g.getIntegrantes().size() < 4) {
                    double afinidad = 0.0;
                    for (Estudiante ing : g.getIntegrantes()) {
                        afinidad += calcularAfinidad(huerfano, ing);
                    }
                    if (afinidad > maxAfinidad) {
                        maxAfinidad = afinidad;
                        mejorGrupo = g;
                    }
                }
            }

            if (mejorGrupo != null && maxAfinidad > 0) {
                mejorGrupo.agregarIntegrante(huerfano);
                noAgrupados.remove(huerfano);
            }
        }

        // Asignar alumnos aislados
        List<Estudiante> aislados = new ArrayList<>(noAgrupados);
        GestorGrupos.Grupo grupoAislados = null;
        for (Estudiante aislado : aislados) {
            if (grupoAislados == null || grupoAislados.getIntegrantes().size() >= 4) {
                grupoAislados = new GestorGrupos.Grupo();
                grupos.add(grupoAislados);
            }
            grupoAislados.agregarIntegrante(aislado);
            noAgrupados.remove(aislado);
        }

        return grupos;
    }


    // Limpia y procesa el texto plano de materias para convertirlas en un conjunto estructurado.

    public static Set<String> procesarMaterias(String rawText) {
        if (rawText == null || rawText.trim().isEmpty()) {
            return new HashSet<>();
        }
        return Arrays.stream(rawText.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(String::toLowerCase)
                .map(s -> s.substring(0, 1).toUpperCase() + s.substring(1))
                .collect(Collectors.toSet());
    }


    //Genera la estructura HTML que describe dinámicamente las relaciones de un grupo.
    public static String generarHtmlReporteGrupo(GestorGrupos.Grupo grupo) {
        StringBuilder html = new StringBuilder();
        html.append("<html><body style='font-family: Segoe UI, Arial; font-size: 11pt; color: #334155; margin: 10px;'>");
        html.append("<b style='color: #0f172a;'>Integrantes:</b>");
        html.append("<table border='0' cellpadding='3' style='margin-left: 10px; margin-top: 5px;'>");

        for (Estudiante e : grupo.getIntegrantes()) {
            html.append("<tr>")
                    .append("<td>• <b>").append(e.getNombre()).append("</b> (").append(e.getId()).append(")</td>")
                    .append("<td style='color: #16a34a;'><b>F:</b> ").append(String.join(", ", e.getStrengths())).append("</td>")
                    .append("<td style='color: #dc2626;'><b>D:</b> ").append(String.join(", ", e.getWeaknesses())).append("</td>")
                    .append("</tr>");
        }
        html.append("</table><br>");

        List<String> complementos = grupo.obtenerDetallesComplemento();
        html.append("<b style='color: #0f172a;'>Complementación de Fortalezas y Debilidades:</b><br>");
        if (complementos.isEmpty()) {
            html.append("<span style='color: #64748b; font-style: italic; margin-left: 15px;'>No hay complementación directa en este grupo (agrupados por horario).</span><br><br>");
        } else {
            html.append("<div style='margin-left: 15px; margin-top: 5px; color: #475569;'>");
            for (String comp : complementos) {
                html.append(comp).append("<br>");
            }
            html.append("</div><br>");
        }

        html.append("<b style='color: #0f172a;'>Horarios Comunes para Reunirse:</b><br>");
        boolean[] horarioComun = grupo.getHorarioComun();
        StringBuilder sbHorario = new StringBuilder();
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes"};
        String[] bloques = {"B1 (8-10)", "B2 (10-12)", "B3 (14-16)", "B4 (16-18)"};

        int count = 0;
        for (int col = 0; col < 5; col++) {
            List<String> bloquesDia = new ArrayList<>();
            for (int fila = 0; fila < 4; fila++) {
                int idx = col * 4 + fila;
                if (horarioComun[idx]) {
                    bloquesDia.add(bloques[fila]);
                    count++;
                }
            }
            if (!bloquesDia.isEmpty()) {
                if (sbHorario.length() > 0) sbHorario.append(" | ");
                sbHorario.append("<b>").append(dias[col]).append("</b>: ").append(String.join(", ", bloquesDia));
            }
        }

        if (count == 0) {
            html.append("<span style='color: #ef4444; font-weight: bold; margin-left: 15px;'>⚠️ Sin coincidencia de horarios para todos a la vez. Se recomienda coordinar internamente.</span>");
        } else {
            html.append("<span style='color: #2563eb; margin-left: 15px;'>").append(sbHorario.toString()).append("</span>");
        }

        html.append("</body></html>");
        return html.toString();
    }
}