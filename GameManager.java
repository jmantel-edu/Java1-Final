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
    The wealthy owner of Tudor Mansion, Boden "Boddy" Black Jr., has been found dead. 
    One of the victims is in this very mansion, wandering to find out who... even if it may have been themselves.
    
    On your turn, you may first roll the die and then move. You may also make an implication (in the room
    that you're in) or an accusation, but be warned, as you may only accuse once, and failure means elimination!


    """;
    
    public static final String[] SUSPECTS = new String[]{"Colonel Mustard", "Mrs. Peacock", "Mrs. White", "Miss Scarlett", "Reverend Green", "Professor Plum"};
    public static final String[] WEAPONS = new String[]{"Candlestick", "Knife", "Lead Pipe", "Revolver", "Rope", "Wrench"};
    public static final String[] ROOMS = new String[]{"Hall", "Study", "Lounge", "Library", "Billiard Room", "Conservatory", "Ballroom", "Dining Room", "Kitchen"};
    
    public static String suspect = SUSPECTS[r.nextInt(SUSPECTS.length)];
    public static String weapon = WEAPONS[r.nextInt(WEAPONS.length)];
    public static String room = ROOMS[r.nextInt(ROOMS.length)];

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
                           "2. Start a game with 2~5 players\r\n" +
                           "3. Exit");

        while (!(command.equals("1") || command.equals("2") || command.equals("3"))) {
            takeCommandLine();
        }

        if (command.equals("1")) {
            System.out.println("The game will start with all players.");
            players = ALL_PLAYERS;
        } else if (command.equals("2")) {
            playerSelectLoop:
            while (!command.equals("9")) {
                Player tempPlayer;
                System.out.println("Select your players...\r\n" +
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
                    case "1" -> tempPlayer = PremadePlayers.MISS_SCARLETT;
                    case "2" -> tempPlayer = PremadePlayers.COLONEL_MUSTARD;
                    case "3" -> tempPlayer = PremadePlayers.MRS_WHITE;
                    case "4" -> tempPlayer = PremadePlayers.REVEREND_GREEN;
                    case "5" -> tempPlayer = PremadePlayers.MRS_PEACOCK;
                    case "6" -> tempPlayer = PremadePlayers.PROFESSOR_PLUM;
                    case "9" -> {if (returnEarliestAvailablePlayer() < 2 && returnEarliestAvailablePlayer() != -1) {System.out.println("You don't have enough players!"); continue;} else {break playerSelectLoop;}}                
                    default -> {System.out.println("Not a valid choice!"); continue;}
                }

                if (returnEarliestAvailablePlayer() == -1) {
                    System.out.println("You've reached the maximum amount of players! Enter '9' to start the game!");
                }

                if (playerExistsInPlayers(tempPlayer)) {
                    System.out.println("You've already chosen " + tempPlayer.getName() + ".");
                    continue;
                }



                players[returnEarliestAvailablePlayer()] = tempPlayer;
                System.out.println(tempPlayer.getName() + " is now on the case!");

            }
        } else if (command.equals("3")) {
            System.exit(0);
        }


    }

    public static int turnCounter = 0;

    public static void gameLoop() {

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
}
