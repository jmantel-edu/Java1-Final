import javax.swing.JOptionPane;

public class PrivateClue extends Card {

    private String clue;

    public PrivateClue(String name, String effectDescription, String clue) {
        super(name, description);
        this.clue = clue;
    }

    @Override
    public void performEffect() {
        JOptionPane.showMessageDialog(null, "Private Clue: " + clue, "Private Clue", JOptionPane.INFORMATION_MESSAGE);
    }

    public String getClue() {
        return clue;
    }
}

