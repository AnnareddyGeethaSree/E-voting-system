import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginPage extends JFrame {
    public LoginPage() {
        setTitle("e-Voting Login");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel userLabel = new JLabel("Username:");
        JTextField username = new JTextField(10);
        JLabel passLabel = new JLabel("Password:");
        JPasswordField password = new JPasswordField(10);
        JButton login = new JButton("Login");

        JPanel panel = new JPanel(new GridLayout(3, 2));
        panel.add(userLabel);
        panel.add(username);
        panel.add(passLabel);
        panel.add(password);
        panel.add(new JLabel(""));
        panel.add(login);

        add(panel);
        setVisible(true);

        login.addActionListener(e -> {
            String user = username.getText();
            String pass = new String(password.getPassword());

            if (user.equals("admin") && pass.equals("admin123")) {
                dispose();
                new AdminPanel();
            } else if (user.startsWith("voter") && pass.equals("vote")) {
                if (!DataStore.votedUsers.contains(user)) {
                    DataStore.votedUsers.add(user);
                    dispose();
                    new VoterPanel();
                } else {
                    JOptionPane.showMessageDialog(this, "You have already voted!");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials!");
            }
        });
    }
}
