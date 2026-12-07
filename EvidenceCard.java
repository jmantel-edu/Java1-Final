/*
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group's, and only our group's, work.

Jordan Mantel, Darsh Singh, Iremide Omoniyi, Yusuke Ho
12/7/2026
*/
import javax.swing.JOptionPane;

// AI Agent: Gemini | How: Created 4th ClueCard subclass for standard evidence cards | Why: Satisfies 4-child-class rubric requirement and tracks whether evidence was shown | Changes: Customized performEffect to log card onto Detective Notepad
public class EvidenceCard extends ClueCard {
    private boolean revealed;

    public EvidenceCard(String name, String category, String effectDescription) {
        super(name, category, effectDescription);
        this.revealed = false;
    }

    public boolean isRevealed() {
        return revealed;
    }

    public void setRevealed(boolean revealed) {
        this.revealed = revealed;
    }

    @Override
    public void performEffect() {
        this.revealed = true;
        Player current = GameManager.getCurrentPlayer();
        current.recordSeenCard(getName());
        JOptionPane.showMessageDialog(null,
            "Evidence Card (" + getCategory() + "): " + getName() + "\nMarked off on your Detective Notepad.",
            "Evidence Inspected", JOptionPane.INFORMATION_MESSAGE);
    }
}