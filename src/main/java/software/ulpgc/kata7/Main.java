package software.ulpgc.kata7;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    static void main() {
        new Main().setVisible(true);
    }

    public Main() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800, 600);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.setTitle("Kata7");

        addLabel();
    }

    private void addLabel() {
        JLabel label = new JLabel("Esta es la kata 7!");
        this.add(label, BorderLayout.CENTER);
    }
}
