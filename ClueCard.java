public class ClueCard implements Comparable<ClueCard> {
    private String name;
    private String category; // "Suspect", "Weapon", "Room", or "Action"
    private String effectDescription;

    public ClueCard(String name, String effectDescription) {
        this(name, "Standard", effectDescription);
    }

    public ClueCard(String name, String category, String effectDescription) {
        this.name = name;
        this.category = category;
        this.effectDescription = effectDescription;
    }

    public void performEffect() {
        System.out.println(this.name + ": " + this.effectDescription);
    }

    @Override
    public int compareTo(ClueCard other) {
        int catCompare = this.category.compareToIgnoreCase(other.category);
        if (catCompare != 0) return catCompare;
        return this.name.compareToIgnoreCase(other.name);
    }

    @Override
    public String toString() {
        return "[" + category.toUpperCase() + "] " + this.name.toUpperCase() + ": " + effectDescription;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return effectDescription;
    }
}