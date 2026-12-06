import java.awt.*;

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
        // TODO: Implement automatically moving weapon piece based on room name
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