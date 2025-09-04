package medieval_horizon.src;

public class Joueur {
    private String name;
    private Ressource[] resources;

    public Joueur (String name){
        this.name = name;
        this.resources = new Ressource[]{new Argent(), new Eau(), new Materiaux(), new Nourriture(), new Population()};
    }

    public void decreaseRes(int[] ress){
        for (int i = 0; i < this.resources.length; i++){
            this.resources[i].count -= ress[i];
        }
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Argent getArgentJ() {
        return (Argent) this.resources[0];
    }

    public Eau getEauJ() {
        return (Eau) this.resources[1];
    }

    public Materiaux getMatJ() {
        return (Materiaux) this.resources[2];
    }

    public Nourriture getNourritureJ() {
        return (Nourriture) this.resources[3];
    }

    public Population getPopJ() {
        return (Population) this.resources[4] ;
    }

    public void setArgentJ(Argent argent) {
        this.resources[0] = argent;
    }

    public void setEauJ(Eau eau) {
        this.resources[1] = eau;
    }

    public void setMatJ(Materiaux mat) {
        this.resources[2] = mat;
    }

    public void setNourritureJ(Nourriture nourriture) {
        this.resources[3] = nourriture;
    }

    public void setPopJ(Population pop) {
        this.resources[4] = pop;
    }

    public String toString(){
        return "Ressource :\n" + this.getArgentJ() + "\t" + this.getMatJ() + "\n" + this.getEauJ() + '\t' + this.getNourritureJ() + "\t\t" + this.getPopJ(); 
    }

    public Ressource[] getRessources(){
        return this.resources;
    }
}

