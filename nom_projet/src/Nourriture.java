package nom_projet.src;

public class Nourriture extends Ressource{
    private int count;
    private int max;
    private int intake;
    private int outtake;

    public Nourriture() {
        this.count = 100;
        this.max = 100;
        this.intake = 0;
        this.outtake = 0;
    }

    @Override
    public String toString(){
        return "🍗 " + super.toString();
    }
}
