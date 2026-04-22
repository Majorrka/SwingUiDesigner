import javax.swing.*;

public class KalkulatorBMI extends JFrame{

    private JPanel panel2;
    private JLabel wzrostLabel;
    private JTextField wzrostText;
    private JLabel wagaLabel;
    private JTextField wagaText;
    private JButton obliczButton;
    private JLabel rezultLabel;

    public KalkulatorBMI() {
        setContentPane(panel2);
        setTitle("Kalkulator BMI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setVisible(true);
        obliczButton.addActionListener(e -> obliczBMI());
    }

    private void obliczBMI() {
        try {
            double waga = Double.parseDouble(wagaText.getText());
            double wzrostCm = Double.parseDouble(wzrostText.getText());

            double wzrostM = wzrostCm / 100.0;
            double bmi = waga / (wzrostM * wzrostM);

            rezultLabel.setText(String.format("BMI: %.2f", bmi));

        } catch (NumberFormatException e) {
            rezultLabel.setText("Błąd: wpisz poprawne liczby!");
        }
    }

    public static void main(String[] args) {

        new KalkulatorBMI();
    }
}


