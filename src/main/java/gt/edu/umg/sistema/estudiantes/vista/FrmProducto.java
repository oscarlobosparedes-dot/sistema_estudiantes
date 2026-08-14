package gt.edu.umg.sistema.estudiantes.vista;

import gt.edu.umg.sistema.estudiantes.controlador.ProductoController;
import gt.edu.umg.sistema.estudiantes.modelo.Producto;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 * Formulario de captura y consulta de Productos (persistencia en MySQL).
 */
public class FrmProducto extends JFrame {

    private final ProductoController controller = new ProductoController();

    private final JTextField txtId = new JTextField();
    private final JTextField txtNombre = new JTextField();
    private final JTextField txtPrecio = new JTextField();
    private final JTextField txtExistencia = new JTextField();
    private final JTable tabla = new JTable();

    private final JButton btnGuardar = new JButton("Guardar");
    private final JButton btnActualizar = new JButton("Actualizar");
    private final JButton btnEliminar = new JButton("Eliminar");
    private final JButton btnNuevo = new JButton("Nuevo");

    public FrmProducto() {
        setTitle("Productos");
        setSize(640, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        initUI();
        cargarTabla();
    }

    private void initUI() {
        JPanel form = new JPanel(new GridLayout(4, 2, 8, 8));
        txtId.setEditable(false);
        form.add(new JLabel("ID:"));           form.add(txtId);
        form.add(new JLabel("Nombre:"));       form.add(txtNombre);
        form.add(new JLabel("Precio:"));       form.add(txtPrecio);
        form.add(new JLabel("Existencia:"));   form.add(txtExistencia);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));
        botones.add(btnGuardar);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnNuevo);

        JPanel arriba = new JPanel(new BorderLayout());
        arriba.add(form, BorderLayout.CENTER);
        arriba.add(botones, BorderLayout.SOUTH);
        arriba.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        setLayout(new BorderLayout());
        add(arriba, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        btnGuardar.addActionListener(e -> guardar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnNuevo.addActionListener(e -> limpiar());

        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) cargarSeleccion();
        });
    }

    /** Devuelve un Producto leido de los campos, o null si algun numero es invalido. */
    private Producto leerFormulario() {
        if (txtNombre.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre es obligatorio.");
            return null;
        }
        double precio;
        int existencia;
        try {
            precio = Double.parseDouble(txtPrecio.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El precio debe ser un numero (ej. 25.50).");
            return null;
        }
        try {
            existencia = Integer.parseInt(txtExistencia.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La existencia debe ser un numero entero.");
            return null;
        }
        Producto p = new Producto();
        p.setNombre(txtNombre.getText().trim());
        p.setPrecio(precio);
        p.setExistencia(existencia);
        return p;
    }

    private void guardar() {
        Producto p = leerFormulario();
        if (p == null) return;
        controller.guardar(p);
        JOptionPane.showMessageDialog(this, "Producto guardado con exito.");
        limpiar();
        cargarTabla();
    }

    private void actualizar() {
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un producto de la tabla para actualizar.");
            return;
        }
        Producto p = leerFormulario();
        if (p == null) return;
        p.setIdProducto(Integer.parseInt(txtId.getText().trim()));
        controller.actualizar(p);
        JOptionPane.showMessageDialog(this, "Producto actualizado.");
        limpiar();
        cargarTabla();
    }

    private void eliminar() {
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un producto de la tabla para eliminar.");
            return;
        }
        int op = JOptionPane.showConfirmDialog(this, "Eliminar este producto?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (op == JOptionPane.YES_OPTION) {
            controller.eliminar(Integer.parseInt(txtId.getText().trim()));
            limpiar();
            cargarTabla();
        }
    }

    private void limpiar() {
        txtId.setText("");
        txtNombre.setText("");
        txtPrecio.setText("");
        txtExistencia.setText("");
        tabla.clearSelection();
    }

    private void cargarTabla() {
        String[] cols = {"ID", "Nombre", "Precio", "Existencia"};
        DefaultTableModel modelo = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        List<Producto> lista = controller.listar();
        for (Producto p : lista) {
            modelo.addRow(new Object[]{p.getIdProducto(), p.getNombre(), p.getPrecio(), p.getExistencia()});
        }
        tabla.setModel(modelo);
    }

    private void cargarSeleccion() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) return;
        txtId.setText(String.valueOf(tabla.getValueAt(fila, 0)));
        txtNombre.setText(valor(tabla.getValueAt(fila, 1)));
        txtPrecio.setText(valor(tabla.getValueAt(fila, 2)));
        txtExistencia.setText(valor(tabla.getValueAt(fila, 3)));
    }

    private String valor(Object o) {
        return o == null ? "" : o.toString();
    }
}
