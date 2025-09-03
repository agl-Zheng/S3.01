package nom_projet.src;

public class Joueur {
    private String name;
    private Argent argentJ;
    private Eau eauJ;
    private Materiaux matJ;
    private Nourriture nourritureJ;
    private Population popJ;

    public Joueur (String name){
        this.name = name;
        this.argentJ = new Argent();
        this.eauJ = new Eau();
        this.matJ = new Materiaux();
        this.nourritureJ = new Nourriture();
        this.popJ = new Population();
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Argent getArgentJ() {
        return this.argentJ;
    }

    public Eau getEauJ() {
        return this.eauJ;
    }

    public Materiaux getMatJ() {
        return this.matJ;
    }

    public Nourriture getNourritureJ() {
        return this.nourritureJ;
    }

    public Population getPopJ() {
        return this.popJ;
    }

    public String toString(){
        return "Ressource :\n" + this.argentJ + "\t" + this.matJ + "\n" + this.eauJ + '\t' + this.nourritureJ + "\t\t" + this.popJ; 
    }
}

