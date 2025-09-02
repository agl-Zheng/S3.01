package nom_projet.src;

public class Maison extends Batiment{
    private int inhabitant;
    private char symbol;
    private String name;
    private int cost;

    public Maison() {
        this.inhabitant = 4;
        this.symbol = 'M';
        this.name="Maison";
        this.cost=4;
    }

    public int getHabitant() {
        return inhabitant;
    }

    public void setHabitant(int inhabitant) {
        this.inhabitant = inhabitant;
    }

    public int getInhabitant() {
        return inhabitant;
    }

    public char getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    public int getCost() {
        return cost;
    }

    public void setSymbol(char symbol) {
        this.symbol = symbol;
    }

}
