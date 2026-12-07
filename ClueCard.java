/*
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group's, and only our group's, work.

Jordan Mantel, Darsh Singh, Iremide Omoniyi, Yusuke Ho
12/7/2026
*/
public class ClueCard implements Comparable<ClueCard> {
    private String name;
    private String category;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return effectDescription;
    }

    public void setDescription(String effectDescription) {
        this.effectDescription = effectDescription;
    }
}