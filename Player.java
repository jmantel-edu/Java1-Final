/*
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group's, and only our group's, work.

Jordan Mantel, Darsh Singh, Iremide Omoniyi, Yusuke Ho
12/7/2026
*/
import java.util.ArrayList;

public class Player {
    private PlayerPiece myPiece;
    private String name;
    private boolean canPlay = true;
    private boolean isTurn = false;
    private boolean isPlaying = false;
    private ArrayList<ClueCard> cards = new ArrayList<>();
    private ArrayList<String> seenCards = new ArrayList<>();

    // User profile tracking fields for users.txt
    private String userId;
    private String displayName;
    private int points;
    private int sessions;

    public Player(PlayerPiece myPiece, String name) {
        this.myPiece = myPiece;
        this.name = name;
        this.canPlay = true;
        this.isTurn = false;
    }

    public void setUserProfile(String userId, String displayName, int points, int sessions) {
        this.userId = userId;
        this.displayName = displayName;
        this.points = points;
        this.sessions = sessions;
    }

    public String getUserId() { return userId; }
    public String getDisplayName() { return displayName != null ? displayName : name; }
    public int getPoints() { return points; }
    public int getSessions() { return sessions; }

    public void addPoints(int amount) {
        this.points += amount;
        Save.syncPlayer(this);
    }

    public void getStatus() {
        String rm = getRoom();
        if (rm.equals("Corridors")) {
            System.out.println(name + " (" + getDisplayName() + ") is in the corridors.");
        } else {
            System.out.println(name + " (" + getDisplayName() + ") is in the " + rm + ".");
        }
    }

    public String getRoom() {
        if (getRow() >= 0 && getRow() <= 3 && getCol() >= 0 && getCol() <= 6) {
            return "Study";
        } else if (getRow() >= 0 && getRow() <= 6 && getCol() >= 9 && getCol() <= 14) {
            return "Hall";
        } else if (getRow() >= 0 && getRow() <= 5 && getCol() >= 17 && getCol() <= 23) {
            return "Lounge";
        } else if (getRow() >= 6 && getRow() <= 10 && getCol() >= 0 && getCol() <= 5) {
            return "Library";
        } else if (getRow() >= 12 && getRow() <= 16 && getCol() >= 0 && getCol() <= 5) {
            return "Billiard Room";
        } else if (getRow() >= 19 && getRow() <= 23 && getCol() >= 0 && getCol() <= 5) {
            return "Conservatory";
        } else if (getRow() >= 17 && getRow() <= 22 && getCol() >= 8 && getCol() <= 15) {
            return "Ballroom";
        } else if (getRow() >= 9 && getRow() <= 14 && getCol() >= 16 && getCol() <= 23) {
            return "Dining Room";
        } else if (getRow() >= 18 && getRow() <= 23 && getCol() >= 18 && getCol() <= 23) {
            return "Kitchen";
        } else {
            return "Corridors";
        }
    }

    public void printCards() {
        System.out.println(name.toUpperCase() + "'S CARDS:");
        for (ClueCard c : cards) {
            System.out.println(c.toString());
        }
    }

    public void recordSeenCard(String cardName) {
        if (cardName != null && !seenCards.contains(cardName)) {
            seenCards.add(cardName);
        }
    }

    public ArrayList<String> getSeenCards() {
        return seenCards;
    }

    public void printDetectiveNotes() {
        System.out.println("\n=== " + name.toUpperCase() + "'S DETECTIVE NOTEPAD ===");
        System.out.print("SUSPECTS: ");
        for (String s : GameManager.SUSPECTS) {
            System.out.print((seenCards.contains(s) ? "[X] " : "[ ] ") + s + "  ");
        }
        System.out.print("\nWEAPONS:  ");
        for (String w : GameManager.WEAPONS) {
            System.out.print((seenCards.contains(w) ? "[X] " : "[ ] ") + w + "  ");
        }
        System.out.print("\nROOMS:    ");
        for (String rm : GameManager.ROOMS) {
            System.out.print((seenCards.contains(rm) ? "[X] " : "[ ] ") + rm + "  ");
        }
        System.out.println("\n([X] = Ruled out via your hand or revealed evidence)");
    }

    public String getName() {
        return name;
    }

    public ArrayList<ClueCard> getCards() {
        return cards;
    }

    public ClueCard getCardAt(int index) throws IndexOutOfBoundsException {
        return cards.get(index);
    }

    public void giveCard(ClueCard c) {
        cards.add(c);
        if (!c.getCategory().equals("Action")) {
            recordSeenCard(c.getName());
        }
    }

    public PlayerPiece getPiece() {
        return this.myPiece;
    }

    public int[] getPositionRowCol() {
        return new int[]{this.myPiece.getRow(), this.myPiece.getCol()};
    }

    public int getRow() {
        return this.myPiece.getRow();
    }

    public int getCol() {
        return this.myPiece.getCol();
    }

    public void movePieceTo(int row, int col) {
        this.myPiece.move(row, col);
    }

    public boolean isTurn() {
        return isTurn;
    }

    public void setTurn(boolean status) {
        isTurn = status;
        myPiece.giveTurn(status);
    }

    public boolean equals(Player p) {
        return p != null && p.getName().equals(name);
    }

    public void setPlaying(boolean b) {
        this.isPlaying = b;
    }

    public boolean isPlaying() {
        return isPlaying;
    }
}