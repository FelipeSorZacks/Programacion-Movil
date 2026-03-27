import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class CalculadoraGrafica extends JFrame {

    JTextField num1, num2;
    JButton btnSumar, btnRestar, btnMultiplicar, btnDividir;
    JLabel resultado;
    Font fuente = new Font("Arial", 1, 60);

    public CalculadoraGrafica() {
        setTitle("casio");
        setSize(400, 400);
        setDefaultCloseOperation(3);
        setLayout(new GridLayout(4, 1));

        num1 = new JTextField(10);
        num1.setFont(fuente);
        num2 = new JTextField(10);
        num2.setFont(fuente);
        btnSumar = new JButton("+");
        btnRestar = new JButton("-");
        btnMultiplicar = new JButton("x");
        btnDividir = new JButton("/");
        JPanel pOpciones = new JPanel();
        pOpciones.add(btnSumar);
        pOpciones.add(btnRestar);
        pOpciones.add(btnMultiplicar);
        pOpciones.add(btnDividir);
        resultado = new JLabel();
        resultado.setFont(fuente);
        add(num1);
        add(num2);
        add(pOpciones);
        add(resultado);

        btnSumar.addActionListener(e -> calcular("+"));
        btnRestar.addActionListener(e -> calcular("-"));
        btnMultiplicar.addActionListener(e -> calcular("*"));
        btnDividir.addActionListener(e -> calcular("/"));

    }

    public void calcular(String operador){
        Double n1 = Double.parseDouble(num1.getText() + "");
        Double n2 = Double.parseDouble(num2.getText() + "");
        Double res=null;
        switch(operador){
            case "+":  res = n1 + n2; break;
            case "-":  res = n1 - n2; break;
            case "*":  res = n1*n2; break;
            case "/":  res = n1/n2; break;
        }
        resultado.setText(res+"");
    }

    public static void main(String[] args) {
        CalculadoraGrafica cg = new CalculadoraGrafica();
        cg.setVisible(true);
    }

}
