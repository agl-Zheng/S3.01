package medieval_horizon.src;

public class Depot extends Batiment {
    private int stockW;
    private boolean active;

    public Depot() {
        super.name = "depot";
        super.description = "Un batiment pour ameliorer le stockage des ressources";
        super.moneyCost = 4;
        super.materialCost = 6;
        super.symbol = " 🏬";
        this.stockW = 5;
    }

    public int getstockW() {
        return stockW;
    }

    public void applySpecificRule(Joueur j) {
        if (!active) {
            j.getArgentJ().setMax(j.getArgentJ().max + this.stockW);
            j.getEauJ().setMax(j.getArgentJ().max + this.stockW);
            j.getMatJ().setMax(j.getArgentJ().max + this.stockW);
            j.getNourritureJ().setMax(j.getArgentJ().max + this.stockW);

            active = true;
        }
    }

    @Override
    public void disableSpecificRule(Joueur j) {
        if (active){
            j.getArgentJ().setMax(j.getArgentJ().max - this.stockW);
            j.getEauJ().setMax(j.getEauJ().max - this.stockW);
            j.getMatJ().setMax(j.getMatJ().max - this.stockW);
            j.getNourritureJ().setMax(j.getNourritureJ().max - this.stockW);
        }
    }
}