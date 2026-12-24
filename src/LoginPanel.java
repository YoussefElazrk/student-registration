import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;

import javax.swing.*;
import javax.swing.plaf.FontUIResource;
import javax.swing.text.StyleContext;
import java.awt.*;
import java.util.Locale;

public class LoginPanel extends JFrame {
    private JPanel mainPanel;
    private JTextField username;
    private JPasswordField password;
    private JButton loginButton;
    private JButton exitButton;

    public LoginPanel() {
        setTitle("Student Registration");
        setSize(400, 300);
        setContentPane(mainPanel);

        loginButton.addActionListener(e -> {
            // admin admin
            String usernameInput = username.getText();
            String passwordInput = password.getText();

            if (usernameInput.equals("admin") && passwordInput.equals("admin")) {
                // JOptionPane.showMessageDialog(mainPanel, "Success");
                this.dispose();
                new StudentsPanel();
            } else {
                JOptionPane.showMessageDialog(mainPanel, "Failed");
            }
        });

        exitButton.addActionListener(e -> System.exit(0));


        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

}
