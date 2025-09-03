package nom_projet.src;

public class Maison extends Batiment{
    private int inhabitant;
    private int capacity;
    private String symbol;
    private String name;
    private int costA;
    private int costM;
    private boolean intakeIncreased;

    public Maison() {
        this.inhabitant = 0;
        this.symbol = " 🏠";
        this.name = "maison";
        this.costA = 4;
        this.costM = 2;
        this.capacity = 4;
        this.intakeIncreased = false;
    }

    public int getHabitant() {
        return this.inhabitant;
    }

    public int getInhabitant() {
        return this.inhabitant;
    }

    public String getSymbol() {
        return this.symbol;
    }

    public String getName() {
        return this.name;
    }

    public int getCostA() {
        return this.costA;
    }

    public int getCostM(){
        return this.costM;
    }

    public void applySpecificRule(Joueur j){
        if (this.capacity > this.inhabitant && !this.intakeIncreased){
            j.getPopJ().increaseIntake(1);
            j.getNourritureJ().increaseOuttake(1);
            j.getEauJ().increaseOuttake(1);
            this.inhabitant ++;
            intakeIncreased = true;
        }else if(this.capacity == this.inhabitant){
            j.getPopJ().decreaseIntake(1);
            intakeIncreased = false;
        }else{
            this.inhabitant++;
            j.getNourritureJ().increaseOuttake(1);
            j.getEauJ().increaseOuttake(1);
        }
    }
}
