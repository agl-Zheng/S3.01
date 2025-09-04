package medieval_horizon.src;

public class BatimentVide extends Batiment{
    private String name;
    private String description;
    private int cost;
    private String symbol;
    private String color;
    
    public BatimentVide(){
        this.name="vide";
        this.description="vide";
        this.cost=0;
        this.symbol=" •";
        this.color=null;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getCost() {
        return cost;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getColor() {
        return color;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

        public void applySpecificRule(Joueur j){
            return;
        }

        @Override
        public void disableSpecificRule(Joueur j) {
            return;
        }

    
}
