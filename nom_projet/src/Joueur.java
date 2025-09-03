package nom_projet.src;

public class Joueur {
    private String name;
    private Argent argentJ;
    private Eau eauJ;
    private Materiaux matJ;
    private Nourriture nourritureJ;
    private Population popJ;
    private String mapName;

    public Joueur (String name){
        this.name = name;
        argentJ = new Argent();
        eauJ = new Eau();
        matJ = new Materiaux();
        nourritureJ = new Nourriture();
        popJ = new Population();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Argent getArgentJ() {
        return argentJ;
    }

    public Eau getEauJ() {
        return eauJ;
    }

    public Materiaux getMatJ() {
        return matJ;
    }

    public Nourriture getNourritureJ() {
        return nourritureJ;
    }

    public Population getPopJ() {
        return popJ;
    }
}

