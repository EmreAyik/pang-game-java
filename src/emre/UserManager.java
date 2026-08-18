package emre;

import java.io.*;
import java.util.*;

public class UserManager {

	private static final String FILE_NAME = "users.txt";

    public void saveUser(User user) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(user.getFullName() + "," + user.getPassword() + "\n");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    public boolean userExists(String fullName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(fullName)) {
                    return true;
                }
            }
        } catch (IOException e) {
            
        }
        return false;
    }
    public boolean login(String fullName, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2 && parts[0].equals(fullName) && parts[1].equals(password)) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return false;
    }
}
