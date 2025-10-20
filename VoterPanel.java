import javax.swing.*;
import java.awt.*;
// Add this to the imports:
import java.awt.BorderLayout;

public class VoterPanel extends JFrame {
    public VoterPanel() {
        setTitle("Voter Panel");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel label = new JLabel("Select a candidate to vote:");
        ButtonGroup group = new ButtonGroup();
        JPanel radioPanel = new JPanel(new GridLayout(0, 1));

        for (String candidate : DataStore.candidates) {
            JRadioButton rb = new JRadioButton(candidate);
            rb.setActionCommand(candidate);
            group.add(rb);
            radioPanel.add(rb);
        }

        JButton voteBtn = new JButton("Vote");
        JButton backButton = new JButton("Back");

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(voteBtn);
        bottomPanel.add(backButton);

        voteBtn.addActionListener(e -> {
            if (group.getSelection() != null) {
                String selected = group.getSelection().getActionCommand();
                DataStore.vote(selected);
                JOptionPane.showMessageDialog(this, "You voted for: " + selected);
                dispose();
                new LoginPage();
            } else {
                JOptionPane.showMessageDialog(this, "Please select a candidate!");
            }
        });

        backButton.addActionListener(e -> {
            dispose();
            new LoginPage();
        });

        add(label, BorderLayout.NORTH);
        add(radioPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
        setVisible(true);
    }
}

