package nom_projet.src;

public class Maison extends Batiment{
    private int inhabitant;
    private int capacity;
    private char symbol;
    private String name;
    private int costA;
    private int costM;
    private boolean intakeIncreased;

    public Maison() {
        this.inhabitant = 0;
        this.symbol = 'M';
        this.name = "maison";
        this.costA = 4;
        this.costM = 2;
        this.capacity = 4;
        this.intakeIncreased = false;
    }

    public int getHabitant() {
        return inhabitant;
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

    public void applySpecificRule(Joueur j){
        if (this.capacity > this.inhabitant && )
    }
}
