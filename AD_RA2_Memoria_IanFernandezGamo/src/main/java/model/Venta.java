package model;

public class Venta {

    private int id;
    private int detalle_id;



    // Constructor vacío
    public Venta() {}

    // Constructor con parámetros
    public Venta(int id, int detalle_id) {
        this.id = id;
        this.detalle_id = detalle_id;
    }

    // Getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getDetalle_id() { return detalle_id; }
    public void setDetalle_id(int detalle_id) { this.detalle_id = detalle_id; }

    @Override
    public String toString() {
        return "Venta{" +
                "id=" + id +
                ", detalle ID =" + detalle_id +
                '}';
    }
}
