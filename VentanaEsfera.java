package figurasgeometricas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VentanaEsfera extends JFrame implements ActionListener {

    private Container contenedor;
    private JLabel lblRadio, lblVolumen, lblSuperficie;
    private JTextField campoRadio;
    private JButton calcular;

    public VentanaEsfera() {
        inicio();
        setTitle("Esfera");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setResizable(false);
        // CORRECCIÓN: cierre de sub-ventana no termina la aplicación
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        lblRadio = new JLabel("Radio (cm):");
        lblRadio.setBounds(15, 20, 80, 23);

        campoRadio = new JTextField();
        campoRadio.setBounds(105, 20, 160, 23);

        calcular = new JButton("Calcular");
        calcular.setBounds(105, 52, 160, 25);
        calcular.addActionListener(this);

        // CORRECCIÓN: ancho extendido a 255px para evitar truncamiento de resultados
        lblVolumen = new JLabel("Volumen (cm\u00B3):");
        lblVolumen.setBounds(15, 95, 255, 23);

        lblSuperficie = new JLabel("Superficie (cm\u00B2):");
        lblSuperficie.setBounds(15, 127, 255, 23);

        contenedor.add(lblRadio);
        contenedor.add(campoRadio);
        contenedor.add(calcular);
        contenedor.add(lblVolumen);
        contenedor.add(lblSuperficie);
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        try {
            double radio = Double.parseDouble(campoRadio.getText().trim());
            Esfera esfera = new Esfera(radio);
            lblVolumen.setText(   "Volumen (cm\u00B3): "    + String.format("%.2f", esfera.calcularVolumen()));
            lblSuperficie.setText("Superficie (cm\u00B2): " + String.format("%.2f", esfera.calcularSuperficie()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Campo vacío o formato numérico incorrecto.\nUse punto '.' como separador decimal.",
                "Error de entrada", JOptionPane.ERROR_MESSAGE);
        }
    }
}
