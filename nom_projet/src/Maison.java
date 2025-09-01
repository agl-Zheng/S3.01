package nom_projet.src;

public class Maison {
    private int habitant;
    private char symbole;
    private String nom;
    private int cout;

    public Maison() {
        this.habitant = 4;
        this.symbole = 'm';
        this.nom="maison";
        this.cout=4;
    }

    public int getHabitant() {
        return habitant;
    }

    public void setHabitant(int habitant) {
        this.habitant = habitant;
    }
}
