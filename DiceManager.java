/*
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work.

Jordan Mantel, Darsh Singh, Iremide Omoniyi, Yusuke Ho
12/7/2026
*/
import java.util.Random;

public class DiceManager {

    private Random random = new Random();

    private int die1;
    private int die2;
    private int total;

    public int rollDice() {
        this.die1 = random.nextInt(6) + 1;
        this.die2 = random.nextInt(6) + 1;
        total = die1 + die2;
        return total;
    }

    public int getDie1() {
        return die1;
    }

    public int getDie2() {
        return die2;
    }

    public int getTotal() {
        return total;
    }

    public boolean shouldDrawClueCard() {
        return die1 == 1 || die2 == 1;
    }
}