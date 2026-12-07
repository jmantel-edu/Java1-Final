/*
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work.

Jordan Mantel, Darsh Singh, Iremide Omoniyi, Yusuke Ho
12/7/2026
*/
//AI was used to create this class
import javax.swing.JOptionPane;

public class GuessCard extends ClueCard {
    public GuessCard(String name, String description) {
        super(name, "Action", description);
    }

    @Override
    public void performEffect() {
        JOptionPane.showMessageDialog(null,
            "Guess Card!\nYou may make one suggestion right now from your current space.",
            getName(), JOptionPane.INFORMATION_MESSAGE);
        GameManager.handleSuggestion(GameManager.getCurrentPlayer(), true);
    }
}