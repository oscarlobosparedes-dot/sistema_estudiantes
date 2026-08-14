package gt.edu.umg.sistema.estudiantes.vista;

import gt.edu.umg.sistema.estudiantes.controlador.ClienteController;
import gt.edu.umg.sistema.estudiantes.modelo.Cliente;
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
 * Formulario de captura y consulta de Clientes (persistencia en MySQL).
 */
public class FrmCliente extends JFrame {

    private final ClienteController controller = new ClienteController();

    private final JTextField txtId = new JTextField();
    private final JTextField txtNombre = new JTextField();
    private final JTextField txtNit = new JTextField();
    private final JTextField txtTelefono = new JTextField();
    private final JTextField txtDireccion = new JTextField();
    private final JTable tabla = new JTable();

    private final JButton btnGuardar = new JButton("Guardar");
    private final JButton btnActualizar = new JButton("Actualizar");
    private final JButton btnEliminar = new JButton("Eliminar");
    private final JButton btnNuevo = new JButton("Nuevo");

    public FrmCliente() {
        setTitle("Clientes");
        setSize(640, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        initUI();
        cargarTabla();
    }

    private void initUI() {
        JPanel form = new JPanel(new GridLayout(5, 2, 8, 8));
        txtId.setEditable(false);
        form.add(new JLabel("ID:"));         form.add(txtId);
        form.add(new JLabel("Nombre:"));     form.add(txtNombre);
        form.add(new JLabel("NIT:"));        form.add(txtNit);
        form.add(new JLabel("Telefono:"));   form.add(txtTelefono);
        form.add(new JLabel("Direccion:"));  form.add(txtDireccion);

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

    private void guardar() {
        if (txtNombre.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre es obligatorio.");
            return;
        }
        Cliente c = new Cliente();
        c.setNombre(txtNombre.getText().trim());
        c.setNit(txtNit.getText().trim());
        c.setTelefono(txtTelefono.getText().trim());
        c.setDireccion(txtDireccion.getText().trim());
        controller.guardar(c);
        JOptionPane.showMessageDialog(this, "Cliente guardado con exito.");
        limpiar();
        cargarTabla();
    }

    private void actualizar() {
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un cliente de la tabla para actualizar.");
            return;
        }
        Cliente c = new Cliente();
        c.setId(Integer.parseInt(txtId.getText().trim()));
        c.setNombre(txtNombre.getText().trim());
        c.setNit(txtNit.getText().trim());
        c.setTelefono(txtTelefono.getText().trim());
        c.setDireccion(txtDireccion.getText().trim());
        controller.actualizar(c);
        JOptionPane.showMessageDialog(this, "Cliente actualizado.");
        limpiar();
        cargarTabla();
    }

    private void eliminar() {
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un cliente de la tabla para eliminar.");
            return;
        }
        int op = JOptionPane.showConfirmDialog(this, "Eliminar este cliente?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (op == JOptionPane.YES_OPTION) {
            controller.eliminar(Integer.parseInt(txtId.getText().trim()));
            limpiar();
            cargarTabla();
        }
    }

    private void limpiar() {
        txtId.setText("");
        txtNombre.setText("");
        txtNit.setText("");
        txtTelefono.setText("");
        txtDireccion.setText("");
        tabla.clearSelection();
    }

    private void cargarTabla() {
        String[] cols = {"ID", "Nombre", "NIT", "Telefono", "Direccion"};
        DefaultTableModel modelo = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        List<Cliente> lista = controller.listar();
        for (Cliente c : lista) {
            modelo.addRow(new Object[]{c.getId(), c.getNombre(), c.getNit(), c.getTelefono(), c.getDireccion()});
        }
        tabla.setModel(modelo);
    }

    private void cargarSeleccion() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) return;
        txtId.setText(String.valueOf(tabla.getValueAt(fila, 0)));
        txtNombre.setText(valor(tabla.getValueAt(fila, 1)));
        txtNit.setText(valor(tabla.getValueAt(fila, 2)));
        txtTelefono.setText(valor(tabla.getValueAt(fila, 3)));
        txtDireccion.setText(valor(tabla.getValueAt(fila, 4)));
    }

    private String valor(Object o) {
        return o == null ? "" : o.toString();
    }
}
