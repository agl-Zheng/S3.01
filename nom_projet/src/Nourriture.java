package nom_projet.src;

public class Nourriture extends Ressource{

    public Nourriture() {
        super.count = 100;
        super.max = 100;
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
