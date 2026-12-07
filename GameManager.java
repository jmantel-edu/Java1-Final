/*
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work.

Jordan Mantel, Darsh Singh, Iremide Omoniyi, Yusuke Ho
12/7/2026
*/
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class GameManager {
    public static Random r = new Random();
    public static String asciiArt = "@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@\r\n" +
                "@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@\r\n" +
                "@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@......................\\@@@@@@@@@@@@@@@@@@@@@@@@@\r\n" +
                "@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@.......@@/........@@@@............@@@@@/......\\./..............\\\\@@@@@@@@@@@@@@@@@@@@@@@@\r\n" +
                "@@@@@@@@@@@@@@@@@@@@@@@@@@@...........\\.//......\\`@@//..........\\`@@@`/------`@`..............``@@@@@@@@@@@@@@@@@@@@@@@@\r\n" +
                "@@@@@@@@@@@@@@@@@@@@@@@@@../..........\\\\``......``@@``----------``@@@``------`%`......./....../`@@@@@@@@@@@@@@@@@@@@@@@@\r\n" +
                "@@@@@@@@@@@@@@@@@@@@@@@///............````......``@@``----------``@@@``------`#`.......`@@@@@@/@@@@@@@@@@@@@@@@@@@@@@@@@\r\n" +
                "@@@@@@@@@@@@@@@@@@@@@@///..............```......``@@\\\\..\\-------``@@@``-------*`.......\\.....\\\\@@@@@@@@@@@@@@@@@@@@@@@@@\r\n" +
                "@@@@@@@@@@@@@@@@@@@@@///.......//....\\./``......```@@@..\\`-------``@@``-------==.............``@@@@@@@@@@@@@@@@@@@@@@@@@\r\n" +
                "@@@@@@@@@@@@@@@@@@@@@``.......///@@@@@..``.......``@@@@@``-------``@@``--------+`............//@@@@@@@@@@@@@@@@@@@@@@@@@\r\n" +
                "@@@@@@@@@@@@@@@@@@@@@``.......``@@@@@@@@``.......``@@@@@``-------``@@``-------`#`......``@@@@@\\\\@@@@@@@@@@@@@@@@@@@@@@@@\r\n" +
                "@@@@@@@@@@@@@@@@@@@@@`\\.......\\\\........@`.......\\\\......`-------\\\\..//-------/\\`.......\\......\\\\@@@@@@@@@@@@@@@@@@@@@@@\r\n" +
                "@@@@@@@@@@@@@@@@@@@@@@\\\\.......\\.......\\```.............\\@\\-------\\...-------//``..............``@@@@@@@@@@@@@@@@@@@@@@@\r\n" +
                "@@@@@@@@@@@@@@@@@@@@@@@\\\\\\.............````.............``\\\\\\--------------.//@``............../`@@@@@@@@@@@@@@@@@@@@@@@\r\n" +
                "@@@@@@@@@@@@@@@@@@@@@@@@\\\\..\\..........````............./`@\\\\..............//@@`\\...............@@@@@@@@@@@@@@@@@@@@@@@@\r\n" +
                "@@@@@@@@@@@@@@@@@@@@@@@@@...\\..........//\\\\..............@@@@..............@@@@@\\..........@@@@@@@@@@@@@@@@@@@@@@@@@@@@@\r\n" +
                "@@@@@@@@@@@@@@@@@@@@@@@@@@@@\\.......................@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@\r\n" +
                "@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@\r\n" +
                "@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@";

    public static final String STORY = """
    The wealthy owner of Tudor Mansion, Dr. Boden "Boddy" Black Jr., has been found dead in his mansion.
    One of the perpetrators is in this very mansion... it could even be you.
    
    On your turn, you may first roll the dice and then move. You may also make an implication (in the room
    that you're in) or an accusation.

    To solve the mystery of Dr. Black's death, you must deduce the Room, Weapon, and Perpetrator. If you
    make a wrong accusation, you may not stay in the mansion any longer.
    """;

    public static final String[] SUSPECTS = new String[]{"Colonel Mustard", "Mrs. Peacock", "Mrs. White", "Miss Scarlett", "Reverend Green", "Professor Plum"};
    public static final String[] WEAPONS = new String[]{"Candlestick", "Knife", "Lead Pipe", "Revolver", "Rope", "Wrench"};
    public static final String[] ROOMS = new String[]{"Hall", "Study", "Lounge", "Library", "Billiard Room", "Conservatory", "Ballroom", "Dining Room", "Kitchen"};

    public static String suspect = SUSPECTS[r.nextInt(SUSPECTS.length)];
    public static String weapon = WEAPONS[r.nextInt(WEAPONS.length)];
    public static String room = ROOMS[r.nextInt(ROOMS.length)];

    public static int turnCounter = 0;
    public static String command = "";

    private static ArrayList<ClueCard> actionDeck = new ArrayList<>();
    private static boolean gameOver = false;
    private static boolean extraTurn = false;
    private static int bonusSteps = 0;
    private static int currentPlayerIdx = 0;

    public static Player[] players = new Player[6];
    public static final Player[] ALL_PLAYERS = new Player[]{
        PremadePlayers.MISS_SCARLETT,
        PremadePlayers.COLONEL_MUSTARD,
        PremadePlayers.MRS_WHITE,
        PremadePlayers.REVEREND_GREEN,
        PremadePlayers.MRS_PEACOCK,
        PremadePlayers.PROFESSOR_PLUM
    };

    public static void takeCommand() {
        command = Main.sc.nextLine().trim();
    }

    public static void takeCommandLine() {
        command = Main.sc.nextLine().trim();
    }

    public static boolean isGameOver() {
        return gameOver;
    }

    public static void grantExtraTurn() {
        extraTurn = true;
    }

    public static void addBonusSteps(int steps) {
        bonusSteps += steps;
    }

    public static int getCurrentPlayerIdx() {
        return currentPlayerIdx;
    }

    public static void setCurrentPlayerIdx(int idx) {
        currentPlayerIdx = idx;
    }

    public static Player getCurrentPlayer() {
        return Main.getPlayers().get(currentPlayerIdx);
    }

    public static void greetingAndSetupPlayers() {
        System.out.println("                      Welcome to CLUE");
        System.out.println(asciiArt);
        System.out.println("         The Classic Murder Mystery Deduction Game\n");
        System.out.println(STORY);

        while (true) {
            System.out.println("What'll it be tonight?\r\n" +
                               "1. (Quick Start) Start a game with 6 players\r\n" +
                               "2. Start a game with 2~6 players\r\n" +
                               "3. View Saved User Statistics (users.txt)\r\n" +
                               "9. Exit");
            System.out.print("> ");
            takeCommandLine();

            if (command.equals("1")) {
                System.out.println("The game will start with all 6 players.");
                players = ALL_PLAYERS;
                for (Player p : players) {
                    p.setPlaying(true);
                    Save.loginPlayer(p);
                }
                break;

            } else if (command.equals("2")) {
                players = ALL_PLAYERS;
                for (Player p : players) {
                    p.setPlaying(false);
                }

                playerSelectLoop:
                while (true) {
                    System.out.println("\nWho is participating in the investigation? (" + amountOfPlayersPlaying() + " selected)\r\n" +
                                       "1. Miss Scarlett\r\n" +
                                       "2. Colonel Mustard\r\n" +
                                       "3. Mrs. White\r\n" +
                                       "4. Reverend Green\r\n" +
                                       "5. Mrs. Peacock\r\n" +
                                       "6. Professor Plum\r\n" +
                                       "\n9. Done Selecting! (minimum 2 players)");
                    System.out.print("> ");
                    takeCommandLine();

                    switch (command) {
                        case "1" -> { players[0].setPlaying(true); System.out.println(players[0].getName() + " is on the case!"); }
                        case "2" -> { players[1].setPlaying(true); System.out.println(players[1].getName() + " is on the case!"); }
                        case "3" -> { players[2].setPlaying(true); System.out.println(players[2].getName() + " is on the case!"); }
                        case "4" -> { players[3].setPlaying(true); System.out.println(players[3].getName() + " is on the case!"); }
                        case "5" -> { players[4].setPlaying(true); System.out.println(players[4].getName() + " is on the case!"); }
                        case "6" -> { players[5].setPlaying(true); System.out.println(players[5].getName() + " is on the case!"); }
                        case "9" -> {
                            if (amountOfPlayersPlaying() < 2) {
                                System.out.println("You don't have enough players! Select at least 2.");
                            } else {
                                System.out.println("Let's begin the investigation with " + amountOfPlayersPlaying() + " players!");
                                for (Player p : players) {
                                    if (p.isPlaying()) {
                                        Save.loginPlayer(p);
                                    }
                                }
                                break playerSelectLoop;
                            }
                        }
                        default -> System.out.println("Not a valid choice!");
                    }
                }
                break;

            } else if (command.equals("3")) {
                Save.printUserLeaderboard();

            } else if (command.equals("9")) {
                Save.saveAllUsers();
                System.exit(0);

            } else {
                System.out.println("Not a valid choice!");
            }
        }
    }

    // AI code
    public static void setupDeckAndDeal(ArrayList<Player> activePlayers) {
        ArrayList<ClueCard> suspectList = new ArrayList<>();
        for (String s : SUSPECTS) {
            suspectList.add(new ClueCard(s, "Suspect", "Suspect Evidence"));
        }

        ArrayList<ClueCard> weaponList = new ArrayList<>();
        for (String w : WEAPONS) {
            weaponList.add(new ClueCard(w, "Weapon", "Weapon Evidence"));
        }

        ArrayList<ClueCard> roomList = new ArrayList<>();
        for (String rm : ROOMS) {
            roomList.add(new ClueCard(rm, "Room", "Room Evidence"));
        }

        Collections.shuffle(suspectList);
        Collections.shuffle(weaponList);
        Collections.shuffle(roomList);

        // Lock in the confidential murder solution
        suspect = suspectList.remove(0).getName();
        weapon = weaponList.remove(0).getName();
        room = roomList.remove(0).getName();

        // Combine remaining 18 evidence cards and deal evenly
        ArrayList<ClueCard> dealPile = new ArrayList<>();
        dealPile.addAll(suspectList);
        dealPile.addAll(weaponList);
        dealPile.addAll(roomList);
        Collections.shuffle(dealPile);

        for (int i = 0; i < dealPile.size(); i++) {
            activePlayers.get(i % activePlayers.size()).giveCard(dealPile.get(i));
        }

        // Build the Special Action / Clue Card draw pile
        actionDeck.clear();
        actionDeck.add(new SpecialAction("All Reveal", "All players reveal 1 card publicly.", SpecialAction.EffectType.ALL_REVEAL));
        actionDeck.add(new SpecialAction("Pass & Peek", "Every player shows 1 card to the player on their left.", SpecialAction.EffectType.SHOW_LEFT));
        actionDeck.add(new SpecialAction("Envelope Peek", "Secretly view 1 card inside the murder envelope.", SpecialAction.EffectType.ENVELOPE_PEEK));
        actionDeck.add(new SpecialAction("Extra Turn", "Take another full turn immediately.", SpecialAction.EffectType.EXTRA_TURN));
        actionDeck.add(new SpecialAction("Secret Passage", "Teleport directly into any room.", SpecialAction.EffectType.TELEPORT_ROOM));
        actionDeck.add(new SpecialAction("Sprint (+6)", "Add +6 movement spaces to your roll.", SpecialAction.EffectType.PLUS_SIX));
        actionDeck.add(new SpecialAction("Direct Interrogation", "Name any card; whoever holds it must show you.", SpecialAction.EffectType.DIRECT_INTERROGATION));
        actionDeck.add(new GuessCard("Quick Hunch", "Make a suggestion right now from anywhere."));
        Collections.shuffle(actionDeck);
    }

    public static void gameLoop() {
        // AI code
        if (countActiveDetectives() == 0) {
            System.out.println("\nAll detectives have been eliminated! The culprit escaped (" + suspect + " with the " + weapon + " in the " + room + ").");
            endGame();
            return;
        }

        Player current = getCurrentPlayer();
        if (!current.isPlaying()) {
            advanceTurn();
            return;
        }
        // End AI code

        turnCounter++;
        current.setTurn(true);
        boolean hasMoved = false;
        boolean turnDone = false;

        System.out.println("\n================ TURN " + turnCounter + " ================");
        System.out.println("It is now " + current.getName() + "'s turn (" + current.getDisplayName() + " | Points: " + current.getPoints() + ").");
        current.getStatus();

        // Refactored by AI
        while (!turnDone && !gameOver) {
            System.out.println("\nSelect your action:\r\n" +
                               "1. Roll & Move\r\n" +
                               "2. View / Use Cards\r\n" +
                               "3. Make an implication (Suggestion)\r\n" +
                               "4. Make an accusation\r\n" +
                               "5. View Detective Notepad\r\n" +
                               "0. End turn\r\n" +
                               "9. Save & Exit Game");
            System.out.print("> ");
            takeCommandLine();

            try {
                switch (command) {
                    case "1" -> {
                        if (hasMoved) {
                            throw new InvalidClueActionException("You already moved this turn!");
                        }
                        DiceManager dm = current.getPiece().getDiceManager();
                        int roll = dm.rollDice() + bonusSteps;
                        bonusSteps = 0;
                        System.out.println("Rolled " + dm.getDie1() + " + " + dm.getDie2() + " = " + roll);

                        // Draw a Clue/Action card if a 1 was rolled
                        if (dm.shouldDrawClueCard() && !actionDeck.isEmpty()) {
                            ClueCard drawn = actionDeck.remove(0);
                            System.out.println("You rolled a 1 and drew a Clue Card: " + drawn.getName() + "!");
                            current.giveCard(drawn);
                        }

                        System.out.println("Click a highlighted blue square on the board to move...");
                        Main.getBoardPanel().startPlayerMove(current, roll);
                        while (Main.getBoardPanel().isWaitingForMove()) {
                            try {
                                Thread.sleep(50);
                            } catch (InterruptedException ignored) {}
                        }
                        hasMoved = true;
                        current.getStatus();
                    }

                    case "2" -> {
                        Collections.sort(current.getCards());
                        ArrayList<ClueCard> hand = current.getCards();
                        System.out.println("\n" + current.getName().toUpperCase() + "'S CARDS:");
                        for (int i = 0; i < hand.size(); i++) {
                            System.out.println("[" + i + "] " + hand.get(i).toString());
                        }
                        System.out.print("Enter card number to activate, or 'b' to go back: ");
                        String idxStr = Main.sc.nextLine().trim();
                        if (!idxStr.equalsIgnoreCase("b")) {
                            try {
                                int idx = Integer.parseInt(idxStr);
                                ClueCard chosen = current.getCardAt(idx);
                                chosen.performEffect();
                                if (chosen.getCategory().equals("Action")) {
                                    hand.remove(idx);
                                }
                            } catch (Exception e) {
                                System.out.println("Invalid card selection.");
                            }
                        }
                    }

                    case "3" -> handleSuggestion(current, false);

                    case "4" -> {
                        if (handleAccusation(current)) {
                            turnDone = true;
                        }
                    }

                    case "5" -> current.printDetectiveNotes();

                    case "0" -> turnDone = true;

                    case "9" -> {
                        turnDone = true;
                        endGame();
                    }

                    default -> System.out.println("Not a valid choice!");
                }
            } catch (InvalidClueActionException e) {
                System.out.println("Invalid Action: " + e.getMessage());
            }
        }

        current.setTurn(false);
        if (!extraTurn) {
            advanceTurn();
        } else {
            extraTurn = false;
        }
    }

    // AI code
    private static void advanceTurn() {
        ArrayList<Player> list = Main.getPlayers();
        currentPlayerIdx = (currentPlayerIdx + 1) % list.size();
    }

    // AI code
    private static String chooseFromMenu(String label, String[] options) {
        while (true) {
            System.out.println("\nChoose " + label + ":");
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ". " + options[i]);
            }
            System.out.print("> ");
            String input = Main.sc.nextLine().trim();
            try {
                int idx = Integer.parseInt(input) - 1;
                if (idx >= 0 && idx < options.length) {
                    return options[idx];
                }
            } catch (NumberFormatException ignored) {}
            System.out.println("Invalid number. Enter 1-" + options.length + ".");
        }
    }

    // AI code
    public static void handleSuggestion(Player current, boolean allowHallway) {
        String currentRoom = current.getRoom();
        if (!allowHallway && currentRoom.equals("Corridors")) {
            throw new InvalidClueActionException(current.getName() + " must be inside a room to make an implication!");
        }

        if (!allowHallway) {
            System.out.println("You're suggesting that the murder happened in the " + currentRoom + ".");
        }

        String sugSuspect = chooseFromMenu("Suspect", SUSPECTS);
        String sugWeapon = chooseFromMenu("Weapon", WEAPONS);
        String sugRoom = (allowHallway && currentRoom.equals("Corridors"))
            ? chooseFromMenu("Room", ROOMS)
            : currentRoom;

        System.out.println("\n" + current.getName() + " suggests: " + sugSuspect + " with the " + sugWeapon + " in the " + sugRoom + "!");
        current.addPoints(10); // Award +10 points for making a suggestion

        // Teleport suggested suspect & weapon into the room
        for (Player p : Main.getPlayers()) {
            if (p.getName().equalsIgnoreCase(sugSuspect)) {
                teleportPlayerToRoom(p, sugRoom);
            }
        }
        for (WeaponPiece w : Main.getWeapons()) {
            if (w.getName().equalsIgnoreCase(sugWeapon)) {
                w.quickMoveToRoom(sugRoom);
            }
        }
        Main.getBoardPanel().repaint();

        // Check clockwise for the first player who can disprove
        ArrayList<Player> list = Main.getPlayers();
        for (int offset = 1; offset < list.size(); offset++) {
            Player other = list.get((currentPlayerIdx + offset) % list.size());
            ArrayList<ClueCard> matches = new ArrayList<>();
            for (ClueCard c : other.getCards()) {
                if (c.getName().equalsIgnoreCase(sugSuspect)
                 || c.getName().equalsIgnoreCase(sugWeapon)
                 || c.getName().equalsIgnoreCase(sugRoom)) {
                    matches.add(c);
                }
            }

            if (!matches.isEmpty()) {
                ClueCard shown;
                if (matches.size() == 1) {
                    shown = matches.get(0);
                } else {
                    System.out.println("\n" + other.getName() + ", choose which card to show " + current.getName() + ":");
                    for (int i = 0; i < matches.size(); i++) {
                        System.out.println((i + 1) + ". " + matches.get(i).getName());
                    }
                    int pick = 0;
                    while (true) {
                        System.out.print("> ");
                        try {
                            pick = Integer.parseInt(Main.sc.nextLine().trim()) - 1;
                            if (pick >= 0 && pick < matches.size()) break;
                        } catch (NumberFormatException ignored) {}
                        System.out.println("Enter 1-" + matches.size() + ".");
                    }
                    shown = matches.get(pick);
                }

                System.out.println(other.getName() + " disproves your suggestion by showing: [" + shown.getName() + "]");
                current.recordSeenCard(shown.getName());
                return;
            }
        }
        System.out.println("No one could disprove your suggestion!");
    }

    // AI code, modified by Jordan M.
    private static boolean handleAccusation(Player current) {
        System.out.println("WARNING: You can only accuse once, and if you're wrong, you're out of the game. Are you sure you want to accuse? (Y/N)");
        System.out.print("> ");
        takeCommandLine();
        if (command.equalsIgnoreCase("y") || command.equalsIgnoreCase("yes")) {
            System.out.println("Answer these questions to accuse:");
        } else {
            System.out.println("Accusation cancelled.");
            return false;
        }

        String accSuspect = chooseFromMenu("It was (who?)", SUSPECTS);
        String accWeapon = chooseFromMenu("With the (what?)", WEAPONS);
        String accRoom = chooseFromMenu("In the (where?)", ROOMS);

        System.out.println("You believe it was " + accSuspect + " with the " + accWeapon + " in the " + accRoom + ", is that correct? (Y/N)");
        System.out.print("> ");
        takeCommandLine();
        if (!(command.equalsIgnoreCase("y") || command.equalsIgnoreCase("yes"))) {
            System.out.println("Accusation cancelled.");
            return false;
        }

        if (accSuspect.equalsIgnoreCase(suspect)
         && accWeapon.equalsIgnoreCase(weapon)
         && accRoom.equalsIgnoreCase(room)) {
            current.addPoints(100); // Award +100 points for solving the mystery
            System.out.println("\nCONGRATULATIONS " + current.getName().toUpperCase() + " (" + current.getDisplayName() + ")! You solved Dr. Black's murder! (+100 pts)");
            endGame();
        } else {
            System.out.println("Wrong accusation! " + current.getName() + " may not stay in the mansion any longer.");
            current.setPlaying(false);
        }
        return true;
    }

    public static void teleportPlayerToRoom(Player p, String roomName) {
        switch (roomName.toLowerCase()) {
            case "study"         -> p.movePieceTo(2, 2);
            case "hall"          -> p.movePieceTo(2, 11);
            case "lounge"        -> p.movePieceTo(2, 20);
            case "library"       -> p.movePieceTo(8, 2);
            case "billiard room" -> p.movePieceTo(14, 2);
            case "conservatory"  -> p.movePieceTo(21, 2);
            case "ballroom"      -> p.movePieceTo(19, 11);
            case "dining room"   -> p.movePieceTo(11, 20);
            case "kitchen"       -> p.movePieceTo(20, 20);
        }
    }

    public static void endGame() {
        gameOver = true;
    }

    public static int getCurrentPlayerIndex(int turn) {
        ArrayList<Player> list = Main.getPlayers();
        if (list == null || list.isEmpty()) return 0;
        return turn % list.size();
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
            if (c == null) continue;
            if (c.equals(p)) return true;
        }
        return false;
    }

    public static int amountOfPlayersPlaying() {
        int amt = 0;
        for (Player p : players) {
            if (p != null && p.isPlaying()) {
                amt++;
            }
        }
        return amt;
    }

    private static int countActiveDetectives() {
        int amt = 0;
        for (Player p : Main.getPlayers()) {
            if (p != null && p.isPlaying()) {
                amt++;
            }
        }
        return amt;
    }

    public static ArrayList<Player> playersAsList() {
        ArrayList<Player> l = new ArrayList<>();
        for (Player p : players) {
            if (p != null && p.isPlaying()) {
                l.add(p);
            }
        }
        return l;
    }
}