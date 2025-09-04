package medieval_horizon.src;

public class Nourriture extends Ressource{

    public Nourriture() {
        super.name = "nourriture";
        super.count = 30;
        super.max = 30;
        super.intake = 0;
        super.outtake = 0;
    }

    @Override
    public String toString(){
        return "🍗 " + super.toString();
    }

    public  void setMax(int val){
        this.max=+val;
    }
}
