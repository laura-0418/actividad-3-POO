package figurasgeometricas;

public class Principal {

    public static void main(String[] args) {
        // CORRECCIÓN: toda UI Swing debe iniciarse en el Event Dispatch Thread
        javax.swing.SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setResizable(false); // CORRECCIÓN: antes de setVisible
            ventana.setVisible(true);
        });
    }
}
