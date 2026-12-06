import java.awt.*;
import java.util.ArrayList;

public class PlayerPiece extends GamePiece {
    private String color;
    ArrayList<int[]> path = new ArrayList<int[]>();
    ArrayList<int[]> visited = new ArrayList<int[]>();
    int[] start = new int[2];
    int[] end = new int[2];
    private boolean isTurn = false;
    private DiceManager Dice = new DiceManager();

    public PlayerPiece(String name, int row, int col, String color) {
        super(name, row, col);
        this.color = color;
    }

    @Override
    public void move(int newRow, int newCol) {
        this.row = newRow;
        this.col = newCol;
        this.isTurn = false;
    }

    public DiceManager getDiceManager() {
        return this.Dice;
    }

    // 1. Overloaded method when starting from a room's exit door: {doorRow, doorCol, 1}
    public ArrayList<int[]> getAvailableMoves(int diceRoll, int[][] board, int[] start1) {
        if (!isTurn) {
            return new ArrayList<int[]>(); // Returns an empty list if it's not my turn
        }
        this.path.clear();
        this.visited.clear();

        // Mark the player's current room tile as visited so BFS doesn't step back into the room they just left
        this.visited.add(new int[]{this.row, this.col, 0});

        this.visited.add(start1);
        this.path.add(0, start1);

        while (this.path.size() > 0) {
            int[] curr = this.path.get(this.path.size() - 1);
            int r = curr[0];
            int c = curr[1];
            int steps = curr[2];

            if (steps < diceRoll) {
                if (canMove(r, c, r - 1, c, board) && !this.checkVisited(r - 1, c)) {
                    this.path.add(0, new int[]{r - 1, c, steps + 1});
                    this.visited.add(0, new int[]{r - 1, c, steps + 1});
                }
                if (canMove(r, c, r + 1, c, board) && !this.checkVisited(r + 1, c)) {
                    this.path.add(0, new int[]{r + 1, c, steps + 1});
                    this.visited.add(0, new int[]{r + 1, c, steps + 1});
                }
                if (canMove(r, c, r, c - 1, board) && !this.checkVisited(r, c - 1)) {
                    this.path.add(0, new int[]{r, c - 1, steps + 1});
                    this.visited.add(0, new int[]{r, c - 1, steps + 1});
                }
                if (canMove(r, c, r, c + 1, board) && !this.checkVisited(r, c + 1)) {
                    this.path.add(0, new int[]{r, c + 1, steps + 1});
                    this.visited.add(0, new int[]{r, c + 1, steps + 1});
                }
            }

            this.path.remove(this.path.size() - 1);
        }

        // Filter: keep ONLY exact diceRoll tiles OR rooms entered along the way (excluding the starting room tile)
        ArrayList<int[]> maxMoves = new ArrayList<int[]>();
        for (int[] pos : this.visited) {
            int steps = pos[2];
            int tileType = board[pos[0]][pos[1]];

            if (steps > 0 && (steps == diceRoll || tileType == 1 || tileType == 6)) {
                maxMoves.add(pos);
            }
        }

        return maxMoves;
    }

