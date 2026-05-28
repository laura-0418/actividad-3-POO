package figurasgeometricas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VentanaPrincipal extends JFrame implements ActionListener {

    private Container contenedor;
    // CORRECCIÓN: renombrados para evitar shadowing con variables locales en actionPerformed
    private JButton btnCilindro, btnEsfera, btnPiramide;

    public VentanaPrincipal() {
        inicio();
        setTitle("Figuras Geométricas");
        setSize(350, 160);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        btnCilindro = new JButton("Cilindro");
        btnCilindro.setBounds(20, 50, 90, 30);
        btnCilindro.addActionListener(this);

        btnEsfera = new JButton("Esfera");
        btnEsfera.setBounds(128, 50, 90, 30);
        btnEsfera.addActionListener(this);

        btnPiramide = new JButton("Pirámide");
        btnPiramide.setBounds(236, 50, 90, 30);
        btnPiramide.addActionListener(this);

        contenedor.add(btnCilindro);
        contenedor.add(btnEsfera);
        contenedor.add(btnPiramide);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        // CORRECCIÓN: sin shadowing — variables de ventana tienen nombres distintos a los botones
        if (evento.getSource() == btnEsfera) {
            new VentanaEsfera().setVisible(true);
        } else if (evento.getSource() == btnCilindro) {
            new VentanaCilindro().setVisible(true);
        } else if (evento.getSource() == btnPiramide) {
            new VentanaPiramide().setVisible(true);
        }
    }
}
