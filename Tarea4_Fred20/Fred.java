import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class Fred extends JFrame implements ActionListener {

    JButton[] casillas = new JButton[4];
    int[] secuencia = new int[5];
    int turnoJugador = 0;
    boolean puedeJugar = false;
    Random random = new Random();
    Color[] colores = {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW};

    public Fred() {
        setTitle("Fred20");
        setDefaultCloseOperation(3);
        setSize(300, 300);
        setLayout(new GridLayout(2, 2));

        for (int i = 0; i < 4; i++) {
            casillas[i] = new JButton();
            casillas[i].setBackground(Color.LIGHT_GRAY);
            casillas[i].addActionListener(this);
            add(casillas[i]);
        }

        generarSecuencia();
        mostrarSecuencia();
    }

    public void generarSecuencia() {

        for (int i = 0; i < secuencia.length; i++) {
            secuencia[i] = random.nextInt(4);
        }

        for (int s : secuencia) {
            System.out.print(s + " ");
        }
    }

    public void mostrarSecuencia() {
        Thread hilo = new Thread(new Runnable() {
            @Override
            public void run() {
                puedeJugar = false;
                turnoJugador = 0;
                try {
                    for (int i = 0; i < secuencia.length; i++) {
                        int indice = secuencia[i];
                        encenderBoton(indice);
                        Thread.sleep(400);
                    }
                    puedeJugar = true;
                } catch (Exception e) {
                }
            }            
        });
        hilo.start();
    }

    public void encenderBoton(int indice) throws InterruptedException {
        casillas[indice].setBackground(colores[indice]);
        Thread.sleep(700);
        casillas[indice].setBackground(Color.LIGHT_GRAY);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!puedeJugar) {
            return;
        }

        for (int i = 0; i < casillas.length; i++) {
            if (e.getSource() == casillas[i]) {
                responderJugada(i);
                break;
            }
        }
    }

    public void responderJugada(int indice) {
        Thread hilo = new Thread(() -> {
            try {
                encenderBoton(indice);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        });
        hilo.start();

        if (indice == secuencia[turnoJugador]) {
            turnoJugador++;
            if (turnoJugador == secuencia.length) {
                puedeJugar = false;
                JOptionPane.showMessageDialog(this, "Ganaste");
            }
        } else {
            puedeJugar = false;
            JOptionPane.showMessageDialog(this, "Perdiste");
        }
    }
   
    public static void main(String[] args) {
        Fred f = new Fred();
        f.setVisible(true);
    }

}
