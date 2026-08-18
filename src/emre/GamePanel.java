package emre;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.net.URL;
import javax.swing.JFrame;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;


public class GamePanel extends JPanel implements ActionListener, KeyListener{
	private int remainingTime = 90; // saniye cinsinden
    private Timer countdownTimer;
    
    private boolean isInvincible = false;
    private long invincibleStartTime;

    private int lives = 3; 
    private String lastBonus = "None";
    
	private Player player;
	private List<Bullet> bullets = new ArrayList<>();
	private Set<Integer> pressedKeys = new HashSet<>();
	private List<Ball> balls = new ArrayList<>();
	private int score = 0;
	private Timer timer;
	private boolean gameOver = false; //oyun bitti mi kontrol
	private boolean showFinalScore = true;// skoru göstermek için
	private boolean isPaused = false;
	public String difficulty = "Novice"; // Default başlangıç seviyesi
	private String backgroundName = "bg1";  
    private Image backgroundImage;         
    private BufferedImage watermelonImage;
    private BufferedImage ananasImage; 
    private BufferedImage cakeImage;
    private int groundLevel;
    private int poppedBallCountForBonus = 0;
    private BufferedImage arrowImage;
  
    
   // public static Clip welcomeClip;

    

    private List<BonusItem> bonusItems = new ArrayList<>();
    
