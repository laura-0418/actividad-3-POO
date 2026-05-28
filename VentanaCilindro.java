package figurasgeometricas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VentanaCilindro extends JFrame implements ActionListener {

    private Container contenedor;
    private JLabel lblRadio, lblAltura, lblVolumen, lblSuperficie;
    private JTextField campoRadio, campoAltura;
    private JButton calcular;

    public VentanaCilindro() {
        inicio();
        setTitle("Cilindro");
        setSize(300, 220);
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

        lblAltura = new JLabel("Altura (cm):");
        lblAltura.setBounds(15, 52, 80, 23);

        campoAltura = new JTextField();
        campoAltura.setBounds(105, 52, 160, 23);

        calcular = new JButton("Calcular");
        calcular.setBounds(105, 84, 160, 25);
        calcular.addActionListener(this);

        // CORRECCIÓN: ancho extendido a 255px para evitar truncamiento de resultados
        lblVolumen = new JLabel("Volumen (cm\u00B3):");
        lblVolumen.setBounds(15, 122, 255, 23);

        lblSuperficie = new JLabel("Superficie (cm\u00B2):");
        lblSuperficie.setBounds(15, 154, 255, 23);

        contenedor.add(lblRadio);
        contenedor.add(campoRadio);
        contenedor.add(lblAltura);
        contenedor.add(campoAltura);
        contenedor.add(calcular);
        contenedor.add(lblVolumen);
        contenedor.add(lblSuperficie);
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        try {
            double radio  = Double.parseDouble(campoRadio.getText().trim());
            double altura = Double.parseDouble(campoAltura.getText().trim());
            Cilindro cilindro = new Cilindro(radio, altura);
            lblVolumen.setText(   "Volumen (cm\u00B3): "   + String.format("%.2f", cilindro.calcularVolumen()));
            lblSuperficie.setText("Superficie (cm\u00B2): " + String.format("%.2f", cilindro.calcularSuperficie()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Campo vacío o formato numérico incorrecto.\nUse punto '.' como separador decimal.",
                "Error de entrada", JOptionPane.ERROR_MESSAGE);
        }
    }
}
