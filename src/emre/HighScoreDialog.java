package emre;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class HighScoreDialog extends JDialog {

    public HighScoreDialog(JFrame parent) {
        super(parent, "Global High Scores", true);

        List<HighScoreManager.ScoreEntry> topScores =
                HighScoreManager.getTopScores("score_history.txt", 10);

        StringBuilder sb = new StringBuilder("<html><h2>Top 10 Scores</h2><ol>");

        for (HighScoreManager.ScoreEntry entry : topScores) {
            sb.append("<li>").append(entry.toString()).append("</li>");
        }

        sb.append("</ol></html>");

        JLabel label = new JLabel(sb.toString());
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        JScrollPane scrollPane = new JScrollPane(label);

        add(scrollPane, BorderLayout.CENTER);

        setSize(400, 300);
        setLocationRelativeTo(parent);
    }
}
