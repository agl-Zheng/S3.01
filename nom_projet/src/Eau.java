package nom_projet.src;

public class Eau extends Ressource{
    private int compteur;
    private int max;
    
    public Eau() {
        this.compteur = 100;
        this.max = 100;
    }

    public int getCompteur() {
        return compteur;
    }

    public int getMax() {
        return max;
    }

    public void setCompteur(int compteur) {
        this.compteur = compteur;
    }
}
