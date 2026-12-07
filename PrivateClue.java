/*
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group's, and only our group's, work.

Jordan Mantel, Darsh Singh, Iremide Omoniyi, Yusuke Ho
12/7/2026
*/
import javax.swing.JOptionPane;

// AI Agent: Gemini | How: Generated JOptionPane popup and ClueCard subclass structure | Why: Needed a private clue card subtype | Changes: Connected constructor to unified ClueCard category system and added setter
public class PrivateClue extends ClueCard {
    private String clue;

    public PrivateClue(String name, String effectDescription, String clue) {
        super(name, "Action", effectDescription);
        this.clue = clue;
    }

    @Override
    public void performEffect() {
        JOptionPane.showMessageDialog(null, "Private Clue: " + clue, getName(), JOptionPane.INFORMATION_MESSAGE);
    }

    public String getClue() {
        return clue;
    }

    public void setClue(String clue) {
        this.clue = clue;
    }
}