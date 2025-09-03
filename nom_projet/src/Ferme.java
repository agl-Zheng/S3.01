package nom_projet.src;

public class Ferme extends Batiment {
        private String name;
    private String description;
    private int costA;
    private int costM;
    private String symbol;
    private int NourritureW;
    private boolean IncreasedIntake;
    
    public Ferme(){
        this.name = "ferme";
        this.description = "Un batiment pour avoir de la nourriture";
        this.costA = 6;
        this.costM = 2;
        this.symbol = " 🚜";
        this.NourritureW = 3;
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

    public int getNourritureW() {
        return NourritureW;
    }

    public void applySpecificRule(Joueur j){
        if(!this.IncreasedIntake){
            j.getNourritureJ().increaseIntake(this.NourritureW);
            this.IncreasedIntake = true;
        }
    }
    
}
