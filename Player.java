/*
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work.

Jordan Mantel, Darsh Singh, Iremide Omoniyi, Yusuke Ho
12/7/2026
*/
import java.util.ArrayList;

public class Player {
    private PlayerPiece myPiece;
    private String name;
    private boolean canPlay = true;
    private boolean isTurn = false;
    private boolean isPlaying = false; // For NPCs
    private ArrayList<ClueCard> cards = new ArrayList<>();

    public Player(PlayerPiece myPiece, String name) {
        this.myPiece = myPiece;
        this.name = name;
        this.canPlay = true;
        this.isTurn = false;
    }

    public void getStatus() {
        if (getRow() >= 0 && getRow() <= 3 && getCol() >= 0 && getCol() <= 6) {
            System.out.println(name + " is in the Study.");
        } else if (getRow() >= 0 && getRow() <= 6 && getCol() >= 9 && getCol() <= 14) {
            System.out.println(name + " is in the Hall.");
        } else if (getRow() >= 0 && getRow() <= 5 && getCol() >= 17 && getCol() <= 23) {
            System.out.println(name + " is in the Lounge.");
        } else if (getRow() >= 6 && getRow() <= 10 && getCol() >= 0 && getCol() <= 5) {
            System.out.println(name + " is in the Library.");
        } else if (getRow() >= 12 && getRow() <= 16 && getCol() >= 0 && getCol() <= 5) {
            System.out.println(name + " is in the Billiard Room.");
        } else if (getRow() >= 19 && getRow() <= 23 && getCol() >= 0 && getCol() <= 5) {
            System.out.println(name + " is in the Conservatory.");
        } else if (getRow() >= 17 && getRow() <= 22 && getCol() >= 8 && getCol() <= 15) {
            System.out.println(name + " is in the Ballroom.");
        } else if (getRow() >= 9 && getRow() <= 14 && getCol() >= 16 && getCol() <= 23) {
            System.out.println(name + " is in the Dining Room.");
        } else if (getRow() >= 18 && getRow() <= 23 && getCol() >= 18 && getCol() <= 23) {
            System.out.println(name + " is in the Kitchen.");
        } else {
            System.out.println(name + " is in the corridors.");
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

    public void implicate() {
        
    }

    public void accuse() {

    }

    public void printCards() {
        System.out.println(name.toUpperCase() + "'S CARDS:");
        for (ClueCard c : cards) {
            System.out.println(c.toString());
        }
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

    public void takeTurn() {
        if (!canPlay) {
            System.out.println(name + " cannot play!");
            return;
        }

        System.out.println("It's " + name + "'s turn.");
        
    }

    public boolean isTurn() {
        return isTurn;
    }

    public void setTurn(boolean status) {
        isTurn = status;
        myPiece.giveTurn(status);
    }

    public boolean equals(Player p) {
        return p.getName() == name;
    }

    public void setPlaying(boolean b) {
        this.isPlaying = b;
    }

    public boolean isPlaying() {
        return isPlaying;
    }
}