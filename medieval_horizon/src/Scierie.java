package medieval_horizon.src;

public class Scierie extends Batiment{
    private int MatW;
    private boolean IncreasedIntake;
    
    public Scierie(){
        this.name = "scierie";
        this.description = "Un batiment pour avoir des Materiaux de construction";
        this.moneyCost = 10;
        this.materialCost = 5;
        this.symbol = " 🪚 ";
        this.MatW = 2;
        this.IncreasedIntake = false;
    }
    
    public int getMatW() {
            return MatW;
    }

    public void applySpecificRule(Joueur j){
        if(!this.IncreasedIntake){
            j.getMatJ().increaseIntake(this.MatW);
            this.IncreasedIntake = true;
        }
    }

    @Override
    public void disableSpecificRule(Joueur j) {
        if (this.IncreasedIntake){
            j.getMatJ().decreaseIntake(this.MatW);
            this.IncreasedIntake = false;
        }
    }
}
