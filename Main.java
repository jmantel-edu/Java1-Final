import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import javax.swing.JFrame;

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

    public static ArrayList<Player> getPlayers() {
        return players;
    }

    private static ArrayList<WeaponPiece> weapons = new ArrayList<>(Arrays.asList(
            new WeaponPiece("Candlestick", 1, 1, "Study"),
            new WeaponPiece("Knife", 1, 21, "Lounge"),
            new WeaponPiece("Lead Pipe", 7, 1, "Library"),
            new WeaponPiece("Revolver", 15, 1, "Billiard Room"),
            new WeaponPiece("Rope", 10, 21, "Dining Room"),
            new WeaponPiece("Wrench", 22, 21, "Kitchen")
        ));

    public static ArrayList<WeaponPiece> getWeapons() {
        return weapons;
    }

    public static void main(String[] args) {
        GameManager.greetingAndSetupPlayers();
        JFrame frame = new JFrame("Clue Board Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        players = GameManager.playersAsList();
        Collections.shuffle(players); // Shuffle players for random starting order

    // 2. WeaponPiece ArrayList (placed in 6 distinct rooms, avoiding doors and room labels)
        
        frame.add(new ClueBoard(players, weapons));
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        while (true) {
            GameManager.gameLoop();
        }
    }
}
