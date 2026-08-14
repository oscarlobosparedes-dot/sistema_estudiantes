package gt.edu.umg.sistema.estudiantes.modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Factura del Sistema de Ventas.
 *
 * - ASOCIACIÓN con Cliente: la factura sabe a qué cliente pertenece.
 *   (Un cliente puede tener muchas facturas: relación 1 a *.)
 * - COMPOSICIÓN con DetalleFactura: la factura CREA y CONTIENE sus
 *   detalles. La lista se crea dentro de la propia factura y solo se
 *   llena con agregarDetalle(). Si la factura desaparece, sus detalles
 *   también: no tienen vida propia fuera de ella.
 */
public class Factura {

    private int idFactura;
    private LocalDate fecha;
    private Cliente cliente;                  // asociación
    private List<DetalleFactura> detalles;    // composición

    public Factura() {
        this.fecha = LocalDate.now();
        this.detalles = new ArrayList<>();
    }

    public Factura(int idFactura, Cliente cliente) {
        this.idFactura = idFactura;
        this.cliente = cliente;
        this.fecha = LocalDate.now();
        this.detalles = new ArrayList<>();
    }

    /**
     * Agrega un renglón (detalle) a la factura.
     */
    public void agregarDetalle(DetalleFactura detalle) {
        detalles.add(detalle);
    }

    /**
     * Total de la factura = suma de los subtotales de cada detalle.
     */
    public double calcularTotal() {
        double total = 0;
        for (DetalleFactura d : detalles) {
            total += d.calcularSubtotal();
        }
        return total;
    }

    public int getIdFactura() {
        return idFactura;
    }

    public void setIdFactura(int idFactura) {
        this.idFactura = idFactura;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<DetalleFactura> getDetalles() {
        return detalles;
    }
}
