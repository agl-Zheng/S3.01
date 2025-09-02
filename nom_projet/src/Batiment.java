package nom_projet.src;
import java.util.HashMap;

public abstract class Batiment {
    private String name;
    private int cost;
    private char symbol;
    private HashMap<String, String> colorMap;


    colorMap.put("",Couleurs.ANSI_RED);
    colorMap.put("",Couleurs.ANSI_GREEN);
    colorMap.put("",Couleurs.ANSI_RED);
    colorMap.put("",Couleurs.ANSI_RED);

    public String getName() {
        return name;
    }
    public int getCost() {
        return cost;
    }
    public char getSymbol() {
        return symbol;
    }
}
