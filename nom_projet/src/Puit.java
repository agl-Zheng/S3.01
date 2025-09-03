package nom_projet.src;

public class Puit extends Batiment{
    private String name;
    private String description;
    private int costA;
    private int costM;
    private char symbol;
    private int NourritureW;
    
    public Puit(){
        this.name = "puit";
        this.description = "Un batiment pour avoir de l'eau";
        this.costA = 5;
        this.costM = 4;
        this.symbol = 'P';
        this.NourritureW = 2;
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
