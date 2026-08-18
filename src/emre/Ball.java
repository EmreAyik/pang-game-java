package emre;

import java.awt.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Ball {

	private int x, y;
    private int diameter;
    private int dx = 4;  // sağa sola hareket
    private double dy = -15; // zıplama yönü
    private double gravity = 0.5;
    private int floorY = 600; // yere çarpacağı seviye (oyuncunun üst sınırı)
    private static BufferedImage redBallImage;
    private static BufferedImage blueBallImage;
    private BufferedImage currentBallImage;
    private Image scaledImage;
    

    public Ball(int x, int y, int diameter, int dxDirection, int floorY, String backgroundName) {
        this.x = x;
        this.y = y;
        this.diameter = diameter;
        this.dx = dxDirection;
        this.floorY = floorY;

        try {
            if (redBallImage == null)
                redBallImage = ImageIO.read(getClass().getResource("/emre/images/red ball.png"));
            if (blueBallImage == null)
                blueBallImage = ImageIO.read(getClass().getResource("/emre/images/blue.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (backgroundName.equals("bg1") || backgroundName.equals("bg2")) {
            currentBallImage = redBallImage;
        } else {
            currentBallImage = blueBallImage;
        }
        
        scaledImage = currentBallImage.getScaledInstance(diameter, diameter, Image.SCALE_SMOOTH);
        
    }


    public void move(int panelWidth) {
        x += dx;
        y += dy;
        
        dy += gravity; // yerçekimi

        // Yan duvarlardan sekme
        if (x <= 0 || x + diameter >= panelWidth) {
            dx = -dx;
        }

        // Yere çarpınca yukarı zıpla
        if (y + diameter >= floorY) {
            y = floorY - diameter;
            dy = -15; // tekrar zıplama
        }
        
    }
    
    public void setInitialDy(double dy) {
        this.dy = dy;
    }
    

    public void draw(Graphics g) {
        g.drawImage(scaledImage, x, y, null);
    }

   
    public int getX() { return x; }
    public int getY() { return y; }
    public int getDiameter() { return diameter; }
}
