import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameManager {
    public static Random r = new Random();
    public static String asciiArt = "@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@\r\n" + //
                "@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@\r\n" + //
                "@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@......................\\@@@@@@@@@@@@@@@@@@@@@@@@@\r\n" + //
                "@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@.......@@/........@@@@............@@@@@/......\\./..............\\\\@@@@@@@@@@@@@@@@@@@@@@@@\r\n" + //
                "@@@@@@@@@@@@@@@@@@@@@@@@@@@...........\\.//......\\`@@//..........\\`@@@`/------`@`..............``@@@@@@@@@@@@@@@@@@@@@@@@\r\n" + //
                "@@@@@@@@@@@@@@@@@@@@@@@@@../..........\\\\``......``@@``----------``@@@``------`%`......./....../`@@@@@@@@@@@@@@@@@@@@@@@@\r\n" + //
                "@@@@@@@@@@@@@@@@@@@@@@@///............````......``@@``----------``@@@``------`#`.......`@@@@@@/@@@@@@@@@@@@@@@@@@@@@@@@@\r\n" + //
                "@@@@@@@@@@@@@@@@@@@@@@///..............```......``@@\\\\..\\-------``@@@``-------*`.......\\.....\\\\@@@@@@@@@@@@@@@@@@@@@@@@@\r\n" + //
                "@@@@@@@@@@@@@@@@@@@@@///.......//....\\./``......```@@@..\\`-------``@@``-------==.............``@@@@@@@@@@@@@@@@@@@@@@@@@\r\n" + //
                "@@@@@@@@@@@@@@@@@@@@@``.......///@@@@@..``.......``@@@@@``-------``@@``--------+`............//@@@@@@@@@@@@@@@@@@@@@@@@@\r\n" + //
                "@@@@@@@@@@@@@@@@@@@@@``.......``@@@@@@@@``.......``@@@@@``-------``@@``-------`#`......``@@@@@\\\\@@@@@@@@@@@@@@@@@@@@@@@@\r\n" + //
                "@@@@@@@@@@@@@@@@@@@@@`\\.......\\\\........@`.......\\\\......`-------\\\\..//-------/\\`.......\\......\\\\@@@@@@@@@@@@@@@@@@@@@@@\r\n" + //
                "@@@@@@@@@@@@@@@@@@@@@@\\\\.......\\.......\\```.............\\@\\-------\\...-------//``..............``@@@@@@@@@@@@@@@@@@@@@@@\r\n" + //
                "@@@@@@@@@@@@@@@@@@@@@@@\\\\\\.............````.............``\\\\\\--------------.//@``............../`@@@@@@@@@@@@@@@@@@@@@@@\r\n" + //
                "@@@@@@@@@@@@@@@@@@@@@@@@\\\\..\\..........````............./`@\\\\..............//@@`\\...............@@@@@@@@@@@@@@@@@@@@@@@@\r\n" + //
                "@@@@@@@@@@@@@@@@@@@@@@@@@...\\..........//\\\\..............@@@@..............@@@@@\\..........@@@@@@@@@@@@@@@@@@@@@@@@@@@@@\r\n" + //
                "@@@@@@@@@@@@@@@@@@@@@@@@@@@@\\.......................@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@\r\n" + //
                "@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@\r\n" + //
                "@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@";
    
    
    public static final String STORY = """
    The wealthy owner of Tudor Mansion, Dr. Boden "Boddy" Black Jr., has been found dead in his mansion.
    One of the perpetrators is in this very mansion... it could even be you.
    
    On your turn, you may first roll the dice and then move. You may also make an implication (in the room
    that you're in) or an accusation.

    To solve the mystery or Dr. Black's death, you must deduce the Room, Weapon, and Perpetrator. If you
    make a wrong accusation, you may not stay in the mansion any longer.
    """;
    
    public static final String[] SUSPECTS = new String[]{"Colonel Mustard", "Mrs. Peacock", "Mrs. White", "Miss Scarlett", "Reverend Green", "Professor Plum"};
    public static final String[] WEAPONS = new String[]{"Candlestick", "Knife", "Lead Pipe", "Revolver", "Rope", "Wrench"};
    public static final String[] ROOMS = new String[]{"Hall", "Study", "Lounge", "Library", "Billiard Room", "Conservatory", "Ballroom", "Dining Room", "Kitchen"};
    // TODO: Add list of cards
    
    public static String suspect = SUSPECTS[r.nextInt(SUSPECTS.length)];
    public static String weapon = WEAPONS[r.nextInt(WEAPONS.length)];
    public static String room = ROOMS[r.nextInt(ROOMS.length)];

    public static int turnCounter = 0;

    public static String command = "";
    public static void takeCommand() {
        command = Main.sc.next();
    }
    public static void takeCommandLine() {
        command = Main.sc.nextLine();
    }

    public static Player[] players = new Player[6]; 
    public static final Player[] ALL_PLAYERS = new Player[]{PremadePlayers.MISS_SCARLETT, PremadePlayers.COLONEL_MUSTARD, PremadePlayers.PROFESSOR_PLUM, PremadePlayers.MRS_PEACOCK, PremadePlayers.MRS_WHITE, PremadePlayers.REVEREND_GREEN};  
    public static void greetingAndSetupPlayers() {
        System.out.println("                      Welcome to CLUE");
        System.out.println(asciiArt);
        System.out.println("         The Classic Murder Mystery Deduction Game");

        System.out.println("What'll it be tonight?\r\n" +
                           "1. (Quick Start) Start a game with 6 players\r\n" +
                           "2. Start a game with 2~6 players\r\n" +
                           "3. View statistics" +
                           "9. Exit");

        while (!(command.equals("1") || command.equals("2") || command.equals("3"))) {
            takeCommandLine();
        }

        if (command.equals("1")) {
            System.out.println("The game will start with all players.");
            players = ALL_PLAYERS;
            for (Player p : players) {
                p.setPlaying(true);
            }

        } else if (command.equals("2")) {
            playerSelectLoop:
            while (!command.equals("9")) {
                players = ALL_PLAYERS;
                System.out.println("Who is participating in the investigation?\r\n" +
                                "1. Miss Scarlett\r\n" +
                                "2. Colonel Mustard\r\n" +
                                "3. Mrs. White\r\n" +
                                "4. Reverend Green\r\n" +
                                "5. Mrs. Peacock\r\n" +
                                "6. Professor Plum\r\n" +
                                "\n9. Done Selecting! (minimum 2 players)" 
                );
                takeCommand();
                switch (command) {
                    case "1" -> players[0].setPlaying(true);
                    case "2" -> players[1].setPlaying(true);
                    case "3" -> players[2].setPlaying(true);
                    case "4" -> players[3].setPlaying(true);
                    case "5" -> players[4].setPlaying(true);
                    case "6" -> players[5].setPlaying(true);
                    case "9" -> {if (amountOfPlayersPlaying() < 2) {System.out.println("You don't have enough players!");} else {System.out.println("Let's begin the investigation with " + amountOfPlayersPlaying() + " players!"); break playerSelectLoop;}}
                }

                switch (command) {
                    case "1" -> System.out.println(players[0] + " is on the case!");
                    case "2" -> System.out.println(players[1] + " is on the case!");
                    case "3" -> System.out.println(players[2] + " is on the case!");
                    case "4" -> System.out.println(players[3] + " is on the case!");
                    case "5" -> System.out.println(players[4] + " is on the case!");
                    case "6" -> System.out.println(players[5] + " is on the case!");
                    default -> System.out.println("Not a valid choice!");
                }
            }

            
        } else if (command.equals("3")) {
            System.exit(0);
        }


    }



    public static void gameLoop() {
        Player currentPlayer = Main.getPlayers().get(getCurrentPlayerIndex(turnCounter));
        System.out.println("----- TURN " + turnCounter + " -----"
                         + "It is now " + currentPlayer.getName() + "'s turn.");
        currentPlayer.getPiece().giveTurn(true);

        command = "4";

        // Player piece wait loop
        while (command.equals("4")) {
            System.out.println("Move your piece, then press enter in the command line");
            Main.consumeInput();
            takeCommandLine();   
        }
        
        if (currentPlayer.getPiece().getDiceManager().shouldDrawClueCard()) {
            System.out.println("You've drawn a clue card:");
            // TODO: Give a clue card from the list of clue cards
        }

        // Main Game Loop
        while (command != "0") {
            int playerIndex = getCurrentPlayerIndex(turnCounter);
            System.out.println("Select your next action."
                                + "0. Move on to the next turn"
                                + "1. Make an implication"
                                + "2. Make an accusation"
                                + "3. Use a Clue Card"
            );

            if (command.equals("0")) {
                break;
            } else if (command.equals("1")) {
                if (Main.getPlayers().get(playerIndex).getRoom().equals("Corridors")) {
                    
                }
            }
            }

        }

    public static void endGame() {

    }

    public static int getCurrentPlayerIndex(int turn) {
        int counter = 0;
        int i = 1;
        while (i <= turn) {
            Player p = Main.getPlayers().get(counter % 6);
            if (p.isPlaying()) {
                i++;
                counter++;
            } else {
                i++;
                continue;
            }
        }
        return counter % 6;
    }

    public static int returnEarliestAvailablePlayer() {
        int index = 0;
        for (Player p : players) {
            if (p == null) {
                return index;
            }
            index++;
        }
        return -1;
    }

    public static boolean playerExistsInPlayers(Player p) {
        for (Player c : players) {
            if (c == null) {
                continue;
            }
            if (c.equals(p)) {
                return true;
            }
        }
        return false;
    }

    public static int amountOfPlayersPlaying() {
        int amt = 0;
        for (Player p : players) {
            if (p.isPlaying()) {
                amt++;
            }
        }
        return amt;
    }

    public static ArrayList<Player> playersAsList() {
        ArrayList<Player> l = new ArrayList<>();
        for (Player p : players) {
            if (p == null) {
                continue;
            } else {
                l.add(p);
            }
        }

        return l;
    }
}
