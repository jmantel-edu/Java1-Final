abstract class Card {
    private String name;
    private String effectDescription;

    public Card(String name, String effectDescription) {
        this.name = name;
        this.effectDescription = effectDescription;
    }
    
    public abstract void performEffect();
    
    @Override
    public String toString(){
        return this.name.toUpperCase() + ": " + effectDescription;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return effectDescription;
    }
}