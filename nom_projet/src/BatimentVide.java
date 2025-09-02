package nom_projet.src;

public class BatimentVide extends Batiment{
    private int inhabitant;
    private char symbol;
    private String name;
    private int cost;

    public BatimentVide() {
        this.inhabitant = 0;
        this.symbol = ' ';
        this.name="vide";
        this.cost=0;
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
}