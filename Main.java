import java.util.Scanner;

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
        frame.add(new ClueBoard());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
