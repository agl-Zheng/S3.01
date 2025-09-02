package nom_projet.src;

public class Nourriture extends Ressource{
    private int count;
    private int max;
    private int intake;
    private int outtake;

    public Nourriture() {
        this.count = 100;
        this.max = 100;
    }

    public int getCount() {
        return count;
    }

    public int getMax() {
        return max;
    }

    public int getIntake() {
        return intake;
    }

    public int getOuttake() {
        return outtake;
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
