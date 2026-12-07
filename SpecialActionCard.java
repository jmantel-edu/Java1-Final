import  
public class SpecialActionCard extends Card {
    private String specialEffect;

    public SpecialActionCard(String name, String effectDescription, String specialEffect) {
        super(name, effectDescription);
        this.specialEffect = specialEffect;
    }

    @Override
    public void performEffect() {
        // Implement the special effect logic here
        System.out.println("Performing special effect: " + specialEffect);
    }

    public String getSpecialEffect() {
        return specialEffect;
    }
    
}
