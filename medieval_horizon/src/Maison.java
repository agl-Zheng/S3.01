package medieval_horizon.src;

public class Maison extends Batiment{
    private int inhabitant;
    private int capacity;
    private boolean intakeIncreased;

    public Maison() {
        this.inhabitant = 0;
        super.symbol = " 🏠";
        super.name = "maison";
        super.moneyCost = 4;
        super.materialCost = 2;
        super.description = "Un batiment qui peut acceuillir 4 habitants\nChaque habitant consomme de l'eau et de la nourriture";
        this.capacity = 4;
        this.intakeIncreased = false;
    }
    
    public int getInhabitant() {
        return this.inhabitant;
    }

    public void applySpecificRule(Joueur j){
        if (this.capacity > this.inhabitant && !this.intakeIncreased){
            j.getPopJ().increaseIntake(1);
            j.getNourritureJ().increaseOuttake(1);
            j.getEauJ().increaseOuttake(1);
            j.getPopJ().setMax(j.getPopJ().getMax() + capacity);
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

    public void disableSpecificRule(Joueur j){
        if (this.intakeIncreased){
            j.getPopJ().decreaseIntake(1);
            intakeIncreased = false;
        }
        j.getNourritureJ().decreaseOuttake(this.getInhabitant());
        j.getEauJ().decreaseOuttake(this.getInhabitant());
        j.getPopJ().setMax(j.getPopJ().getMax() - capacity);
        j.getPopJ().spend(this.getInhabitant());
    }
}
