import javax.swing.jOptionPane;

public class SpecialAction extends Card {
    private String actionDescription;

    public SpecialAction(String name, String description, String actionDescription) {
        super(name, description);
        this.actionDescription = actionDescription;
    }

    @Override
    public void performEffect() {
        JOptionPane.showMessageDialog(null, "Special Action!\n\n" + actionDescription, getName(), JOptionPane.INFORMATION_MESSAGE);
    }

    public String getActionDescription() {
        return actionDescription;
    }
}