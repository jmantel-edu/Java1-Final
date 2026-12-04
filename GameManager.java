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
                           "1. Start a game with 6 players\r\n" +
                           "2. Start a game with 2~5 players\r\n" +
                           "3. Exit");

        while (!command.equals("1") || !command.equals("2") || !command.equals("3")) {
            takeCommand();
        }

        if (command.equals("1")) {
            
        }
    }

    public static int turnCounter = 0;

    public static void gameLoop() {

    }
}
