import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;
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

    public static void main(String[] args) {
        GameManager.greetingAndSetupPlayers();
        JFrame frame = new JFrame("Clue Board Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ArrayList<Player> players = new ArrayList<>(Arrays.asList(
            PremadePlayers.MISS_SCARLETT,
            PremadePlayers.COLONEL_MUSTARD,
            PremadePlayers.MRS_WHITE,
            PremadePlayers.REVEREND_GREEN,
            PremadePlayers.MRS_PEACOCK,
            PremadePlayers.PROFESSOR_PLUM
        ));

    // 2. WeaponPiece ArrayList (placed in 6 distinct rooms, avoiding doors and room labels)
        ArrayList<WeaponPiece> weapons = new ArrayList<>(Arrays.asList(
            new WeaponPiece("Candlestick", 1, 1, "Study"),
            new WeaponPiece("Knife", 1, 21, "Lounge"),
            new WeaponPiece("Lead Pipe", 7, 1, "Library"),
            new WeaponPiece("Revolver", 15, 1, "Billiard Room"),
            new WeaponPiece("Rope", 10, 21, "Dining Room"),
            new WeaponPiece("Wrench", 22, 21, "Kitchen")
        ));
        frame.add(new ClueBoard(players, weapons));
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
