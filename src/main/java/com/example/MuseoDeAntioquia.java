package com.example;

public class MuseoDeAntioquia implements EspacioCultural {

    // Se sobrescribe el método mostrarHorario() heredado de la clase EspacioCultural
    @Override
    public void mostrarHorario() {
        // Muestra en consola el horario específico de este lugar (Museo de Antioquia)
        System.out.println("Horario: 10:00 AM - 5:30 PM");
    }

    // Se sobrescribe el método obtenerRequisitoEntrada()
    @Override
    public String obtenerRequisitoEntrada() {
        // Retorna el requisito necesario para ingresar al museo
        return "Boleta pagada";
    }

    // Se sobrescribe el método realizarActividadPrincipal()
    @Override
    public void realizarActividadPrincipal() {
        // Describe la actividad principal que se puede hacer en este lugar
        System.out.println("Actividad: Ver obras de arte de Botero");
    }
}
