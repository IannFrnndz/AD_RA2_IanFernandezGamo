package model;

public class Pedido {

    private int id;
    private String detalle;
    private int cliente_id;
    private int libro_id;



    // Constructor vacío
    public Pedido() {}

    // Constructor con parámetros
    public Pedido(int id, String detalle, int cliente_id, int libro_id) {
        this.id = id;
        this.detalle = detalle;
        this.cliente_id = cliente_id;
        this.libro_id = libro_id;

    }

    // Getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDetalle() { return detalle; }
    public void setDetalle(String detalle) { this.detalle = detalle; }

    public int getCliente_id() { return cliente_id; }
    public void setCliente_id(int cliente_id) { this.cliente_id = cliente_id; }

    public int getLibro_id() { return libro_id; }
    public void setLibro_id(int libro_id) { this.libro_id = libro_id; }



    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id +
                ", detalle" + detalle +
                ", cliente ID=" + cliente_id +
                ", libro ID=" + libro_id +
                '}';
    }
}
