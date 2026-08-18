package emre;

import javax.swing.*; 

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.Clip;
import java.io.File;
import java.util.List;
import java.awt.Dimension;


public class GameFrame extends JFrame {

	private String currentUserName = null; // ✅ BURAYA
	
	public static Clip welcomeClip;
	private static boolean musicStarted = false;


    // Kullanıcıyı set/get etmek için metotlar
    public void setCurrentUserName(String name) {
        this.currentUserName = name;
    }

    public String getCurrentUserName() {
        return currentUserName;
    }
	 public GameFrame() {
	        setTitle("Pang Arcade Game");
	        setSize(800, 700); // pencere boyutu
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setLocationRelativeTo(null); // ortala
	        setResizable(false);

	        // Menü çubuğu ekle
	        setJMenuBar(createMenuBar());

	        add(new StartPanel());
	        // Şimdilik boş oyun paneli ekleyelim
	        //add(new GamePanel()); // ileride GamePanel olacak

	        setVisible(true);
	        if (!musicStarted) {
	            playWelcomeMusic();
	            musicStarted = true;
	        }
	    }
	 private void playWelcomeMusic() {
		    try {
		        AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new File("src/emre/sounds/welcome.wav"));
		        welcomeClip = AudioSystem.getClip();
		        welcomeClip.open(audioInputStream);
		        welcomeClip.loop(Clip.LOOP_CONTINUOUSLY); // Sonsuz döngü
		        welcomeClip.start();
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		}

	    // Menü çubuğu oluştur
	    private JMenuBar createMenuBar() {
	        JMenuBar menuBar = new JMenuBar();

	        // Game menüsü
	        JMenu gameMenu = new JMenu("Game");
	        
	        JMenuItem registerItem = new JMenuItem("Register");
	        registerItem.addActionListener(e -> {
	            new RegisterDialog(this).setVisible(true); // popup açılır
	        });
	        gameMenu.add(registerItem);
	        
	        JMenuItem loginItem = new JMenuItem("Login");
	        loginItem.addActionListener(e -> {
	            new LoginDialog(this).setVisible(true);
	        });
	        gameMenu.add(loginItem);
	        
	        
	        //gameMenu.add(new JMenuItem("New"));
	        JMenuItem newGameItem = new JMenuItem("New");
	        newGameItem.addActionListener(e -> {
	            if (getCurrentUserName() == null) {
	                JOptionPane.showMessageDialog(this, "Please log in first.");
	                new LoginDialog(this).setVisible(true);

	                if (getCurrentUserName() == null) {
	                    return; // hâlâ giriş yoksa oyun başlatılmaz
	                }
	            }

	            GamePanel gamePanel = new GamePanel("Novice", "bg1");
	            // Giriş varsa oyunu başlat
	            getContentPane().removeAll();
	            add(gamePanel);
	            //add(new GamePanel());
	            revalidate();
	            repaint();
	            gamePanel.requestFocusInWindow();
	            
	            
	        });
	        gameMenu.add(newGameItem);
	        
	        //gameMenu.add(new JMenuItem("Quit"));
	        JMenuItem quitItem = new JMenuItem("Quit");
	        quitItem.addActionListener(e -> System.exit(0));
	        gameMenu.add(quitItem);

	        // Options menüsü
	        JMenu optionsMenu = new JMenu("Options");
	        JMenuItem historyItem = new JMenuItem("History");
	        historyItem.addActionListener(e -> {
	            showScoreHistory();
	        });
	        optionsMenu.add(historyItem);
	        
	        optionsMenu.add(new JMenuItem("High Score"));
	   
	        JMenuItem noviceItem = new JMenuItem("Novice");
	        noviceItem.addActionListener(e -> {
	            JOptionPane.showMessageDialog(this, "Difficulty: Set to Novice.");
	            GamePanel panel = new GamePanel("Novice","bg1");
	            //panel.difficulty = "Novice";
	            getContentPane().removeAll();
	            add(panel);
	            revalidate();
	            repaint();
	        });
	        
	        JMenuItem intermediateItem = new JMenuItem("Intermediate");
	        intermediateItem.addActionListener(e -> {
	            JOptionPane.showMessageDialog(this, "Difficulty: Set to Intermediate..");
	            GamePanel panel = new GamePanel("Intermediate","bg2");
	            //panel.difficulty = "Intermediate";
	            getContentPane().removeAll();
	            add(panel);
	            revalidate();
	            repaint();
	        });
	        
	        JMenuItem advancedItem = new JMenuItem("Advanced");
	        advancedItem.addActionListener(e -> {
	            JOptionPane.showMessageDialog(this, "Difficulty: Set to Advanced.");
	            GamePanel panel = new GamePanel("Advanced", "bg3");
	            //panel.difficulty = "Advanced";
	            getContentPane().removeAll();
	            add(panel);
	            revalidate();
	            repaint();
	        });
	        optionsMenu.add(noviceItem);
	        optionsMenu.add(intermediateItem);
	        optionsMenu.add(advancedItem);
	        
	       

	        // Help menüsü
	        JMenu helpMenu = new JMenu("Help");
	        helpMenu.add(new JMenuItem("About"));

	        // Menülere ekle
	        menuBar.add(gameMenu);
	        menuBar.add(optionsMenu);
	        menuBar.add(helpMenu);

	        return menuBar;
	        
	        
	    }
	    public void showLoginScreen() {
	        new LoginDialog(this).setVisible(true); 
	    }
	    
	    
	    
	    private void showScoreHistory() {
	        try {
	            java.io.File file = new java.io.File("score_history.txt");
	            if (!file.exists()) {
	                JOptionPane.showMessageDialog(this, "There are no score records yet.", "History", JOptionPane.INFORMATION_MESSAGE);
	                return;
	            }

	            List<HighScoreManager.ScoreEntry> topScores =
	                    HighScoreManager.getTopScores("score_history.txt", 10);

	            if (topScores.isEmpty()) {
	                JOptionPane.showMessageDialog(this, "There are no score records yet.", "History", JOptionPane.INFORMATION_MESSAGE);
	                return;
	            }

	            StringBuilder sb = new StringBuilder();
	            int rank = 1;
	            for (HighScoreManager.ScoreEntry entry : topScores) {
	                sb.append(rank).append(". ")
	                  .append(entry.score).append(" point | ")
	                  .append(entry.timestamp).append(" | ")
	                  .append(entry.user).append("\n");
	                rank++;
	            }

	            JTextArea textArea = new JTextArea(sb.toString());
	            textArea.setEditable(false);
	            JScrollPane scrollPane = new JScrollPane(textArea);
	            scrollPane.setPreferredSize(new Dimension(500, 300));

	            JOptionPane.showMessageDialog(this, scrollPane, "Top 10 Skor - Global", JOptionPane.INFORMATION_MESSAGE);

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    
	    
	    
}
