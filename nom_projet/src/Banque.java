package nom_projet.src;

public class Banque extends Batiment{
        private String name;
    private String description;
    private int costA;
    private int costM;
    private String symbol;
    private int ArgentW;
    private boolean IncreasedIntake;
    
    public Banque(){
        this.name = "banque";
        this.description = "Un batiment pour avoir de l'argent";
        this.costA = 6;
        this.costM = 2;
        this.symbol = " 🏦";
        this.ArgentW = 3;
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

    public void applySpecificRule(Joueur j){
        if(!this.IncreasedIntake){
        j.getArgentJ().increaseIntake(this.ArgentW);
        this.IncreasedIntake = true;
        
    }
    }
}