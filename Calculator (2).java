import java.awt.*;
import java.awt.event.*;

public class Calculator extends Frame implements ActionListener {
    TextField tf;
    Button[] numberButtons = new Button[10];
    Button addButton, subButton, mulButton, divButton, eqButton, clrButton;
    Panel panel;
    String operator;
    double num1, num2, result;
     public Calculator() {
        super("Calculator");
        setLayout(new BorderLayout());
        tf = new TextField();
        tf.setEditable(false);
        add(tf, BorderLayout.NORTH);
        panel = new Panel();
        panel.setLayout(new GridLayout(4, 4));
        for (int i = 0; i < 10; i++) {
            numberButtons[i] = new Button(String.valueOf(i));
            numberButtons[i].addActionListener(this);
            panel.add(numberButtons[i]);
        }
        addButton = new Button("+");
        subButton = new Button("-");
        mulButton = new Button("*");
        divButton = new Button("/");
        eqButton = new Button("=");
        clrButton = new Button("C");
        addButton.addActionListener(this);
        subButton.addActionListener(this);
        mulButton.addActionListener(this);
        divButton.addActionListener(this);
        eqButton.addActionListener(this);
        clrButton.addActionListener(this);
        panel.add(addButton);
        panel.add(subButton);
        panel.add(mulButton);
        panel.add(divButton);
        panel.add(eqButton);
        panel.add(clrButton);
        add(panel, BorderLayout.CENTER);
        setSize(430, 350);
        setVisible(true);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        if (command.charAt(0) >= '0' && command.charAt(0) <= '9') {
            tf.setText(tf.getText() + command);
        } else if (command.equals("+")) {
            num1 = Double.parseDouble(tf.getText());
            operator = "+";
            tf.setText("");
        } else if (command.equals("-")) {
            num1 = Double.parseDouble(tf.getText());
            operator = "-";
            tf.setText("");
        } else if (command.equals("*")) {
            num1 = Double.parseDouble(tf.getText());
            operator = "*";
            tf.setText("");
        } else if (command.equals("/")) {
            num1 = Double.parseDouble(tf.getText());
            operator = "/";
            tf.setText("");
        } else if (command.equals("=")) {
            num2 = Double.parseDouble(tf.getText());
            switch (operator) {
                case "+":
                    result = num1 +num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":
                    result = num1 / num2;
                    break;
            }
            tf.setText(String.valueOf(result));
        } else if (command.equals("C")) {
            tf.setText("");
        }
    }
    public static void main(String[] args) {
        new Calculator();
    }
}
