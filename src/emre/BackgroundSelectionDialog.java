package emre;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;
//import java.awt.event.ActionListener;

public class BackgroundSelectionDialog extends JDialog{

	public interface SelectionListener {
        void onBackgroundSelected(String backgroundName);
    }

	public BackgroundSelectionDialog(Window parent, Consumer<String> onBackgroundSelected) {
		super(parent, "Arka Plan Seçimi", ModalityType.APPLICATION_MODAL);
        setSize(600, 400);
        setLocationRelativeTo(parent);

        JPanel panel = new JPanel(new GridLayout(2, 2, 20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Şimdilik düğmelere isim veriyoruz, sonra görseller ekleriz
        String[] backgrounds = { "bg1", "bg2", "bg3", "bg4" };

        for (String bg : backgrounds) {
        	ImageIcon icon = new ImageIcon(getClass().getResource("images/" + bg + ".png"));
        	Image scaled = icon.getImage().getScaledInstance(220, 165, Image.SCALE_SMOOTH);
        	JButton button = new JButton(new ImageIcon(scaled));

        	
            button.setMargin(new Insets(0, 0, 0, 0));
            button.setBorderPainted(false);
            button.setFocusPainted(false);
            button.setContentAreaFilled(false);
        	
        	
            button.addActionListener(e -> {
            	onBackgroundSelected.accept(bg);
                dispose();
            });
            panel.add(button);
        }

        add(panel);
    }
}
