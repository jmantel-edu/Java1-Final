/*
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work.

Jordan Mantel, Darsh Singh, Iremide Omoniyi, Yusuke Ho
12/7/2026
*/
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * Java 1 Final Project
 * By:
 *  Jordan Mantel
 *  Darsh Singh
 *  Iremide Omoniyi
 *  Yusuke Ho
 * 
 */
public class Main {

    public static Scanner sc = new Scanner(System.in); // Use this scanner to collect input at all times!

    /**
     * Forces the scanner to consume any remaining input to prevent errors with input
     */
    public static void consumeInput() {
        while (sc.hasNext()) {
            sc.next();
        }
    }

    private static ArrayList<Player> players;
    private static ClueBoard boardPanel;

    private static ArrayList<WeaponPiece> weapons = new ArrayList<>(Arrays.asList(
        new WeaponPiece("Candlestick", 1, 1, "Study"),
        new WeaponPiece("Knife", 1, 21, "Lounge"),
        new WeaponPiece("Lead Pipe", 7, 1, "Library"),
        new WeaponPiece("Revolver", 15, 1, "Billiard Room"),
        new WeaponPiece("Rope", 10, 21, "Dining Room"),
        new WeaponPiece("Wrench", 22, 21, "Kitchen")
    ));

    public static ArrayList<Player> getPlayers() {
        return players;
    }

    public static void setPlayers(ArrayList<Player> loadedPlayers) {
        players = loadedPlayers;
    }

    public static ArrayList<WeaponPiece> getWeapons() {
        return weapons;
    }

    public static ClueBoard getBoardPanel() {
        return boardPanel;
    }

    public static void main(String[] args) {
        Save.loadAllUsers();
        GameManager.greetingAndSetupPlayers();

        players = GameManager.playersAsList();
        Collections.shuffle(players); // Shuffle players for random starting order
        GameManager.setupDeckAndDeal(players);

        boardPanel = new ClueBoard(players, weapons);
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Clue Board Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(boardPanel);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });

        while (!GameManager.isGameOver()) {
            GameManager.gameLoop();
        }

        Save.saveAllUsers();
        sc.close();
        System.exit(0);
    }
}