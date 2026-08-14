package gt.edu.umg.sistema.estudiantes.vista;

import gt.edu.umg.sistema.estudiantes.controlador.ClienteController;
import gt.edu.umg.sistema.estudiantes.controlador.FacturaController;
import gt.edu.umg.sistema.estudiantes.controlador.ProductoController;
import gt.edu.umg.sistema.estudiantes.modelo.Cliente;
import gt.edu.umg.sistema.estudiantes.modelo.DetalleFactura;
import gt.edu.umg.sistema.estudiantes.modelo.Factura;
import gt.edu.umg.sistema.estudiantes.modelo.Producto;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 * Formulario de Facturacion.
 * Muestra en la practica las relaciones del diagrama:
 *  - ASOCIACION: la factura toma un Cliente (del combo) y cada detalle un Producto.
 *  - COMPOSICION: los DetalleFactura se agregan DENTRO de la factura (agregarDetalle).
 */
public class FrmFactura extends JFrame {

    private final ClienteController clienteController = new ClienteController();
    private final ProductoController productoController = new ProductoController();
    private final FacturaController facturaController = new FacturaController();

    private final JComboBox<Cliente> cboCliente = new JComboBox<>();
    private final JComboBox<Producto> cboProducto = new JComboBox<>();
    private final JTextField txtCantidad = new JTextField();
    private final JTable tblDetalle = new JTable();
    private final JTextField txtTotal = new JTextField();

    private final JButton btnAgregar = new JButton("Agregar producto");
    private final JButton btnEliminar = new JButton("Quitar renglon");
    private final JButton btnGuardar = new JButton("Guardar factura");
    private final JButton btnNueva = new JButton("Nueva factura");

    // La factura "en construccion": ella es duena de sus detalles (composicion).
    private Factura factura = new Factura();

    public FrmFactura() {
        setTitle("Facturacion");
        setSize(760, 580);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        initUI();
        cargarCombos();
        refrescarTabla();
    }

    private void initUI() {
        cboCliente.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean sel, boolean foc) {
                super.getListCellRendererComponent(list, value, index, sel, foc);
                if (value instanceof Cliente) {
                    setText(((Cliente) value).getNombre());
                }
                return this;
            }
        });
        cboProducto.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean sel, boolean foc) {
                super.getListCellRendererComponent(list, value, index, sel, foc);
                if (value instanceof Producto) {
                    Producto p = (Producto) value;
                    setText(p.getNombre() + "  (Q" + p.getPrecio() + " | stock: " + p.getExistencia() + ")");
                }
                return this;
            }
        });

        JPanel top = new JPanel(new GridLayout(2, 2, 8, 8));
        top.add(new JLabel("Cliente:"));
        top.add(cboCliente);
        top.add(new JLabel("Fecha:"));
        top.add(new JLabel(factura.getFecha().toString()));

        JPanel linea = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        linea.add(new JLabel("Producto:"));
        linea.add(cboProducto);
        linea.add(new JLabel("Cantidad:"));
        txtCantidad.setColumns(5);
        linea.add(txtCantidad);
        linea.add(btnAgregar);

        JPanel arriba = new JPanel(new BorderLayout());
        arriba.add(top, BorderLayout.NORTH);
        arriba.add(linea, BorderLayout.SOUTH);
        arriba.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        JScrollPane scroll = new JScrollPane(tblDetalle);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel abajo = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        abajo.add(btnEliminar);
        abajo.add(new JLabel("Total:"));
        txtTotal.setColumns(10);
        txtTotal.setEditable(false);
        abajo.add(txtTotal);
        abajo.add(btnGuardar);
        abajo.add(btnNueva);

        setLayout(new BorderLayout());
        add(arriba, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(abajo, BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> agregarDetalle());
        btnEliminar.addActionListener(e -> quitarDetalle());
        btnGuardar.addActionListener(e -> guardarFactura());
        btnNueva.addActionListener(e -> nuevaFactura());
    }

    private void cargarCombos() {
        cboCliente.removeAllItems();
        for (Cliente c : clienteController.listar()) {
            cboCliente.addItem(c);
        }
        cboProducto.removeAllItems();
        for (Producto p : productoController.listar()) {
            cboProducto.addItem(p);
        }
    }

    private void agregarDetalle() {
        Producto p = (Producto) cboProducto.getSelectedItem();
        if (p == null) {
            JOptionPane.showMessageDialog(this, "No hay productos. Registra productos primero.");
            return;
        }
        int cantidad;
        try {
            cantidad = Integer.parseInt(txtCantidad.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La cantidad debe ser un numero entero.");
            return;
        }
        if (cantidad <= 0) {
            JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor a cero.");
            return;
        }
        // Uso del metodo hayExistencia() del diagrama:
        if (!p.hayExistencia(cantidad)) {
            JOptionPane.showMessageDialog(this, "No hay existencia suficiente. Disponible: " + p.getExistencia());
            return;
        }
        factura.agregarDetalle(new DetalleFactura(p, cantidad));
        txtCantidad.setText("");
        refrescarTabla();
    }

    private void quitarDetalle() {
        int fila = tblDetalle.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un renglon para quitar.");
            return;
        }
        factura.getDetalles().remove(fila);
        refrescarTabla();
    }

    private void guardarFactura() {
        Cliente c = (Cliente) cboCliente.getSelectedItem();
        if (c == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un cliente.");
            return;
        }
        if (factura.getDetalles().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Agrega al menos un producto a la factura.");
            return;
        }
        factura.setCliente(c);
        facturaController.guardar(factura);
        JOptionPane.showMessageDialog(this, "Factura guardada con el numero: " + factura.getIdFactura());
        nuevaFactura();
    }

    private void nuevaFactura() {
        factura = new Factura();
        cargarCombos();
        refrescarTabla();
    }

    private void refrescarTabla() {
        String[] cols = {"Producto", "Cantidad", "Precio unitario", "Subtotal"};
        DefaultTableModel modelo = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (DetalleFactura d : factura.getDetalles()) {
            modelo.addRow(new Object[]{
                d.getProducto().getNombre(),
                d.getCantidad(),
                d.getPrecioUnitario(),
                d.calcularSubtotal()
            });
        }
        tblDetalle.setModel(modelo);
        txtTotal.setText(String.valueOf(factura.calcularTotal()));
    }
}
