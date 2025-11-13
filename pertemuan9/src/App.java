import java.awt.Color;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JPanel;
import java.awt.GridLayout;

public class App {
    public static void main(String[] args) throws Exception {
        String appName = "Simple Swing App";
        int width = 600;
        int height = 400;

        JFrame frame = new JFrame(appName);
        // set properties
        // Layout or position your components as needed before this

        JPanel panel = new JPanel();
        panel.setBackground(new Color(127, 0, 127));
        panel.add(new JButton("Click Me"));
        frame.add(panel);

        frame.setLayout(new GridLayout(2, 2));
        frame.add(new JButton("Button 1"));
        frame.add(new JButton("Button 2"));
        frame.add(new JButton("Button 3"));
        frame.add(new JButton("Button 4"));

        // JMenuBar menuBar = new JMenuBar();

        // JMenu viewMenu = new JMenu("View");
        // JCheckBoxMenuItem darkModeItem = new JCheckBoxMenuItem("Enable Dark Mode");

        // darkModeItem.addActionListener(e -> {
        // boolean enabled = darkModeItem.isSelected();
        // System.out.println("Dark Mode enabled: " + enabled);
        // });

        // viewMenu.add(darkModeItem);
        // menuBar.add(viewMenu);

        // frame.setJMenuBar(menuBar);

        //

        frame.setSize(width, height);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
