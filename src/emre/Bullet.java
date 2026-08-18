package emre;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Bullet {

	private int x;
    private int bottomY;
    private int currentHeight;
    private final int maxHeight = 600;
    private final int speed = 15;
    private BufferedImage image;

    public Bullet(int x, int y, BufferedImage image) {
        this.x = x;
        this.bottomY = y;
        this.currentHeight = 0;
        this.image = image;
    }
    

    public void grow() {
        currentHeight += speed;
        if (currentHeight > maxHeight) {
            currentHeight = maxHeight;
        }
    }

    public void draw(Graphics g) {
    	 if (image != null) {
    	        int imageHeight = 32;
    	        int imageWidth = 16;
    	        int numberOfSegments = currentHeight / imageHeight;

    	        for (int i = 0; i <= numberOfSegments; i++) {
    	            int drawY = bottomY - (i + 1) * imageHeight;
    	            g.drawImage(image, x - imageWidth / 2, drawY, imageWidth, imageHeight, null);
    	        }
    	    } else {
    	        g.setColor(Color.BLUE);
    	        g.fillRect(x, bottomY - currentHeight, 4, currentHeight);
    	    }
    }

    public boolean reachedTop() {
        return currentHeight >= maxHeight;
    }
    
    public int getX() {
        return x;
    }
    
    public int getTopY() {
        return bottomY - currentHeight;
    }

    public int getBottomY() {
        return bottomY;
    }
	
}