    private void setupBalloons() {
        balls.clear(); // önceki balonları temizle

        int baseFloorY = player.getY(); // Oyuncunun üstü hizası
        int adjustment = 26; 

        if (difficulty.equals("Novice")) {
            int diameter = 50;
            int floorY = baseFloorY - diameter / 2 + adjustment;
            balls.add(new Ball(300, 470, diameter, -4, floorY, backgroundName));

        } else if (difficulty.equals("Intermediate")) {
            int diameter = 40;
            int floorY = baseFloorY - diameter / 2 + adjustment;
            balls.add(new Ball(200, 200, diameter, -4, floorY, backgroundName));
            balls.add(new Ball(500, 200, diameter, 4, floorY, backgroundName));

        } else if (difficulty.equals("Advanced")) {
            int diameter = 30;
            int floorY = baseFloorY - diameter / 2 + adjustment;
            balls.add(new Ball(150, 200, diameter, -5, floorY, backgroundName));
            balls.add(new Ball(400, 200, diameter, 5, floorY, backgroundName));
            balls.add(new Ball(600, 200, diameter, -5, floorY, backgroundName));
        }
    }

	
	
	
	public GamePanel(String difficulty, String backgroundName) {
	    this.difficulty = difficulty;
	    this.backgroundName = backgroundName;

	    setBackground(Color.WHITE); // arka plan
	    setFocusable(true); // klavye kontrolü için gerekli
	    addKeyListener(this);

	    player = new Player(300, 500); // oyuncu konumu
	    setupBalloons(); // balonları yerleştir
	    
	    groundLevel = player.getY();
	    
	    try {
	        watermelonImage = ImageIO.read(getClass().getResource("/emre/images/watermelon.png"));
	        ananasImage = ImageIO.read(getClass().getResource("/emre/images/ananas.png")); // ✅ bu satırı düzelttik
	        cakeImage = ImageIO.read(getClass().getResource("/emre/images/cake.png"));
	        arrowImage = ImageIO.read(getClass().getResource("/emre/images/arrow.png"));
	    } catch (IOException e) {
	        e.printStackTrace();
	    }

	    // Arka plan görselini yükle
	    try {
	        URL imgUrl = getClass().getResource("images/" + backgroundName + ".png");
	        System.out.println("imgUrl: " + imgUrl); // debug için

	        if (imgUrl == null) {
	            System.out.println("Arka plan bulunamadı: " + backgroundName);
	        } else {
	            backgroundImage = new ImageIcon(imgUrl).getImage();
	        }
	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }

	    // (her 16ms'de bir çalışır)
	    timer = new Timer(16, e -> {
	        updateGame();
	        repaint();
	    });
	    timer.start();
	    System.out.println("GamePanel constructor worked");

	    // Geri sayım timer'ı (her saniyede bir)
	    countdownTimer = new Timer(1000, this);
	    countdownTimer.start();
	    System.out.println("Timer has started");

	    // Game Over olduğunda skoru yanıp söndürmek için timer
	    Timer blinkTimer = new Timer(500, e -> {
	        if (gameOver) {
	            showFinalScore = !showFinalScore;
	            repaint();
	        }
	    });
	    blinkTimer.start();
	}

	
	 private void updateGame() {
		 player.setMoving(false);
		 if (isPaused) return;

		 boolean bonusDroppedThisCycle = false;
		 if (pressedKeys.contains(KeyEvent.VK_LEFT) || pressedKeys.contains(KeyEvent.VK_A)) {
		        player.moveLeft();
		    }
		    if (pressedKeys.contains(KeyEvent.VK_RIGHT) || pressedKeys.contains(KeyEvent.VK_D)) {
		        player.moveRight(getWidth());
		    }
		    
		    for (Ball ball : balls) {
		        ball.move(getWidth());
		    }
		    
	        List<Bullet> toRemove = new ArrayList<>();
	        for (Bullet b : bullets) {
	            b.grow();
	            if (b.reachedTop()) {
	                toRemove.add(b);
	            }
	        }
	        bullets.removeAll(toRemove);
	        
	        List<Ball> ballsToRemove = new ArrayList<>();
	        List<Bullet> bulletsToRemove = new ArrayList<>();
	        List<Ball> ballsToAdd = new ArrayList<>();
	        
	        for (Ball ball : balls) {
	            for (Bullet bullet : bullets) {
	                if (checkCollision(ball, bullet)) {
	                	score += 100;
	                	double chance = Math.random();
	                    int bonusX = ball.getX();
	                    int bonusY = ball.getY();
	                    poppedBallCountForBonus++;
	                    if (poppedBallCountForBonus == 2) {
	                        poppedBallCountForBonus = 0; // resetleme

	                        


	                 
	                    if (chance < 0.30) {
	                    	bonusItems.add(new BonusItem(bonusX, bonusY, watermelonImage, "watermelon", player.getY()));

	                    } else if (chance < 0.60) {
	                    	bonusItems.add(new BonusItem(bonusX, bonusY, ananasImage, "ananas", player.getY()));
	                    } else if (chance < 0.85) {
	                    	bonusItems.add(new BonusItem(bonusX, bonusY, cakeImage, "cake", player.getY()));
	                    }
	                  }
	                   
	                 
	                	bulletsToRemove.add(bullet);

	                    if (ball.getDiameter() > 25) {
	                        // Büyük balonsa ikiye böl
	                        int newDiameter = ball.getDiameter() / 2;
	                        int floorY = player.getY() + 6;

	                        Ball leftBall = new Ball(ball.getX(), ball.getY(), newDiameter, -4, floorY, backgroundName);
	                        Ball rightBall = new Ball(ball.getX() + newDiameter, ball.getY(), newDiameter, 4, floorY, backgroundName);

	                        leftBall.setInitialDy(-10);
	                        rightBall.setInitialDy(-10);

	                        ballsToRemove.add(ball);
	                        ballsToAdd.add(leftBall);  
	                        ballsToAdd.add(rightBall); 
	                    } else {
	                        // Küçük balonsa direkt yok olsun
	                        ballsToRemove.add(ball);
	                        
	                        
	                    }
	                }
	            }
	        }
	        
	        balls.removeAll(ballsToRemove);
	        bullets.removeAll(bulletsToRemove);
	        balls.addAll(ballsToAdd);
	        
	        if (balls.isEmpty()) {
	        	
	            gameOver = true;
	            timer.stop();
	            countdownTimer.stop();
	            showFinalScore = true;
	            saveScoreToFile();
	           
	            Timer delayTimer = new Timer(2500, e -> {
	                promptForNewGame();
	            });
	            delayTimer.setRepeats(false);
	            delayTimer.start();
	        }
	        
	        for (Ball ball : balls) {
	        	if (!isInvincible && checkCollisionWithPlayer(ball)) {
	        	    lives--;
	        	    isInvincible = true;
	        	    invincibleStartTime = System.currentTimeMillis();
	        	    System.out.println("Player crashed! Remaining lives: " + lives);
	        	    
	        	    if (lives <= 0) {
	        	    	
	                    gameOver = true;
	                    timer.stop();
	                    countdownTimer.stop();
	                    showFinalScore = true;
	                  
	                    saveScoreToFile(); 
	                    Timer delayTimer = new Timer(2500, e -> {
	                        promptForNewGame();
	                    });
	                    delayTimer.setRepeats(false);
	                    delayTimer.start();
	                }

	        	    break;
	        	}
	        }
	        
	        long currentTime = System.currentTimeMillis();
	        List<BonusItem> expiredBullets = new ArrayList<>();

	        for (BonusItem bonus : bonusItems) {
	            bonus.update(); 
	            if (!bonus.isCollected()) {
	            	if (checkBonusCollisionWithPlayer(bonus)) {
	            	    bonus.collect();
	            	    String type = bonus.getType();
	            	    switch (type) {
	            	        case "watermelon":
	            	            score += 200;
	            	            lastBonus = "Skor!";
	            	            break;
	            	        case "ananas":
	            	            remainingTime += 10;
	            	            lastBonus = "+10 seconds!";
	            	            break;
	            	        case "cake":
	            	            lives++;
	            	            lastBonus = "+1 Life!";
	            	            break;
	            	    }
	            	} else if (currentTime - bonus.getSpawnTime() > 5000) {
	                    bonus.collect(); 
	                    expiredBullets.add(bonus);
	                }
	            }
	        }
	        for (BonusItem bonus : bonusItems) {
	            bonus.fall();
	        }

	        bonusItems.removeAll(expiredBullets);

	        
	        
	        
	        if (isInvincible && System.currentTimeMillis() - invincibleStartTime > 1000) {
	            isInvincible = false;
	        }  
	        
	        List<BonusItem> collectedBonuses = new ArrayList<>();
	        for (BonusItem bonus : bonusItems) {
	            if (!bonus.isCollected()) {
	                Rectangle bonusRect = bonus.getBounds();
	                Rectangle playerRect = new Rectangle(player.getX(), player.getY(), player.getWidth(), player.getHeight());
	                if (bonusRect.intersects(playerRect)) {
	                    bonus.collect();
	                    collectedBonuses.add(bonus);
	                    score += 200;
	                    lastBonus = "Bonus!";
	                }
	            }
	        }
	        bonusItems.removeAll(collectedBonuses);
	        bonusDroppedThisCycle = false;
	        
	    }
	 
