
package emre;

import javax.swing.*;
import java.awt.*;

public class StartPanel extends JPanel {
    private Image splashImage;

    public StartPanel() {
        try {
            splashImage = new ImageIcon(getClass().getResource("/emre/images/start_screen.png")).getImage();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (splashImage != null) {
            // Görseli panelin boyutuna göre çizme
            g.drawImage(splashImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}

