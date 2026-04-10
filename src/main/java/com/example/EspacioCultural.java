package com.example;

public interface EspacioCultural {
    
    // Método abstracto (o de interfaz) que debe ser implementado por las clases hijas
    // Su función es mostrar el horario del espacio cultural
    void mostrarHorario();

    // Método que debe retornar un texto con el requisito de entrada al lugar
    // Cada clase hija define su propia condición (boleta, entrada libre, etc.)
    String obtenerRequisitoEntrada();

    // Método que representa la actividad principal del lugar
    // Cada clase hija lo implementa de forma diferente
    void realizarActividadPrincipal();
}
