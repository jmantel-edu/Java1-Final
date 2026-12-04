import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;

public class ClueBoard extends JPanel {

    private final int TILE_SIZE = 28;
    private final int ROWS = 25;
    private final int COLS = 24;
    private PlayerPiece testPlayer;
    private ArrayList<int[]> availableMoves = new ArrayList<>();
    private Map<String, String> primaryRoomDoorMap = new HashMap<>();
    private Map<String, String> secondaryRoomDoorMap = new HashMap<>();
    private Map<String, String> secretPassageMap = new HashMap<>();

    // 0 = Hallway
    // 1 = Room
    // 2 = Outer Border / Wall
    // 3 = Door
    // 4 = Center "Clue" Box
    // 5 = Start Square
    // 6 = Secret Passage

    private int[][] board = new int[ROWS][COLS];

    public ClueBoard() {
        setPreferredSize(new Dimension(
            COLS * TILE_SIZE,
            ROWS * TILE_SIZE
        ));

        createBoard();
        initRoomDoorMaps();

        // testPlayer = new PlayerPiece("Miss Scarlett", 0, 16, "#DC1E1E");
        updateAvailableMoves(6);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int clickedCol = e.getX() / TILE_SIZE;
                int clickedRow = e.getY() / TILE_SIZE;

                // Only move if the clicked square is in availableMoves
                for (int[] spot : availableMoves) {
                    if (spot[0] == clickedRow && spot[1] == clickedCol) {
                        testPlayer.move(clickedRow, clickedCol);
                        updateAvailableMoves(6); // Recalculate moves (handles doors & secret passages)
                        repaint();
                        break;
                    }
                }
            }
        });
    }

    private void initRoomDoorMaps() {
        // 1. STUDY: rows 0..3, cols 0..6 | Door: "4,6"
        mapRectToDoor(primaryRoomDoorMap, 0, 0, 4, 7, "4,6");

        // 2. HALL: rows 0..6, cols 9..14 | Door: "7,12"
        mapRectToDoor(primaryRoomDoorMap, 0, 9, 7, 6, "7,12");

        // 3. LOUNGE: rows 0..5, cols 17..23 | Door: "6,17"
        mapRectToDoor(primaryRoomDoorMap, 0, 17, 6, 7, "6,17");

        // 4. LIBRARY: rows 6..10, cols 0..5 + bay (7..9, 6) | Door: "8,7"
        mapRectToDoor(primaryRoomDoorMap, 6, 0, 5, 6, "8,7");
        mapRectToDoor(primaryRoomDoorMap, 7, 6, 3, 1, "8,7");

        // 5. BILLIARD ROOM: rows 12..16, cols 0..5 | Doors: "11,2" (primary), "15,6" (secondary)
        mapRectToDoor(primaryRoomDoorMap, 12, 0, 5, 6, "11,2");
        mapRectToDoor(secondaryRoomDoorMap, 12, 0, 5, 6, "15,6");

        // 6. CONSERVATORY: rows 19..23, cols 0..5 | Door: "18,5"
        mapRectToDoor(primaryRoomDoorMap, 19, 0, 5, 6, "18,5");

        // 7. BALLROOM: rows 17..22, cols 8..15 + alcove (23..24, 10..13) | Doors: "16,10" (primary), "16,13" (secondary)
        mapRectToDoor(primaryRoomDoorMap, 17, 8, 6, 8, "16,10");
        mapRectToDoor(primaryRoomDoorMap, 23, 10, 2, 4, "16,10");
        mapRectToDoor(secondaryRoomDoorMap, 17, 8, 6, 8, "16,13");
        mapRectToDoor(secondaryRoomDoorMap, 23, 10, 2, 4, "16,13");

        // 8. DINING ROOM: rows 9..14, cols 16..23 + notch (15, 19..23) | Door: "8,17"
        mapRectToDoor(primaryRoomDoorMap, 9, 16, 6, 8, "8,17");
        mapRectToDoor(primaryRoomDoorMap, 15, 19, 1, 5, "8,17");

        // 9. KITCHEN: rows 18..23, cols 18..23 | Door: "17,18"
        mapRectToDoor(primaryRoomDoorMap, 18, 18, 6, 6, "17,18");

        // --- SECRET PASSAGES (matching the 4 green corner tiles) ---
        // Study (rows 0..3, cols 0..6) -> Kitchen green corner "23,23"
        mapRectToDoor(secretPassageMap, 0, 0, 4, 7, "23,23");

        // Kitchen (rows 18..23, cols 18..23) -> Study green corner "0,0"
        mapRectToDoor(secretPassageMap, 18, 18, 6, 6, "0,0");

        // Lounge (rows 0..5, cols 17..23) -> Conservatory green corner "23,0"
        mapRectToDoor(secretPassageMap, 0, 17, 6, 7, "23,0");

        // Conservatory (rows 19..23, cols 0..5) -> Lounge green corner "0,23"
        mapRectToDoor(secretPassageMap, 19, 0, 5, 6, "0,23");
    }

    // Helper that populates every "row,col" key in a room block with its door/passage value
    private void mapRectToDoor(Map<String, String> map, int startRow, int startCol, int numRows, int numCols, String doorCoord) {
        for (int r = startRow; r < startRow + numRows; r++) {
            for (int c = startCol; c < startCol + numCols; c++) {
                map.put(r + "," + c, doorCoord);
            }
        }
    }

    private void createBoard() {
        // Start with hallways
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                board[r][c] = 0;
            }
        }

        // Outer burnt-orange border spaces
        fillRect(0, 0, 1, 9, 2);
        fillRect(0, 15, 1, 1, 2);
        fillRect(18, 0, 1, 1, 2);
        fillRect(4, 0, 1, 1, 2);
        fillRect(6, 0, 1, 1, 2);
        fillRect(11, 0, 2, 1, 2);
        fillRect(17, 0, 1, 1, 2);
        fillRect(19, 0, 5, 1, 2);
        fillRect(24, 0, 1, 9, 2);
        fillRect(24, 10, 1, 4, 2);
        fillRect(24, 15, 1, 9, 2);
        fillRect(6, 23, 1, 1, 2);
        fillRect(8, 23, 1, 1, 2);
        fillRect(16, 23, 2, 1, 2);
        fillRect(23, 23, 1, 1, 2);

        // Create nine classic rooms
        fillRect(0, 0, 4, 7, 1);     // Study
        fillRect(0, 9, 7, 6, 1);     // Hall
        fillRect(0, 17, 6, 7, 1);    // Lounge
        fillRect(6, 0, 5, 6, 1);     // Library
        fillRect(7, 6, 3, 1, 1);     // Library bay
        fillRect(12, 0, 5, 6, 1);    // Billiard Room
        fillRect(19, 0, 5, 6, 1);    // Conservatory
        fillRect(20, 5, 4, 1, 1);    // Conservatory corner
        fillRect(17, 8, 6, 8, 1);    // Ballroom
        fillRect(23, 10, 2, 4, 1);   // Ballroom alcove
        fillRect(18, 18, 6, 6, 1);   // Kitchen
        fillRect(9, 16, 6, 8, 1);    // Dining Room
        fillRect(15, 19, 1, 5, 1);   // Dining Room notch

        // Center "Clue" box
        fillRect(8, 9, 7, 5, 4);

        // Doors
        int[][] doors = {
            {4, 6},                                  // Study
            {7, 12},                                 // Hall
            {6, 17},                                 // Lounge
            {8, 7},                                  // Library
            {11, 2}, {15, 6},                        // Billiard Room
            {18, 5},                                 // Conservatory
            {16, 10}, {16, 13}, {18, 7}, {18, 16},   // Ballroom
            {17, 18},                                // Kitchen
            {8, 17}, {12, 15}                        // Dining Room
        };
        for (int[] d : doors) {
            board[d[0]][d[1]] = 3;
        }

        // Start squares
        int[][] starts = {
            {0, 16}, {7, 23}, {24, 14}, {24, 9}, {17, 0}, {5, 0}
           //red    //yellow  //white  //green   //blue   //purple
        };
        for (int[] s : starts) {
            board[s[0]][s[1]] = 5;
        }

        // Secret passages [row][col]
        board[0][0] = 6;    // Study Secret Passage
        board[23][0] = 6;   // Conservatory Secret Passage
        board[0][23] = 6;   // Lounge Secret Passage
        board[23][23] = 6;  // Kitchen Secret Passage
    }

    private void updateAvailableMoves(int diceRoll) {
        availableMoves.clear();
        int r = testPlayer.getRow();
        int c = testPlayer.getCol();

        // If player is inside a room (1) or on a secret passage (6), start BFS from its door(s)
        if (board[r][c] == 1 || board[r][c] == 6) {
            String key = r + "," + c;

            // 1. Normal door exits
            if (primaryRoomDoorMap.containsKey(key)) {
                String[] p1 = primaryRoomDoorMap.get(key).split(",");
                availableMoves.addAll(testPlayer.getAvailableMoves(diceRoll, board,
                    new int[]{Integer.parseInt(p1[0]), Integer.parseInt(p1[1]), 1}));
            }
            if (secondaryRoomDoorMap.containsKey(key)) {
                String[] p2 = secondaryRoomDoorMap.get(key).split(",");
                availableMoves.addAll(testPlayer.getAvailableMoves(diceRoll, board,
                    new int[]{Integer.parseInt(p2[0]), Integer.parseInt(p2[1]), 1}));
            }

            // 2. Secret passage jump (adds the opposite corner's green passage tile)
            if (secretPassageMap.containsKey(key)) {
                String[] dest = secretPassageMap.get(key).split(",");
                int destRow = Integer.parseInt(dest[0]);
                int destCol = Integer.parseInt(dest[1]);
                availableMoves.add(new int[]{destRow, destCol, 0});
            }
        } else {
            availableMoves = testPlayer.getAvailableMoves(diceRoll, board);
        }
    }

    private void fillRect(int startRow, int startCol, int numRows, int numCols, int val) {
        for (int r = startRow; r < startRow + numRows && r < ROWS; r++) {
            for (int c = startCol; c < startCol + numCols && c < COLS; c++) {
                board[r][c] = val;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        Color hallway = new Color(252, 224, 52);
        Color wall = new Color(214, 114, 34);
        Color roomFloor = new Color(248, 241, 215);
        Color doorColor = new Color(235, 195, 95);
        Color passageColor = new Color(130, 190, 135);

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                int x = c * TILE_SIZE;
                int y = r * TILE_SIZE;
                int tile = board[r][c];

                if (tile == 0 || tile == 5) {
                    g2.setColor(hallway);
                } else if (tile == 1) {
                    g2.setColor(roomFloor);
                } else if (tile == 3) {
                    g2.setColor(doorColor);
                } else if (tile == 6) {
                    g2.setColor(passageColor);
                } else {
                    g2.setColor(wall);
                }

                g2.fillRect(x, y, TILE_SIZE, TILE_SIZE);

                // Grid lines only on walkable hallway/door/start tiles
                if (tile == 0 || tile == 3 || tile == 5) {
                    g2.setColor(new Color(180, 150, 30));
                    g2.drawRect(x, y, TILE_SIZE, TILE_SIZE);
                }

                if (tile == 3) {
                    g2.setColor(Color.BLACK);
                    g2.setFont(new Font("Arial", Font.BOLD, 7));
                    g2.drawString("DOOR", x + 3, y + 17);
                }
            }
        }

        // Thick black outlines around rooms
        g2.setStroke(new BasicStroke(3f));
        g2.setColor(Color.BLACK);
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                int x = c * TILE_SIZE;
                int y = r * TILE_SIZE;
                boolean isRoom = (board[r][c] == 1 || board[r][c] == 6);

                if (isRoom) {
                    // Top Outline
                    if (r == 0 || (board[r - 1][c] != 1 && board[r - 1][c] != 6 && board[r - 1][c] != 3)) // If the tile is in the first row or the tile above it is not a room or secret passage
                        g2.drawLine(x, y, x + TILE_SIZE, y); // Draw the top border of the room tile
                    // Bottom Outline
                    boolean isLibraryBottom = (r == 10 && c >= 0 && c <= 5) || (r == 9 && c == 6); // Had AI help 

                    if (isLibraryBottom || r == ROWS - 1 || (board[r + 1][c] != 1 && board[r + 1][c] != 6 && board[r + 1][c] != 3)) // If the tile is in the last row or the tile below it is not a room or secret passage
                        g2.drawLine(x, y + TILE_SIZE, x + TILE_SIZE, y + TILE_SIZE); // Draw the bottom border of the room tile
                    // Left Outline
                    if (c == 0 || (board[r][c - 1] != 1 && board[r][c - 1] != 6 && board[r][c - 1] != 3)) // If the tile is in the first column or the tile to its left is not a room or secret passage
                        g2.drawLine(x, y, x, y + TILE_SIZE); // Draw the left border of the room tile
                    // Right Outline
                    if (c == COLS - 1 || (board[r][c + 1] != 1 && board[r][c + 1] != 6 && board[r][c + 1] != 3)) // If the tile is in the last column or the tile to its right is not a room or secret passage
                        g2.drawLine(x + TILE_SIZE, y, x + TILE_SIZE, y + TILE_SIZE); // Draw the right border of the room tile
                }
            }
        }
        g2.setStroke(new BasicStroke(1f));

        // Center "Clue" box
        int clueX = 9 * TILE_SIZE;
        int clueY = 8 * TILE_SIZE;
        int clueW = 5 * TILE_SIZE;
        int clueH = 7 * TILE_SIZE;
        g2.setColor(Color.BLACK);
        g2.drawRect(clueX, clueY, clueW, clueH);

        g2.setFont(new Font("Serif", Font.BOLD, 34));
        g2.drawString("\"Clue\"", clueX + 22, clueY + 135);

        // Room labels
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 12));
        g2.drawString("STUDY", 2 * TILE_SIZE + 10, 2 * TILE_SIZE + 15);
        g2.drawString("HALL", 11 * TILE_SIZE + 5, 3 * TILE_SIZE + 20);
        g2.drawString("LOUNGE", 19 * TILE_SIZE + 5, 3 * TILE_SIZE + 15);
        g2.drawString("LIBRARY", 1 * TILE_SIZE + 15, 9 * TILE_SIZE);
        g2.drawString("BILLIARD ROOM", 8, 14 * TILE_SIZE + 15);
        g2.drawString("CONSERVATORY", 5, 22 * TILE_SIZE);
        g2.drawString("BALLROOM", 10 * TILE_SIZE + 12, 20 * TILE_SIZE + 15);
        g2.drawString("DINING ROOM", 17 * TILE_SIZE + 8, 12 * TILE_SIZE + 15);
        g2.drawString("KITCHEN", 19 * TILE_SIZE + 15, 21 * TILE_SIZE + 15);

        // Start labels
        g2.setFont(new Font("Arial", Font.BOLD, 7));
        g2.drawString("START", 16 * TILE_SIZE + 2, 14);
        g2.drawString("START", 23 * TILE_SIZE + 2, 7 * TILE_SIZE + 16);
        g2.drawString("START", 14 * TILE_SIZE + 2, 24 * TILE_SIZE + 16);
        g2.drawString("START", 9 * TILE_SIZE + 2, 24 * TILE_SIZE + 16);
        g2.drawString("START", 2, 17 * TILE_SIZE + 16);
        g2.drawString("START", 2, 5 * TILE_SIZE + 16);

        // Highlight available BFS spaces in translucent blue
        g2.setColor(new Color(0, 180, 255, 110));
        for (int[] spot : availableMoves) {
            g2.fillRect(spot[1] * TILE_SIZE, spot[0] * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        }

        // Draw Miss Scarlett
        if (testPlayer != null) {
            testPlayer.draw(g2, TILE_SIZE);
        }
    }
}