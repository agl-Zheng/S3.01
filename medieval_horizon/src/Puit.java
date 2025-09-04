package medieval_horizon.src;

public class Puit extends Batiment{
    private int EauW;
    private boolean IncreasedIntake;
    
    public Puit(){
        this.name = "puit";
        this.description = "Un batiment pour avoir de l'eau";
        this.moneyCost = 5;
        this.materialCost = 4;
        this.symbol = " 🕳️ ";
        this.EauW = 2;
        this.IncreasedIntake = false;
    }

    public int getEauW() {
        return EauW;
    }
  
    public void applySpecificRule(Joueur j){
        if(!this.IncreasedIntake){
            j.getEauJ().increaseIntake(this.EauW);
            this.IncreasedIntake = true;
        }
    }

    public void disableSpecificRule(Joueur j){
        if(this.IncreasedIntake){
            j.getEauJ().decreaseIntake(this.EauW);
            this.IncreasedIntake = false;
        }
    }

}
