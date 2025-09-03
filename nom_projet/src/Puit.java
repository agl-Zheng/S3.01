package nom_projet.src;

public class Puit extends Batiment{
    private String name;
    private String description;
    private int costA;
    private int costM;
    private String symbol;
    private int EauW;
    private boolean IncreasedIntake;
    
    public Puit(){
        this.name = "puit";
        this.description = "Un batiment pour avoir de l'eau";
        this.costA = 5;
        this.costM = 4;
        this.symbol = "🕳️";
        this.EauW = 2;
        this.IncreasedIntake = false;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getCostA() {
        return costA;
    }

    public int getCostM() {
        return costM;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getEauW() {
        return EauW;
    }

    
    public void applySpecificRule(Joueur j){
        if(!this.IncreasedIntake){
        j.getArgentJ().increaseIntake(this.EauW);
        this.IncreasedIntake = true;
        
    }
    }

}
