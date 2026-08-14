package gt.edu.umg.sistema.estudiantes.vista;

import java.awt.Font;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.SwingConstants;

/**
 * Formulario principal del sistema. Contiene el menu desde donde se
 * abre cada uno de los formularios.
 */
public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {
        setTitle("Sistema de Ventas");
        setSize(520, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        initMenu();
        initContenido();
    }

    private void initMenu() {
        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("Sistema de Ventas");

        JMenuItem miClientes = new JMenuItem("Clientes");
        JMenuItem miEmpleados = new JMenuItem("Empleados");
        JMenuItem miProductos = new JMenuItem("Productos");
        JMenuItem miFactura = new JMenuItem("Facturacion");
        JMenuItem miEstudiantes = new JMenuItem("Estudiantes");
        JMenuItem miSalir = new JMenuItem("Salir");

        miClientes.addActionListener(this::abrirClientes);
        miEmpleados.addActionListener(this::abrirEmpleados);
        miProductos.addActionListener(this::abrirProductos);
        miFactura.addActionListener(this::abrirFactura);
        miEstudiantes.addActionListener(this::abrirEstudiantes);
        miSalir.addActionListener(e -> System.exit(0));

        menu.add(miClientes);
        menu.add(miEmpleados);
        menu.add(miProductos);
        menu.add(miFactura);
        menu.addSeparator();
        menu.add(miEstudiantes);
        menu.addSeparator();
        menu.add(miSalir);

        barra.add(menu);
        setJMenuBar(barra);
    }

    private void initContenido() {
        JLabel bienvenida = new JLabel("Bienvenido al Sistema de Ventas", SwingConstants.CENTER);
        bienvenida.setFont(bienvenida.getFont().deriveFont(Font.BOLD, 18f));
        add(bienvenida);
    }

    private void abrirClientes(ActionEvent e) {
        new FrmCliente().setVisible(true);
    }

    private void abrirEmpleados(ActionEvent e) {
        new FrmEmpleado().setVisible(true);
    }

    private void abrirProductos(ActionEvent e) {
        new FrmProducto().setVisible(true);
    }

    private void abrirFactura(ActionEvent e) {
        new FrmFactura().setVisible(true);
    }

    private void abrirEstudiantes(ActionEvent e) {
        new FrmEstudiante().setVisible(true);
    }
}
