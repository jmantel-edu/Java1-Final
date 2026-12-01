import java.awt.Graphics2D;
public abstract class GamePiece {
    protected String name;
    protected int row;
    protected int col;

    public GamePiece(String name, int row, int col) {
        this.name = name;
        this.row = row;
        this.col = col;
    }

    public abstract void move(int newRow, int newCol);
    public abstract void draw(Graphics2D g2, int tileSize);


    public String getName() {
        return name;
    }
    public int getRow() {
        return row;
    }
    public int getCol() {
        return col;

    }

    public void setRow(int row) {
        this.row = row;
    }
    public void setCol(int col) {
        this.col = col;
    }
    public void setName(String name) {
        this.name = name;
    }
}