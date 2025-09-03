package nom_projet.src;

import java.security.PrivateKey;

public class Scierie extends Batiment{
    private String name;
    private String description;
    private int costA;
    private int costM;
    private String symbol;
    private int MatW;
    private boolean IncreasedIntake;
    
    public Scierie(){
        this.name = "scierie";
        this.description = "Un batiment pour avoir des Materiaux de construction";
        this.costA = 10;
        this.costM = 5;
        this.symbol = "🪚";
        this.MatW = 2;
        this.IncreasedIntake = false;
    }
    
    

    public String getName() {
        return name;
    }
    public int getCostA() {
        return costA;
    }

        public int getCostM() {
        return costM;
    }

    public int getMatW() {
            return MatW;
        }



    public String getSymbol() {
        return symbol;
    }
    public String getDescription(){
        return description;
    }


    public void setDescription(String description) {
        this.description = description;
    }


    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String toString(){
        return symbol + " - "+ name.toUpperCase() + " - " + costA + " PO \n" + costM +"Mat \n description";
    }


    public void applySpecificRule(Joueur j){
        if(!this.IncreasedIntake){
        j.getArgentJ().increaseIntake(this.MatW);
        this.IncreasedIntake = true;
        
    }
    }
}