	 private boolean checkBonusCollisionWithPlayer(BonusItem bonus) {
		    Rectangle playerRect = new Rectangle(player.getX(), player.getY(), player.getWidth(), player.getHeight());
		    return bonus.getBounds().intersects(playerRect);
		}
	 
	 

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), null);
        }
        
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Time: " + remainingTime + "s", getWidth() - 150, 30);
        g.drawString("Lives: " + lives, 20, getHeight() - 20); // sol alt
        g.drawString("Bonus: " + lastBonus, getWidth() - 200, getHeight() - 20); // sağ alt

        
        
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Pang Game", 300, 300);
        
     // Oyuncuyu çizme 
        if (!gameOver) {
            player.draw(g);
        }
        
        
        for (Ball ball : balls) {
            ball.draw(g);
        }
        
        
        for (Bullet b : bullets) {
            //b.move();
            b.draw(g);
            
        }
        
        for (BonusItem bonus : bonusItems) {
            bonus.draw(g);
        }
        
        if (gameOver && showFinalScore) {
            String text = "Score: " + score;
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 36));
            FontMetrics fm = g.getFontMetrics();
            int textWidth = fm.stringWidth(text);
            int textHeight = fm.getAscent();
            int x = (getWidth() - textWidth) / 2;
            int y = (getHeight() + textHeight) / 2;
            g.drawString(text, x, y);
        }
        
        if (isPaused) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 36));
            String pausedText = "PAUSED";
            int textWidth = g.getFontMetrics().stringWidth(pausedText);
            int x = (getWidth() - textWidth) / 2;
            int y = 100;
            g.drawString(pausedText, x, y);
        }
        
        
        if (!balls.isEmpty()) {
            Ball testBall = balls.get(0);
            g.setColor(Color.RED); // balon kutusu
            g.drawRect(testBall.getX(), testBall.getY(), testBall.getDiameter(), testBall.getDiameter());

            g.setColor(Color.BLUE); // oyuncu kutusu
            g.drawRect(player.getX(), player.getY(), player.getWidth(), player.getHeight());
        }
        
        
    }
    
    
    private void togglePause() {
        isPaused = !isPaused;
        if (isPaused) {
            timer.stop();
            countdownTimer.stop();
        } else {
            timer.start();
            countdownTimer.start(); 
        }
        repaint(); 
    }

    
    @Override
    public void actionPerformed(ActionEvent e) {
    	System.out.println("Timer tick!");
        remainingTime--;
        if (remainingTime <= 0) {
            countdownTimer.stop();
            gameOver = true;
            showFinalScore = true;
            repaint();
        }
        repaint();
    }
    
    
    
    @Override
    public void keyPressed(KeyEvent e) {
    	
    	if (gameOver) return;
    	
    	pressedKeys.add(e.getKeyCode());

        
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            int bulletX = player.getX() + player.getWidth() / 2 - 2;
            int bulletY = player.getY();
            bullets.add(new Bullet(bulletX, bulletY, arrowImage));
        }
        if (e.getKeyCode() == KeyEvent.VK_P) {
        	togglePause();  
        }

       
    }
    

    @Override
    public void keyReleased(KeyEvent e) {
    	pressedKeys.remove(e.getKeyCode());
    }

    @Override
    public void keyTyped(KeyEvent e) {}
    
    private boolean checkCollision(Ball ball, Bullet bullet) {
        int ballX = ball.getX();
        int ballY = ball.getY();
        int r = ball.getDiameter();

        int bulletX = bullet.getX();
        int bulletTopY = bullet.getTopY();
        int bulletBottomY = bullet.getBottomY();

        
        boolean horizontally = bulletX >= ballX && bulletX <= (ballX + r);
        boolean vertically = bulletBottomY >= ballY && bulletTopY <= (ballY + r);

        return horizontally && vertically;
    }
    
    private boolean checkCollisionWithPlayer(Ball ball) {
        Rectangle ballRect = new Rectangle(ball.getX(), ball.getY(), ball.getDiameter(), ball.getDiameter());
        Rectangle playerRect = new Rectangle(player.getX(), player.getY(), player.getWidth(), player.getHeight());
        return ballRect.intersects(playerRect);
    }
    private void saveScoreToFile() {
        try {
            JFrame topFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
            if (topFrame instanceof GameFrame) {
                GameFrame gf = (GameFrame) topFrame;
                String userName = gf.getCurrentUserName();
                String timestamp = java.time.LocalDateTime.now().toString();
                String line = userName + "," + score + "," + timestamp;

                java.io.FileWriter writer = new java.io.FileWriter("score_history.txt", true);
                writer.write(line + "\n");
                writer.close();
                System.out.println("Score recorded: " + line);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    

    
    private void promptForNewGame() {
        int result = JOptionPane.showConfirmDialog(this, "Start a new game?", "Game Over", JOptionPane.YES_NO_OPTION);
        if (result == JOptionPane.YES_OPTION) {
           
            BackgroundSelectionDialog bgDialog = new BackgroundSelectionDialog(SwingUtilities.getWindowAncestor(this), selectedBackground -> {
                
                DifficultySelectionDialog diffDialog = new DifficultySelectionDialog(SwingUtilities.getWindowAncestor(this), selectedDifficulty -> {
                    GamePanel newGame = new GamePanel(selectedDifficulty, selectedBackground);
                    JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
                    frame.getContentPane().removeAll();
                    frame.add(newGame);
                    frame.revalidate();
                    frame.repaint();
                    newGame.requestFocusInWindow();
                });
                diffDialog.setVisible(true);
            });
            bgDialog.setVisible(true);
        }
    }

    
    

}

