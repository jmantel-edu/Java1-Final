abstract class ClueCard {
    private String name;
    private String effectDescription;
    public abstract void performEffect();

    ClueCard(String name, String description) {
        this.name = name;
        this.effectDescription = description;
    }
    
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