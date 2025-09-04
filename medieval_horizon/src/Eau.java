package medieval_horizon.src;

public class Eau extends Ressource{

    public Eau() {
        super.name = "eau";
        super.count = 50;
        super.max = 50;
        super.intake = 0;
        super.outtake = 0;
    }

    @Override
    public String toString(){
        return "💧 " + super.toString();
    }

    public  void setMax(int val){
        this.max=+val;
    }
}
