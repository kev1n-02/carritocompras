package models;

public class Producto {
    // Encapsulamos y declaramos las variables del objeto producto
    private Long id;
    private String nombre;
    private String tipo;
    private double precio;

    /*
     *
     * */
    public Producto(){}

    /*
     *
     * */
    public Producto(Long idProducto, String nombre, String tipo, double precio) {
        this.id = idProducto;
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
    }

    /*
     *
     *  */
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
