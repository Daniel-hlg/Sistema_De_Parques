package com.example;

public class ParqueExplora implements EspacioCultural {

    // Se sobrescribe el método mostrarHorario() de la clase padre (EspacioCultural)
    @Override
    public void mostrarHorario() {
        // Imprime en consola el horario de atención del lugar
        System.out.println("Horario: 8:30 AM - 5:30 PM");
    }

    // Se sobrescribe el método obtenerRequisitoEntrada() de la clase padre
    @Override
    public String obtenerRequisitoEntrada() {
        // Retorna un texto que indica el requisito para poder ingresar
        return "Boleta pagada";
    }

    // Se sobrescribe el método realizarActividadPrincipal() de la clase padre
    @Override
    public void realizarActividadPrincipal() {
        // Imprime la actividad principal que se puede realizar en este lugar
        System.out.println("Actividad: Interactuar con experimentos científicos");
    }
}