package nom_projet.src;

public class Argent extends Ressource{
    private int count;
    private int max;
    private int intake;
    private int outtake;

    public Argent() {
        this.count = 100;
        this.max = 100;
    }

    public int getCount() {
        return count;
    }

    public int getIntake() {
        return intake;
    }

    public int getOuttake() {
        return outtake;
    }

    public int getMax() {
        return max;
    }

    public void setIntake(int intake) {
        this.intake = intake;
    }

    public void setOuttake(int outtake) {
        this.outtake = outtake;
    }

    public void updateCompteur() {
        this.count = this.count+this.intake-this.outtake;
        if(this.count>this.max){
            this.count=this.max;
        }
        else if(this.count<0){
            this.count=0;
        }
    }
}
