package com.tito;
public class Main {

    public static void main(String[] args) {

        Biblioteca miBiblioteca = new Biblioteca();

        Recurso libro1 = new Recurso("L001", "Cien años de soledad", TipoRecurso.LIBRO);
        libro1.agregarDetalle("Autor", "Gabriel García Márquez");
        libro1.agregarDetalle("Páginas", "471");
        libro1.agregarDetalle("Edición", "1ra");

        Recurso libro2 = new Recurso("L002", "El principito", TipoRecurso.LIBRO);
        libro2.agregarDetalle("Autor", "Antoine de Saint-Exupéry");
        libro2.agregarDetalle("Páginas", "96");
        libro2.setDisponible(false); // Marcar como prestado

        Recurso revista1 = new Recurso("R001", "La Vida Despues De La Muerte", TipoRecurso.REVISTA);
        revista1.agregarDetalle("Mes", "Mayo");
        revista1.agregarDetalle("Edición", "245");

        Recurso digital1 = new Recurso("D001", "El jardin de las mariposas", TipoRecurso.DIGITAL);
        digital1.agregarDetalle("Formato", "PDF");
        digital1.agregarDetalle("Tamaño", "15 MB");
        digital1.agregarDetalle("URL", "www.biblioteca.edu/el-jardin-de-las-mariposas");

        System.out.println("=== REGISTRO DE RECURSOS ===");
        miBiblioteca.registrarRecurso(libro1);
        miBiblioteca.registrarRecurso(libro2);
        miBiblioteca.registrarRecurso(revista1);
        miBiblioteca.registrarRecurso(digital1);

        miBiblioteca.mostrarInventario();

        miBiblioteca.filtrarPorTipo(TipoRecurso.LIBRO);
        miBiblioteca.filtrarPorTipo(TipoRecurso.REVISTA);
        miBiblioteca.filtrarPorTipo(TipoRecurso.DIGITAL);

        System.out.println("\nBuscando recurso L001...");
        Recurso encontrado = miBiblioteca.buscarPorId("L001");
        if (encontrado != null) {
            System.out.println("Resultado de búsqueda: " + encontrado.getTitulo());
        }

        System.out.println("\nBuscando recurso X999 (inexistente)...");
        miBiblioteca.buscarPorId("X999");

        System.out.println("\n=== PRUEBA DE VALIDACIÓN DE SETTERS ===");
        libro1.setTitulo(""); 
        libro1.agregarDetalle("", "valor vacío"); 
    }
}
