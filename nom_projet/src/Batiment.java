package nom_projet.src;


public abstract class Batiment {
    private String name;
    private String description;
    private int cost;
    private char symbol;
    private String color;
    
    

    public String getName() {
        return name;
    }
    public int getCost() {
        return cost;
    }
    public char getSymbol() {
        return symbol;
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

    public void setCost(int cost) {
        this.cost = cost;
    }

    public void setSymbol(char symbol) {
        this.symbol = symbol;
    }

    public String toString(){
        return symbol + " - "+ name.toUpperCase() + " - " + cost + " PO \n" + description;
        }

}
