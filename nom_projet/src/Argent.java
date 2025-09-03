package nom_projet.src;

public class Argent extends Ressource{

    public Argent() {
        super.count = 50;
        super.max = 100;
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
