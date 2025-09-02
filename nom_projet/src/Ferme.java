package nom_projet.src;

public class Ferme extends Batiment {
        private String name;
    private String description;
    private int costA;
    private int costM;
    private char symbol;
    private int NourritureW;
    
    public Ferme(){
        this.name = "ferme";
        this.description = "Un batiment pour avoir de la nourriture";
        this.costA = 6;
        this.costM = 2;
        this.symbol = 'F';
        this.NourritureW = 3;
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

    public char getSymbol() {
        return symbol;
    }

    public int getNourritureW() {
        return NourritureW;
    }
    
}
