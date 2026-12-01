import java.awt.Graphics2D;
public class WeaponPiece extends GamePiece {
    public WeaponPiece(String name, int row, int col) {
        super(name, row, col);
    }

    @Override
    public void move(int newRow, int newCol) {
        this.row = newRow;
        this.col = newCol;
    }

    @Override
    public void draw(Graphics2D g2, int tileSize) {
        // Draw the weapon piece as a simple rectangle for now
        g2.fillRect(col * tileSize, row * tileSize, tileSize, tileSize);
    }
    
}
