/*
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group's, and only our group's, work.

Jordan Mantel, Darsh Singh, Iremide Omoniyi, Yusuke Ho
12/7/2026
*/
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

// AI-Assisted (Gemini): File I/O user profile persistence (users.txt) using File, Scanner, and PrintWriter
public class Save {
    private static final String USERS_FILE = "users.txt";

    // Inner helper class holding one line from users.txt: userID,displayName,points,sessions
    public static class UserProfile {
        String userId;
        String displayName;
        int points;
        int sessions;

        public UserProfile(String userId, String displayName, int points, int sessions) {
            this.userId = userId;
            this.displayName = displayName;
            this.points = points;
            this.sessions = sessions;
        }
    }

    private static final Map<String, UserProfile> allUsers = new LinkedHashMap<>();

    // Loads existing users.txt into memory at startup
    public static void loadAllUsers() {
        allUsers.clear();
        File file = new File(USERS_FILE);
        if (!file.exists()) {
            return;
        }

        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String id = parts[0].trim();
                    String name = parts[1].trim();
                    int points = Integer.parseInt(parts[2].trim());
                    int sessions = Integer.parseInt(parts[3].trim());
                    allUsers.put(id, new UserProfile(id, name, points, sessions));
                }
            }
        } catch (Exception e) {
            System.out.println("Warning: Could not read " + USERS_FILE + " (" + e.getMessage() + ")");
        }
    }

    // Prompts a player for their user ID, loads existing data or creates a new profile, and links it to Player
    public static void loginPlayer(Player player) {
        System.out.print("Enter your user ID for " + player.getName() + ": ");
        String userId = Main.sc.nextLine().trim();
        while (userId.isEmpty() || userId.contains(",")) {
            System.out.print("Invalid ID (cannot be empty or contain commas). Enter your user ID: ");
            userId = Main.sc.nextLine().trim();
        }

        UserProfile profile = allUsers.get(userId);
        if (profile != null) {
            profile.sessions += 1;
            System.out.println("Welcome back, " + profile.displayName + "! Points: " + profile.points + " | Sessions: " + profile.sessions);
        } else {
            System.out.print("No saved data for " + userId + ". Enter your name: ");
            String displayName = Main.sc.nextLine().trim();
            while (displayName.isEmpty() || displayName.contains(",")) {
                System.out.print("Invalid name. Enter your name: ");
                displayName = Main.sc.nextLine().trim();
            }
            profile = new UserProfile(userId, displayName, 0, 1);
            allUsers.put(userId, profile);
            System.out.println("Welcome, " + displayName + "! Starting a new profile.");
        }

        player.setUserProfile(profile.userId, profile.displayName, profile.points, profile.sessions);
    }

    // Syncs any updated points/sessions from a Player back into allUsers
    public static void syncPlayer(Player p) {
        if (p == null || p.getUserId() == null) return;
        UserProfile profile = allUsers.get(p.getUserId());
        if (profile != null) {
            profile.points = p.getPoints();
            profile.sessions = p.getSessions();
        }
    }

    // Writes every user's data back to users.txt
    public static void saveAllUsers() {
        if (Main.getPlayers() != null) {
            for (Player p : Main.getPlayers()) {
                syncPlayer(p);
            }
        }
        for (Player p : GameManager.ALL_PLAYERS) {
            syncPlayer(p);
        }

        try (PrintWriter out = new PrintWriter(USERS_FILE)) {
            for (UserProfile u : allUsers.values()) {
                out.println(u.userId + "," + u.displayName + "," + u.points + "," + u.sessions);
            }
            System.out.println("All user profiles saved to " + USERS_FILE + ".");
        } catch (FileNotFoundException e) {
            System.out.println("Error saving to " + USERS_FILE + ": " + e.getMessage());
        }
    }

    // Prints leaderboard / saved user stats from users.txt
    public static void printUserLeaderboard() {
        System.out.println("\n--- SAVED DETECTIVE PROFILES (" + USERS_FILE + ") ---");
        if (allUsers.isEmpty()) {
            System.out.println("No saved user profiles yet.");
            return;
        }
        for (UserProfile u : allUsers.values()) {
            System.out.println(u.userId + " (" + u.displayName + ") - Points: " + u.points + " | Sessions: " + u.sessions);
        }
        System.out.println();
    }
}