package medieval_horizon.src;

public class Banque extends Batiment{
    private int ArgentW;
    private boolean IncreasedIntake;
    
    public Banque(){
        super.name = "banque";
        super.description = "Un batiment pour avoir de l'argent";
        super.moneyCost = 6;
        super.materialCost = 2;
        super.symbol = " 🏦";
        this.ArgentW = 3;
        this.IncreasedIntake = false;
    }

    public void applySpecificRule(Joueur j){
        if(!this.IncreasedIntake){
        j.getArgentJ().increaseIntake(this.ArgentW);
        this.IncreasedIntake = true;
        }
    }

    public void disableSpecificRule(Joueur j){
        if (this.IncreasedIntake){
            j.getArgentJ().decreaseIntake(this.ArgentW);
            this.IncreasedIntake = false;
        }
    }
}