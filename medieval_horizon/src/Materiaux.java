package medieval_horizon.src;

public class Materiaux extends Ressource{

    public Materiaux() {
        super.name = "materiau";
        super.count = 25;
        super.max = 50;
        super.intake = 0;
        super.outtake = 0;
    }

    

    @Override
    public String toString(){
        return "🪵  " + super.toString();
    }
    
    public void spend(int value){
        super.count -= value;
    }

        public  void setMax(int val){
            this.max=+val;
        }
}
