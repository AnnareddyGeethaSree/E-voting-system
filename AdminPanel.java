// Add this to the imports:
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Map;
import java.awt.BorderLayout;

public class AdminPanel extends JFrame {
    public AdminPanel() {
        setTitle("Admin Panel");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton viewResults = new JButton("View Results");
        JButton resetVotes = new JButton("Reset Votes");
        JButton backButton = new JButton("Back");

        JPanel panel = new JPanel();
        panel.add(viewResults);
        panel.add(resetVotes);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(backButton);

        add(panel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);

        viewResults.addActionListener(e -> new ResultPanel());

        resetVotes.addActionListener(e -> {
            for (String candidate : DataStore.candidates) {
                DataStore.votes.put(candidate, 0);
            }
            DataStore.votedUsers.clear();
            JOptionPane.showMessageDialog(this, "Votes Reset!");
        });

        backButton.addActionListener(e -> {
            dispose();
            new LoginPage();
        });
    }
}