    // 2. Standard BFS when starting in a hallway or on a START tile
    public ArrayList<int[]> getAvailableMoves(int diceRoll, int[][] board) {
        if (!isTurn) {
            return new ArrayList<int[]>(); // Returns an empty list if it's not my turn
        }

        this.path.clear();
        this.visited.clear();

        this.start = new int[]{this.row, this.col, 0}; // {row, col, steps}
        this.visited.add(this.start);
        this.path.add(0, this.start);
        diceRoll = Dice.rollDice();
        System.out.println("Dice 1: " + Dice.getDie1());
        System.out.println("Dice 2: " + Dice.getDie2());
        System.out.println("Total Movement: " + Dice.getTotal() + "\n");

        while (this.path.size() > 0) {
            int[] curr = this.path.get(this.path.size() - 1);
            int r = curr[0];
            int c = curr[1];
            int steps = curr[2];

            if (steps < diceRoll) {
                if (canMove(r, c, r - 1, c, board) && !this.checkVisited(r - 1, c)) {
                    this.path.add(0, new int[]{r - 1, c, steps + 1});
                    this.visited.add(0, new int[]{r - 1, c, steps + 1});
                }

                if (canMove(r, c, r + 1, c, board) && !this.checkVisited(r + 1, c)) {
                    this.path.add(0, new int[]{r + 1, c, steps + 1});
                    this.visited.add(0, new int[]{r + 1, c, steps + 1});
                }

                if (canMove(r, c, r, c - 1, board) && !this.checkVisited(r, c - 1)) {
                    this.path.add(0, new int[]{r, c - 1, steps + 1});
                    this.visited.add(0, new int[]{r, c - 1, steps + 1});
                }
                if (canMove(r, c, r, c + 1, board) && !this.checkVisited(r, c + 1)) {
                    this.path.add(0, new int[]{r, c + 1, steps + 1});
                    this.visited.add(0, new int[]{r, c + 1, steps + 1});
                }
            }

            this.path.remove(this.path.size() - 1);
        }

        ArrayList<int[]> maxMoves = new ArrayList<int[]>();
        for (int[] pos : this.visited) {
            int steps = pos[2];
            int tileType = board[pos[0]][pos[1]];

            if (steps > 0 && (steps == diceRoll || tileType == 1 || tileType == 6)) {
                maxMoves.add(pos);
            }
        }

        return maxMoves;
    }

    private boolean canMove(int fromR, int fromC, int toR, int toC, int[][] board) {
        if (!isTurn) {
            return false;
        }
        
        if (toR < 0 || toR >= board.length || toC < 0 || toC >= board[0].length) {
            return false;
        }

        int fromTile = board[fromR][fromC];
        int toTile = board[toR][toC];

        // Never expand further once inside a room (1 or 6)
        if (fromTile == 1 || fromTile == 6) {
            return false;
        }

        // Blocked walls (2) and center "Clue" box (4)
        if (toTile == 2 || toTile == 4) {
            return false;
        }

        // Can't cross between hallway (0 or 5) and room (1 or 6) unless using a Door (3)
        boolean fromHall = (fromTile == 0 || fromTile == 5);
        boolean toRoom = (toTile == 1 || toTile == 6);
        if (fromHall && toRoom) {
            return false;
        }

        return true;
    }

    public boolean checkVisited(int row, int col) {
        for (int[] pos : this.visited) {
            if (pos[0] == row && pos[1] == col) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void draw(Graphics2D g2, int tileSize) {
        Color color_in = Color.decode(this.color);
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int x = col * tileSize;
        int y = row * tileSize;

        // 1. Drop shadow at the base of the pawn
        g2.setColor(new Color(0, 0, 0, 75));
        g2.fillOval(x + 5, y + tileSize - 7, tileSize - 10, 5);

        // 2. Pawn tapered body
        int[] bodyX = {
            x + tileSize / 2,
            x + tileSize - 5,
            x + 5
        };
        int[] bodyY = {
            y + 8,
            y + tileSize - 4,
            y + tileSize - 4
        };

        g2.setColor(color_in);
        g2.fillPolygon(bodyX, bodyY, 3);
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(1.3f));
        g2.drawPolygon(bodyX, bodyY, 3);

        // 3. Pawn circular head
        int headSize = tileSize / 2 - 2;
        int headX = x + (tileSize - headSize) / 2;
        int headY = y + 3;

        g2.setColor(color_in);
        g2.fillOval(headX, headY, headSize, headSize);
        g2.setColor(Color.BLACK);
        g2.drawOval(headX, headY, headSize, headSize);

        // 4. Small white shine on the head for a 3D look
        g2.setColor(new Color(255, 255, 255, 160));
        g2.fillOval(headX + 3, headY + 2, 3, 3);

        g2.setStroke(new BasicStroke(1f));
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isTurn() {
        return isTurn;
    }

    public void giveTurn(Boolean s) {
        isTurn = s;
    }
}