/*
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work.

Jordan Mantel, Darsh Singh, Iremide Omoniyi, Yusuke Ho
12/7/2026
*/
import java.awt.*;
// AI was used to design this class and the draw method was created using AI and the rest is human written code but debugged using AI

public class WeaponPiece extends GamePiece {
    private String currentRoom;

    public WeaponPiece(String name, int row, int col, String currentRoom) {
        super(name, row, col);
        this.currentRoom = currentRoom;
    }

    @Override
    public void move(int newRow, int newCol) {
        this.row = newRow;
        this.col = newCol;
    }

    public void moveToRoom(String roomName, int newRow, int newCol) {
        this.currentRoom = roomName;
        move(newRow, newCol);
    }

   public void quickMoveToRoom(String roomName) {
    switch (roomName.toLowerCase()) {
        case "study"         -> moveToRoom("Study", 1, 1);
        case "hall"          -> moveToRoom("Hall", 1, 11);
        case "lounge"        -> moveToRoom("Lounge", 1, 21);
        case "library"       -> moveToRoom("Library", 7, 1);
        case "billiard room" -> moveToRoom("Billiard Room", 15, 1);
        case "conservatory"  -> moveToRoom("Conservatory", 22, 1);
        case "ballroom"      -> moveToRoom("Ballroom", 18, 11);
        case "dining room"   -> moveToRoom("Dining Room", 10, 21);
        case "kitchen"       -> moveToRoom("Kitchen", 22, 21);
    }
}

    public String getCurrentRoom() {
        return currentRoom;
    }

    @Override
    public void draw(Graphics2D g2, int tileSize) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int x = col * tileSize;
        int y = row * tileSize;

        // Metallic silver token badge so it stands out against cream room floors
        g2.setColor(new Color(70, 75, 85));
        g2.fillRoundRect(x + 3, y + 3, tileSize - 6, tileSize - 6, 8, 8);

        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawRoundRect(x + 3, y + 3, tileSize - 6, tileSize - 6, 8, 8);

        // Draw first 2 letters of the weapon name (e.g., "KN", "RO", "CA")
        g2.setFont(new Font("Arial", Font.BOLD, 10));
        String label = name.substring(0, Math.min(2, name.length())).toUpperCase();
        g2.drawString(label, x + 7, y + tileSize - 9);

        g2.setStroke(new BasicStroke(1f));
    }
}