package com.example;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Se crea una lista (ArrayList) que almacenará objetos de tipo EspacioCultural
        // Gracias al polimorfismo, también puede guardar objetos de clases hijas
        ArrayList<EspacioCultural> lugares = new ArrayList<>();

        // Se agregan diferentes tipos de espacios culturales a la lista
        lugares.add(new JardinBotanico());     // Objeto de la clase JardinBotanico
        lugares.add(new MuseoDeAntioquia());   // Objeto de la clase MuseoDeAntioquia
        lugares.add(new ParqueExplora());      // Objeto de la clase ParqueExplora

        // Se recorre la lista usando un ciclo for-each
        // En cada iteración, "lugar" representa un objeto de la lista
        for (EspacioCultural lugar : lugares) {

            // Se usa instanceof para identificar el tipo específico del objeto
            // y mostrar el nombre correspondiente
            if (lugar instanceof JardinBotanico) {
                System.out.println("Lugar: Jardín Botánico");
            } else if (lugar instanceof MuseoDeAntioquia) {
                System.out.println("Lugar: Museo de Antioquia");
            } else if (lugar instanceof ParqueExplora) {
                System.out.println("Lugar: Parque Explora");
            }

            // Se llama al método mostrarHorario()
            // Cada clase hija puede tener su propia implementación (polimorfismo)
            lugar.mostrarHorario();

            // Se obtiene el requisito de entrada del lugar y se imprime
            System.out.println("Requisito: " + lugar.obtenerRequisitoEntrada());

            // Se ejecuta la actividad principal del lugar
            // Este método también puede variar según la clase
            lugar.realizarActividadPrincipal();

            // Línea separadora para organizar la salida en consola
            System.out.println("----------------------------------");
        }
    }
}
