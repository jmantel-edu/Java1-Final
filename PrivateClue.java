// PrivateClue.java
import javax.swing.JOptionPane;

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
}