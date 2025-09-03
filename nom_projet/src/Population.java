package nom_projet.src;

public class Population extends Ressource{
    private int count;
    private int max;
    private int intake;
    private int outtake;

    public Population(){
        this.count = 1;
        this.max = 100;
        this.intake = 0;
        this.outtake = 0;
    }

    @Override
    public String toString(){
        return "👤 " +this.count + "/" + this.max;
    }
}
