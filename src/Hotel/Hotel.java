package Hotel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Hotel {
    private JFrame frame;
    private JTextField katetField;
    private JTextArea resultArea;
    private JButton calculateButton;
    private int totalDhomat = 0;
    private int totaliIDhomaveTeZena = 0;
    private JPanel panel1;

    public Hotel() {
        frame = new JFrame("Llogaritesi i zenies se hotelit");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout());

        JLabel floorsLabel = new JLabel("Shkruani numrin e kateve:");
        katetField = new JTextField(10);
        calculateButton = new JButton("Llogarit");
        resultArea = new JTextArea(10, 30);
        resultArea.setEditable(false);

        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateOccupancy();
            }
        });

        frame.add(floorsLabel);
        frame.add(katetField);
        frame.add(calculateButton);
        frame.add(new JScrollPane(resultArea));

        frame.setVisible(true);
    }

    private void calculateOccupancy() {
        totalDhomat = 0;
        totaliIDhomaveTeZena = 0;

        int numKateve;
        try {
            numKateve = Integer.parseInt(katetField.getText());
            if (numKateve < 1) {
                resultArea.setText("Ju lutemi shkruani te pakten 1 kat:");
                return;
            }
        } catch (NumberFormatException e) {
            resultArea.setText("Dicka shkoi keq!Ju lutemi shkruani nje numer te vlefshem:");
            return;
        }

        for (int kati = 1; kati <= numKateve; kati++) {
            String Dhomat = JOptionPane.showInputDialog(frame, "Shkruani numrin e dhomave ne kete kat " + kati + " (max 10):");
            int dhomaNeKat;
            try {
                dhomaNeKat = Integer.parseInt(Dhomat);
                if (dhomaNeKat < 1 || dhomaNeKat > 10) {
                    resultArea.setText("Ju lutemi vendosni nje numer midis 1 dhe 10:");
                    return;
                }
            } catch (NumberFormatException e) {
                resultArea.setText("Dicka shkoi keq!Ju lutemi shkruani një numer te vlefshem: ");
                return;
            }

            String occupiedInput = JOptionPane.showInputDialog(frame, "Shkruani numrin e dhomave te zena ne kete kat" + kati + ":");
            int DhomatEZena;
            try {
                DhomatEZena = Integer.parseInt(occupiedInput);
                if (DhomatEZena < 0 || DhomatEZena > dhomaNeKat) {
                    resultArea.setText("Ju lutemi vendosni një numer midis 0 dhe " + dhomaNeKat + ".");
                    return;
                }
            } catch (NumberFormatException e) {
                resultArea.setText("Dicka shkoi keq!Ju lutemi shkruani një numer te vlefshem:");
                return;
            }

            totalDhomat += dhomaNeKat;
            totaliIDhomaveTeZena += DhomatEZena;
        }

        int DhomaTeDisponeshme = totalDhomat - totaliIDhomaveTeZena;
        double ShkallaEZenies = (totalDhomat > 0) ? ((double) totaliIDhomaveTeZena / totalDhomat) * 100 : 0;

        resultArea.setText("--- Raporti i hotelit ---\n" +
                "Totali i dhomave : " + totalDhomat + "\n" +
                "Dhoma te zena : " + totaliIDhomaveTeZena + "\n" +
                "Dhoma te lira: " + DhomaTeDisponeshme + "\n" +
                String.format("Hoteli eshte i zene : %.2f%%", ShkallaEZenies));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Hotel());
    }

    private void createUIComponents() {
    }
}