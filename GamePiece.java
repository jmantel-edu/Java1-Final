/*
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work.

Jordan Mantel, Darsh Singh, Iremide Omoniyi, Yusuke Ho
12/7/2026
*/
// AI was used to design this class 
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