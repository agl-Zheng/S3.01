package medieval_horizon.src;

public class Population extends Ressource{

    public Population(){
        super.name = "population";
        this.count = 1;
        this.max = 1;
        this.intake = 0;
        this.outtake = 0;
    }

    @Override
    public String toString(){
        return "👤 " +this.count + "/" + this.max;
    }

        public  void setMax(int val){
            this.max=+val;
        }
}
