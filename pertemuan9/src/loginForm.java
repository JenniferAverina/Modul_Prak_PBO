import java.awt.Color;
import java.awt.Component;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

class TextBox extends JPanel {
    private JLabel label;
    private JTextField textField;

    public TextBox(String label, int x, int y) {
        this(label, x, y, false);
    }

    public TextBox(String label, int x, int y, boolean isPassword) {
        super();
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.label = new JLabel(label);
        this.textField = isPassword ? new JPasswordField(20) : new JTextField(20);
        this.add(this.label);
        this.add(this.textField);
        this.setBounds(x,y,400,50);

        this.label.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.textField.setAlignmentX(Component.LEFT_ALIGNMENT);
    }
}

public class loginForm {
    public static void main(String[] args) {
        String appName = "Simple Swing App";
        int width = 600;
        int height = 400;

        JFrame frame = new JFrame(appName);
        JPanel tab1 = new JPanel();
        tab1.setLayout(null); // Set layout null untuk menggunakan setBounds
        tab1.setBackground(new Color(250, 220, 242));
        
        frame.add(tab1);

        // email
        JLabel userLabel = new JLabel("email: ");
        userLabel.setBounds(50, 50, 80, 25);
        tab1.add(userLabel);

        JTextField userField = new JTextField(15);
        userField.setBounds(150, 50, 200, 25);
        tab1.add(userField);

        // password
        JLabel passLabel = new JLabel("password: ");
        passLabel.setBounds(50, 100, 80, 25);
        tab1.add(passLabel);

        JTextField passField = new JPasswordField(15); //polimorfisme
        passField.setBounds(150, 100, 200, 25);
        tab1.add(passField);

        JButton button = new JButton("Login");
        button.setBounds(150, 150, 100, 25);
        tab1.add(button);
        
        tab1.add(new TextBox("test", 100, 200));
        frame.setSize(width, height);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
