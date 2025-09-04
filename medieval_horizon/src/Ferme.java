package medieval_horizon.src;

public class Ferme extends Batiment {
    private int NourritureW;
    private boolean IncreasedIntake;
    
    public Ferme(){
        this.name = "ferme";
        this.description = "Un batiment pour avoir de la nourriture";
        this.moneyCost = 6;
        this.materialCost = 2;
        this.symbol = " 🚜";
        this.NourritureW = 3;
        this.IncreasedIntake = false;
    }

    public int getNourritureW() {
        return NourritureW;
    }

    public void applySpecificRule(Joueur j){
        if(!this.IncreasedIntake){
            j.getNourritureJ().increaseIntake(this.NourritureW);
            this.IncreasedIntake = true;
        }
    }

    @Override
    public void disableSpecificRule(Joueur j) {
        if (this.IncreasedIntake){
            j.getNourritureJ().decreaseIntake(this.NourritureW);
            this.IncreasedIntake = false;
        }
    }
    
}
