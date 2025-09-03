package nom_projet.src;


public abstract class Batiment {
    private String name;
    private String description;
    private int moneyCost;
    private int materialCost;
    private String symbol;
    private String color;

    public String getName() {
        return this.name;
    }
    public int getMoney() {
        return this.moneyCost;
    }

    public int getMaterial(){
        return this.materialCost;
    }

    public String getSymbol() {
        return this.symbol;
    }

    public String getDescription(){
        return description;
    }

    public String getColor(){
        return color;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String toString(){
        return symbol + " - "+ name.toUpperCase() + "\n" + this.moneyCost + " PO - " + this.materialCost + " WOOD\n" + description;
    }

    public abstract void applySpecificRule(Joueur j);

}
