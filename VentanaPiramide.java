package figurasgeometricas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VentanaPiramide extends JFrame implements ActionListener {

    private Container contenedor;
    private JLabel lblBase, lblAltura, lblApotema, lblVolumen, lblSuperficie;
    private JTextField campoBase, campoAltura, campoApotema;
    private JButton calcular;

    public VentanaPiramide() {
        inicio();
        setTitle("Pirámide");
        setSize(300, 255);
        setLocationRelativeTo(null);
        setResizable(false);
        // CORRECCIÓN: cierre de sub-ventana no termina la aplicación
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        lblBase = new JLabel("Base (cm):");
        lblBase.setBounds(15, 20, 85, 23);

        campoBase = new JTextField();
        campoBase.setBounds(110, 20, 155, 23);

        lblAltura = new JLabel("Altura (cm):");
        lblAltura.setBounds(15, 52, 85, 23);

        campoAltura = new JTextField();
        campoAltura.setBounds(110, 52, 155, 23);

        lblApotema = new JLabel("Apotema (cm):");
        lblApotema.setBounds(15, 84, 90, 23);

        campoApotema = new JTextField();
        campoApotema.setBounds(110, 84, 155, 23);

        calcular = new JButton("Calcular");
        calcular.setBounds(110, 116, 155, 25);
        calcular.addActionListener(this);

        // CORRECCIÓN: ancho extendido a 255px para evitar truncamiento de resultados
        lblVolumen = new JLabel("Volumen (cm\u00B3):");
        lblVolumen.setBounds(15, 155, 255, 23);

        lblSuperficie = new JLabel("Superficie (cm\u00B2):");
        lblSuperficie.setBounds(15, 187, 255, 23);

        contenedor.add(lblBase);
        contenedor.add(campoBase);
        contenedor.add(lblAltura);
        contenedor.add(campoAltura);
        contenedor.add(lblApotema);
        contenedor.add(campoApotema);
        contenedor.add(calcular);
        contenedor.add(lblVolumen);
        contenedor.add(lblSuperficie);
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        try {
            double base    = Double.parseDouble(campoBase.getText().trim());
            double altura  = Double.parseDouble(campoAltura.getText().trim());
            double apotema = Double.parseDouble(campoApotema.getText().trim());
            Piramide piramide = new Piramide(base, altura, apotema);
            lblVolumen.setText(   "Volumen (cm\u00B3): "    + String.format("%.2f", piramide.calcularVolumen()));
            lblSuperficie.setText("Superficie (cm\u00B2): " + String.format("%.2f", piramide.calcularSuperficie()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Campo vacío o formato numérico incorrecto.\nUse punto '.' como separador decimal.",
                "Error de entrada", JOptionPane.ERROR_MESSAGE);
        }
    }
}
