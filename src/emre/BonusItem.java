package emre;

import java.awt.*;
import java.awt.image.BufferedImage;

public class BonusItem {
    private int x, y;
    private BufferedImage image;
    private boolean collected = false;
    private int speedY = 2; // düşme hızı
    private long spawnTime;  // bonusun oluşturulduğu zaman
    private String type; // watermelon, ananas, cake
    private int groundLevel;  // oyuncu seviyesi


    public BonusItem(int x, int y, BufferedImage image,String type, int groundLevel) {
        this.x = x;
        this.y = y;
        this.image = image;
        this.type = type;
        this.collected = false;
        this.spawnTime = System.currentTimeMillis(); // oluşturulma zamanı
        this.groundLevel = groundLevel;
    }
    
    public long getSpawnTime() {
        return spawnTime;
    }
    public String getType() {
        return type;
    }

    public void draw(Graphics g) {
        if (!collected) {
        	g.drawImage(image, x, y, 32, 32, null);
        }
    }
    public void update() {
        if (!collected) {
            y += 2; // Düşme hızı
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, 32, 32); // image.getWidth() → 32
    }

    public void collect() {
        collected = true;
    }
    public void fall() {
        if (!collected && y < groundLevel) {
            y += speedY;
            if (y > groundLevel) {
                y = groundLevel; // Yere ulaştıysa sabitle
            }
        }
    }

    public boolean isCollected() {
        return collected;
    }

    public int getX() { return x; }
    public int getY() { return y; }
}
