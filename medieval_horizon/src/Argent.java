package medieval_horizon.src;

public class Argent extends Ressource{

    public Argent() {
        super.name = "argent";
        super.count = 25;
        super.max = 50;
        super.intake = 0;
        super.outtake = 0;
    }

    public  void setMax(int val){
        this.max=+val;
    }
    
    @Override
    public String toString(){
        return "💲 " + super.toString();
    }

    public void spend(int value){
        super.spend(value);
    }

}
