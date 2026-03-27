import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class VentanaEdad extends JFrame implements ActionListener {
    JTextField txtEdad;
    JButton btnAceptar;
    JPanel panelBotones;

    public VentanaEdad() {
        setTitle("Programa Edad");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panelBotones = new JPanel();
        txtEdad = new JTextField(5);
        btnAceptar = new JButton("Validar edad");

        btnAceptar.addActionListener(this);

        panelBotones.add(txtEdad);
        panelBotones.add(btnAceptar);

        add(panelBotones);
    }

    public static void main(String[] args) {
        VentanaEdad ventana = new VentanaEdad();
        ventana.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            int edad = Integer.parseInt(txtEdad.getText());

            if (edad >= 18) {
                JOptionPane.showMessageDialog(this, "Eres mayor de edad");
            } else if (edad >= 0) {
                JOptionPane.showMessageDialog(this, "Eres menor de edad");
            } else {
                JOptionPane.showMessageDialog(this, "Ingresa una edad valida");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Escribe tu edad");
        }
    }
}
