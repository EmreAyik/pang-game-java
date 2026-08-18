package emre;

import java.io.*;
import java.util.*;

public class HighScoreManager {

    public static class ScoreEntry {
        String user;
        int score;
        String timestamp;

        public ScoreEntry(String user, int score, String timestamp) {
            this.user = user;
            this.score = score;
            this.timestamp = timestamp;
        }

        @Override
        public String toString() {
            return score + " point | " + timestamp + " | " + user;
        }
    }

    public static List<ScoreEntry> getTopScores(String filePath, int limit) {
        List<ScoreEntry> allScores = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String user = parts[0];
                    int score = Integer.parseInt(parts[1]);
                    String timestamp = parts[2];
                    allScores.add(new ScoreEntry(user, score, timestamp));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Büyükten küçüğe sıralama
        allScores.sort((a, b) -> Integer.compare(b.score, a.score));

        // İlk 10 skoru al en büyük
        return allScores.subList(0, Math.min(limit, allScores.size()));
    }

}
