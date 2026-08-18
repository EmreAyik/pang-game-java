package emre;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class DifficultySelectionDialog extends JDialog {

	

	 public DifficultySelectionDialog(Window parent, Consumer<String> onDifficultySelected){
		 super(parent, "Zorluk Seviyesi Seç", ModalityType.APPLICATION_MODAL);
        setSize(300, 200);
        setLocationRelativeTo(parent);

        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));

        String[] difficulties = { "Novice", "Intermediate", "Advanced" };

        for (String diff : difficulties) {
            JButton button = new JButton(diff);
            button.addActionListener(e -> {
            	onDifficultySelected.accept(diff);
                dispose();
            });
            panel.add(button);
        }

        add(panel);
    }
}
