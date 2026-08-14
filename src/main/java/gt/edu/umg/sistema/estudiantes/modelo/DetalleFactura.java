package gt.edu.umg.sistema.estudiantes.modelo;

/**
 * Renglón (línea) de una factura.
 *
 * - ASOCIACIÓN con Producto: guarda una referencia a un Producto que
 *   existe de forma independiente (no lo "posee", solo lo usa).
 * - Es la "parte" que compone a Factura (ver Factura: COMPOSICIÓN).
 *
 * Se guarda precioUnitario aparte para "congelar" el precio del producto
 * en el momento de la venta, aunque luego cambie en el catálogo.
 */
public class DetalleFactura {

    private Producto producto;      // asociación
    private int cantidad;
    private double precioUnitario;

    public DetalleFactura() {
    }

    public DetalleFactura(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = producto.getPrecio();
    }

    public DetalleFactura(Producto producto, int cantidad, double precioUnitario) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    /**
     * Subtotal del renglón = precio unitario * cantidad.
     */
    public double calcularSubtotal() {
        return precioUnitario * cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }
}
