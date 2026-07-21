package com.recomendador;

import java.util.Arrays;
import java.util.HashSet;


public class Precarga {

    // Cambiado a public para que el Main pueda usarlo
    public static void cargarAlumnosEjemplo(GestorGrupos gestor) {
        // Alumnos A y B (Lunes y Miércoles mañana libre. Perfil: Computación)
        boolean[] horariodayr = nuevoHorario();
        setHorarioDia(horariodayr, 0, 1, 2); // Lunes B1, B2
        setHorarioDia(horariodayr, 2, 1, 2); // Miércoles B1, B2
        Estudiante dayr = new Estudiante(
                "E-001", "Dayr Fernandez",
                new HashSet<>(Arrays.asList("Nos vemos el proximo semestre")),
                new HashSet<>(Arrays.asList("Nos vemos el proximo semestre")),
                horariodayr
        );

        boolean[] horarioCasanova = nuevoHorario();
        setHorarioDia(horarioCasanova, 0, 1, 2);
        setHorarioDia(horarioCasanova, 2, 1, 2);
        setHorarioDia(horarioCasanova, 4, 1, 2, 3, 4); // Viernes todo el día libre
        Estudiante casanova = new Estudiante(
                "E-002", "Santigo Casanova",
                new HashSet<>(Arrays.asList("Programacion", "Bases de datos")),
                new HashSet<>(Arrays.asList("Matematica", "Calculo")),
                horarioCasanova
        );

        // Alumnos C y D (Lunes mañana y Martes tarde libre. Perfil: Física/Química)
        boolean[] horarioJesus = nuevoHorario();
        setHorarioDia(horarioJesus, 0, 1, 2);
        setHorarioDia(horarioJesus, 1, 3, 4); // Martes B3, B4
        Estudiante jesus = new Estudiante(
                "E-003", "Jesus Nuñez",
                new HashSet<>(Arrays.asList("Programacion", "Fisica")),
                new HashSet<>(Arrays.asList("Calculo", "Quimica")),
                horarioJesus
        );

        boolean[] horarioElias = nuevoHorario();
        setHorarioDia(horarioElias, 0, 1, 2);
        setHorarioDia(horarioElias, 1, 3, 4);
        Estudiante elias = new Estudiante(
                "E-004", "Elias Rivas",
                new HashSet<>(Arrays.asList("Quimica", "Calculo")),
                new HashSet<>(Arrays.asList("Fisica", "Programacion")),
                horarioElias
        );

        // Alumnos E y F (Jueves y Viernes mañana libre. Perfil: Idiomas/Estadística)
        boolean[] horarioBri = nuevoHorario();
        setHorarioDia(horarioBri, 3, 1, 2); // Jueves B1, B2
        setHorarioDia(horarioBri, 4, 1, 2); // Viernes B1, B2
        Estudiante bri = new Estudiante(
                "E-005", "Brijeannys Martinez",
                new HashSet<>(Arrays.asList("Historia", "Literatura")),
                new HashSet<>(Arrays.asList("Estadistica", "Ingles")),
                horarioBri
        );

        boolean[] horarioMontoya = nuevoHorario();
        setHorarioDia(horarioMontoya, 3, 1, 2);
        setHorarioDia(horarioMontoya, 4, 1, 2);
        Estudiante montoya = new Estudiante(
                "E-006", "Santiago Montoya",
                new HashSet<>(Arrays.asList("Estadistica", "Ingles")),
                new HashSet<>(Arrays.asList("Historia", "Literatura")),
                horarioMontoya
        );

        // Alumnos G y H (Miércoles y Jueves tarde libre. Perfil: Bioquímica)
        boolean[] horarioGabriella = nuevoHorario();
        setHorarioDia(horarioGabriella, 2, 3, 4); // Miércoles B3, B4
        setHorarioDia(horarioGabriella, 3, 3, 4); // Jueves B3, B4
        Estudiante gabriella = new Estudiante(
                "E-007", "Gabriella Ríos",
                new HashSet<>(Arrays.asList("Biologia", "Quimica")),
                new HashSet<>(Arrays.asList("Matematica", "Fisica")),
                horarioGabriella
        );

        boolean[] horarioJuan = nuevoHorario();
        setHorarioDia(horarioJuan, 2, 3, 4);
        setHorarioDia(horarioJuan, 3, 3, 4);
        Estudiante juan = new Estudiante(
                "E-008", "Juan Espronceda",
                new HashSet<>(Arrays.asList("Matematica", "Fisica")),
                new HashSet<>(Arrays.asList("Biologia", "Quimica")),
                horarioJuan
        );

        gestor.agregarEstudiante(dayr);
        gestor.agregarEstudiante(casanova);
        gestor.agregarEstudiante(jesus);
        gestor.agregarEstudiante(elias);
        gestor.agregarEstudiante(bri);
        gestor.agregarEstudiante(montoya);
        gestor.agregarEstudiante(gabriella);
        gestor.agregarEstudiante(juan);
    }

    // Estos métodos se quedan privados aquí porque solo los usa esta clase para armar los horarios
    private static boolean[] nuevoHorario() {
        return new boolean[20];
    }

    private static void setHorarioDia(boolean[] horario, int dia, int... bloques) {
        for (int b : bloques) {
            if (b >= 1 && b <= 4) {
                int index = dia * 4 + (b - 1);
                horario[index] = true;
            }
        }
    }
}