package model;

import java.time.LocalDate;

public class Libro {
    private int id;
    private String nombre;
    private int genero_id;



    // Constructor vacío
    public Libro() {}

    // Constructor con parámetros
    public Libro(int id, int genero_id, String nombre) {
        this.id = id;
        this.genero_id = genero_id;
        this.nombre = nombre;

    }

    // Getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getGenero_id() { return genero_id; }
    public void setGenero_id(int genero_id) { this.genero_id = genero_id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    @Override
    public String toString() {
        return "Libro{" +
                "id=" + id +
                ", genero ID=" + genero_id +
                ", nombre=" + nombre +
                '}';
    }
}
