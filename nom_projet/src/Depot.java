package nom_projet.src;

public class Depot extends Batiment {
    private String name;
    private String description;
    private int costA;
    private int costM;
    private String symbol;
    private int stockW;
    private boolean active;

    public Depot() {
        this.name = "Depot";
        this.description = "Un batiment pour améloré son stockage";
        this.costA = 4;
        this.costM = 6;
        this.symbol = " 🏬";
        this.stockW = 5;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getCostA() {
        return costA;
    }

    public int getCostM() {
        return costM;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getstockW() {
        return stockW;
    }

    public void applySpecificRule(Joueur j) {
        if (!active) {
            Argent argent = (Argent) j.getArgentJ();
            Eau eau = (Eau) j.getEauJ();
            Materiaux mat = (Materiaux) j.getMatJ();
            Nourriture nourriture = (Nourriture) j.getNourritureJ();
            Population pop = (Population) j.getPopJ();

            argent.setMax(argent.getMax() + stockW);
            eau.setMax(eau.getMax() + stockW);
            mat.setMax(mat.getMax() + stockW);
            nourriture.setMax(nourriture.getMax() + stockW);
            pop.setMax(pop.getMax() + stockW);

            j.setArgentJ(argent);
            j.setEauJ(eau);
            j.setMatJ(mat);
            j.setNourritureJ(nourriture);
            j.setPopJ(pop);

            active = true;
        }
    }
}