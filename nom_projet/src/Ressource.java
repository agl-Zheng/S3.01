package nom_projet.src;

public abstract class Ressource {
    protected String name;
    protected int count;
    protected int max;
    protected int intake;
    protected int outtake;

    public String getName(){
        return this.name;
    }

    public String toString(){
        return this.count + "/" + this.max + " (" + this.sign() + (this.intake - this.outtake) + ")";
    }
    protected char sign(){
        if (this.intake - this.outtake <= 0) return ' ';
        return '+';
    }

    public void increaseIntake(int intake) {
        this.intake += intake;
    }

    public void increaseOuttake(int outtake) {
        this.outtake += outtake;
    }

   public void decreaseIntake(int intake) {
        this.intake -= intake;
    }

    public void decreaseOuttake(int outtake) {
        this.outtake -= outtake;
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
    
    public void updateCompteur() {
        this.count = this.count+this.intake-this.outtake;
        if(this.count>this.max){
            this.count=this.max;
        }
        else if(this.count<0){
            this.count=0;
        }
    }
    public void setCount(int count2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setCount'");
    }

    public void spend(int value){
        this.count -= value;
    }

    public abstract void setMax(int val);

}
