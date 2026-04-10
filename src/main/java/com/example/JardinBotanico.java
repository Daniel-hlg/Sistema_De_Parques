package com.example;

public class JardinBotanico implements EspacioCultural {

    // Se sobrescribe el método mostrarHorario() de la clase padre EspacioCultural
    @Override
    public void mostrarHorario() {
        // Muestra el horario específico del Jardín Botánico
        System.out.println("Horario: 9:00 AM - 4:30 PM");
    }

    // Se sobrescribe el método obtenerRequisitoEntrada()
    @Override
    public String obtenerRequisitoEntrada() {
        // Retorna la información sobre el ingreso al lugar
        // En este caso es gratuito, pero algunos eventos pueden requerir registro previo
        return "Entrada libre (algunos eventos requieren registro)";
    }

    // Se sobrescribe el método realizarActividadPrincipal()
    @Override
    public void realizarActividadPrincipal() {
        // Describe la actividad principal que se puede realizar en este espacio
        System.out.println("Actividad: Caminando por el Bosque Tropical");
    }
}
