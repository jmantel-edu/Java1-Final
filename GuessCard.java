/*
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group's, and only our group's, work.

Jordan Mantel, Darsh Singh, Iremide Omoniyi, Yusuke Ho
12/7/2026
*/
import javax.swing.JOptionPane;

// AI Agent: Gemini | How: Refactored GuessCard to extend ClueCard and trigger GameManager.handleSuggestion | Why: Needed immediate hallway suggestion effect | Changes: Added used flag, getter, and setter
public class GuessCard extends ClueCard {
    private boolean used;

    public GuessCard(String name, String description) {
        super(name, "Action", description);
        this.used = false;
    }

    public boolean isUsed() {
        return used;
    }

    public void setUsed(boolean used) {
        this.used = used;
    }

    @Override
    public void performEffect() {
        this.used = true;
        JOptionPane.showMessageDialog(null,
            "Guess Card!\nYou may make one suggestion right now from your current space.",
            getName(), JOptionPane.INFORMATION_MESSAGE);
        GameManager.handleSuggestion(GameManager.getCurrentPlayer(), true);
    }
}
