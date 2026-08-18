package emre;


import java.awt.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Player {

	private int x, y;
    private final int width = 40;
    private final int height = 40;
    private final int speed = 5;

    private BufferedImage imgRight;
    private BufferedImage imgLeft;
    private BufferedImage imgStop;

    private boolean facingLeft = false;
    private boolean moving = false;

    
    

    public Player(int startX, int startY) {
        this.x = startX;
        this.y = startY;
        
        try {
            imgRight = ImageIO.read(getClass().getResource("/emre/images/player_right.png"));
            imgLeft = ImageIO.read(getClass().getResource("/emre/images/player_left.png"));
            imgStop = ImageIO.read(getClass().getResource("/emre/images/player_stop.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void moveLeft() {
        x -= speed;
        if (x < 0) x = 0; // sol kenarı geçmesin
        facingLeft = true;
        moving = true;
    }

    public void moveRight(int panelWidth) {
        x += speed;
        if (x + width > panelWidth) {
            x = panelWidth - width; // sağ kenarı geçmesin
            
        }
        facingLeft = false;
        moving = true;
        
    }
    
    
    
   
    
    public void setMoving(boolean m) {
        this.moving = m;
    }

    public void draw(Graphics g) {
    	BufferedImage currentImage;
        if (moving) {
            currentImage = facingLeft ? imgLeft : imgRight;
        } else {
            currentImage = imgStop;
        }

        g.drawImage(currentImage, x, y, width, height, null);
    }

   
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
}
