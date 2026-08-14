package gt.edu.umg.sistema.estudiantes;

import gt.edu.umg.sistema.estudiantes.vista.MenuPrincipal;

/**
 * Punto de entrada del sistema. Abre el formulario principal (menu).
 */
public class SistemaEstudiantes {

    public static void main(String[] args) {
        // Look and feel Nimbus (si esta disponible)
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            // Si falla, se queda con el look and feel por defecto.
        }

        java.awt.EventQueue.invokeLater(() -> {
            MenuPrincipal menu = new MenuPrincipal();
            menu.setVisible(true);
        });
    }
}
