package com.tito;
import java.util.HashMap;
import java.util.Map;

public class Recurso {

    private String id;
    private String titulo;
    private TipoRecurso tipo;
    private boolean disponible;
    private Map<String, String> detalles;

    public Recurso(String id, String titulo, TipoRecurso tipo) {
        this.id = id;
        this.titulo = titulo;
        this.tipo = tipo;
        this.disponible = true; 
        this.detalles = new HashMap<>();
    }

    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public TipoRecurso getTipo() {
        return tipo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public Map<String, String> getDetalles() {
        return detalles;
    }

    public void setId(String id) {
        if (id != null && !id.trim().isEmpty()) {
            this.id = id;
        } else {
            System.out.println("Error: El ID no puede estar vacío.");
        }
    }

    public void setTitulo(String titulo) {
        if (titulo != null && !titulo.trim().isEmpty()) {
            this.titulo = titulo;
        } else {
            System.out.println("Error: El título no puede estar vacío.");
        }
    }

    public void setTipo(TipoRecurso tipo) {
        if (tipo != null) {
            this.tipo = tipo;
        } else {
            System.out.println("Error: El tipo de recurso no puede ser nulo.");
        }
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public void agregarDetalle(String clave, String valor) {
        if (clave != null && !clave.trim().isEmpty()
                && valor != null && !valor.trim().isEmpty()) {
            detalles.put(clave, valor);
        } else {
            System.out.println("Error: La clave y el valor del detalle no pueden estar vacíos.");
        }
    }

    public void mostrarFichaTecnica() {
        System.out.println("---------------------------");
        System.out.println("[" + tipo + "] ID: " + id);
        System.out.println("Título: " + titulo);
        System.out.println("Estado: " + (disponible ? "Disponible" : "Prestado"));

        detalles.forEach((llave, valor) -> System.out.println(llave + ": " + valor));
    }
}
