package gt.edu.umg.sistema.estudiantes.modelo;

/**
 * Producto del Sistema de Ventas.
 * Se relaciona con DetalleFactura por ASOCIACIÓN: un producto puede
 * aparecer en muchos detalles de factura, pero existe por su cuenta.
 */
public class Producto {

    private int idProducto;
    private String nombre;
    private double precio;
    private int existencia;

    public Producto() {
    }

    public Producto(int idProducto, String nombre, double precio, int existencia) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.precio = precio;
        this.existencia = existencia;
    }

    /**
     * Devuelve true si hay existencia suficiente para la cantidad solicitada.
     */
    public boolean hayExistencia(int cantidad) {
        return existencia >= cantidad;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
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

    public int getExistencia() {
        return existencia;
    }

    public void setExistencia(int existencia) {
        this.existencia = existencia;
    }
}
