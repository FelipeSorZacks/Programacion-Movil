import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class Gato01 extends JFrame implements ActionListener{
    JButton botones [] = new JButton[9];
    boolean turnoX;
    Font fuente  = new Font("Arial", 1, 50);

    public Gato01(){
        setSize(400,400);
        setTitle("Juego Gato");
        setDefaultCloseOperation(3);
        setLayout(new GridLayout(3, 3));

        /*
        botones[0] = new JButton("");
        Font fuente  = new Font("Arial", 1, 50);
        botones[0].setFont(fuente);
        botones[0].addActionListener(this);
        add(botones[0]);
        */

        for(int i=0; i<botones.length;i++){
            botones[i] = new JButton("");
            botones[i].setFont(fuente);
            botones[i].addActionListener(this);
            add(botones[i]);
        }


    }

    public void actionPerformed(ActionEvent e){
        String letra;
        if(turnoX){
            letra = "X";
            turnoX=false;
        }else{
            letra = "O";
            turnoX=true;
        }
        for(int i=0;i<botones.length;i++){
            if((e.getSource()==botones[i])){
                botones[i].setText(letra);
                botones[i].setEnabled(false);
                validarJuego();
            }
        }
    }

    public void validarJuego() {
        int[][] combinaciones = {
                {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
                {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
                {0, 4, 8}, {2, 4, 6}
        };

        for (int[] combinacion : combinaciones) {
            String a = botones[combinacion[0]].getText();
            String b = botones[combinacion[1]].getText();
            String c = botones[combinacion[2]].getText();

            if (!a.equals("") && a.equals(b) && a.equals(c)) {
                terminarJuego("Ha ganado " + a);
                return;
            }
        }

        boolean tableroLleno = true;
        for (JButton boton : botones) {
            if (boton.getText().equals("")) {
                tableroLleno = false;
                break;
            }
        }

        if (tableroLleno) {
            terminarJuego("La partida termino en empate");
        }
    }

    public void terminarJuego(String mensaje) {
        for (JButton boton : botones) {
            boton.setEnabled(false);
        }
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public static void main(String[] args) {
        Gato01 gato = new Gato01();
        gato.setVisible(true);
    }
}
