// GuessCard.java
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