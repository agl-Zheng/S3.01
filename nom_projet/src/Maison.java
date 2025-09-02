package nom_projet.src;

public class Maison extends Batiment{
    private int inhabitant;
    private char symbol;
    private String name;
    private int costA;
    private int costM;

    public Maison() {
        this.inhabitant = 4;
        this.symbol = 'M';
        this.name = "maison";
        this.costA = 4;
        this.costM = 2;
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

    public int getCostA() {
        return costA;
    }
}
