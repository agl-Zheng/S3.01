package medieval_horizon.src;

public class Location {
    private String coordonates;
    private int x;
    private int y;
    private Map map;

    public Location(String coordinates, Map map){
        this.map = map;
        this.coordonates = coordinates;
        this.x = -1;
        this.y = -1;
    }

    public boolean lengthMatch(){
        if (this.coordonates.length() != 2) return false;
        return true;
    }

    public boolean convert(){
        if (!this.lengthMatch()){
            System.out.println("Vous n'avez pas entré de coordonnées");
            return false;
        }
        if (this.coordonates.substring(1).matches("[a-zA-Z]") && !this.coordonates.substring(0, 1).matches("[a-zA-Z]")){
            this.coordonates = this.coordonates.substring(1) + this.coordonates.substring(0, 1);
        }
        if (this.coordonates.substring(0, 1).matches("[a-zA-Z]") && this.coordonates.substring(1).matches("[0-9]")){
            this.x = Integer.parseInt(this.coordonates.substring(1)) - 1;
            if (this.coordonates.substring(0, 1).matches("[a-z]")){ 
                this.y =  (int) (this.coordonates.charAt(0) - 'a');}
            else if (this.coordonates.substring(0, 1).matches("[A-Z]")){ 
                this.y =  (int) (this.coordonates.charAt(0) - 'A');}
        }
        else{
            System.out.println("Les coordonnées sont hors du tableau");
            this.x = -1;
            this.y = -1;
            return false;
        }
        return true;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
