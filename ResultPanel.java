import javax.swing.*;
import java.awt.*;
import java.util.Map;
public class ResultPanel extends JFrame {
    public ResultPanel() {
        setTitle("Voting Results");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);

        StringBuilder results = new StringBuilder("Voting Results:\n\n");
        for (Map.Entry<String, Integer> entry : DataStore.getResults().entrySet()) {
            results.append(entry.getKey()).append(": ").append(entry.getValue()).append(" votes\n");
        }

        resultArea.setText(results.toString());

        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            dispose();
            new AdminPanel();
        });

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(backButton);

        add(new JScrollPane(resultArea), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
        setVisible(true);
       
        String winner = "";
int maxVotes = -1;

for (Map.Entry<String, Integer> entry : DataStore.getResults().entrySet()) {
    if (entry.getValue() > maxVotes) {
        maxVotes = entry.getValue();
        winner = entry.getKey();
    }
}

results.append("\nWinner: " + winner + " (" + maxVotes + " votes)\n");
        
    }
}

