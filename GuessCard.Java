import javax.swing.swing.JOptionPane;

public class GuessCard extends Card {
    public class GuessCard(String name, String description) {
        super(name, description);
    }

    @Override
    public void performEffect() {
        JOptionPane.showMessageDialog(null, "You have received a Guess Card!\n" + 
        "You may make one suggestion immediately.", "Guess Card", JOptionPane.INFORMATION_MESSAGE);
    }
}