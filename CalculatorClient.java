package Calculatrice;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.net.Socket;
public class CalculatorClient {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);

        JTextField inputField = new JTextField();
        JButton calculateButton = new JButton("Calculate");
        JLabel resultLabel = new JLabel("Result:");

        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String operation = inputField.getText();
                try {
                    Socket socket = new Socket("192.168.1.5", 12345);
                    PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
                    BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));

                    writer.println(operation);

                    String result = reader.readLine();
                    resultLabel.setText("Result: " + result);

                    writer.close();
                    reader.close();
                    socket.close();

                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        });

        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        frame.add(inputField);
        frame.add(calculateButton);
        frame.add(resultLabel);

        frame.setVisible(true);
    }
}

