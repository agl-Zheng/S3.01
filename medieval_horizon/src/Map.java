package medieval_horizon.src ;

import java.rmi.NotBoundException;
import java.util.ArrayList;

import medieval_horizon.src.UI.Visuel;

public class Map implements Visuel{

    public boolean visible = true; 

    // Visuel map = new Visuel();
    private int nbLigne;
    private int nbColonne;
    private ArrayList<ArrayList<Batiment>> contenu; //TODO: Temporaire à remplacer par ArrayList<ArrayList<Batiment>>

    public Map(int nbLigne, int nbColonne){
        this.visible = true;
        this.nbLigne = nbLigne;
        this.nbColonne = nbColonne;
        this.contenu = new ArrayList<ArrayList<Batiment>>();
        // Initialisation des lignes
        for (int i = 0; i < nbLigne; i++) {
            this.contenu.add(new ArrayList<Batiment>());
            for (int j = 0; j < nbColonne; j++) {
                BatimentVide caseVide = new BatimentVide();
                this.contenu.get(i).add(caseVide);
            }
        }
    }
    public void setLongueur(int nb){
        this.nbLigne = nb;
    }

    public void setLargeur(int nb){
        this.nbColonne = nb;
    }

    public void setCellule(Batiment b, int ligne, int colonne) throws NotBoundException{
        if(ligne >= 0 && ligne < nbLigne && colonne >= 0 && colonne < nbColonne){
            this.contenu.get(colonne).set(ligne, b);
        }else{
            throw new NotBoundException("Case hors du tableau");
        }
    }


    public Batiment getCellule(int ligne, int colonne) throws NotBoundException {
        if (ligne >= 0 && ligne < nbLigne && colonne >= 0 && colonne < nbColonne) {
            return this.contenu.get(ligne).get(colonne);
        } else {
            throw new NotBoundException("Case hors du tableau");
        }
    }

    @Override
    public String toString(){
        String res = "  ";

        if(visible){
        
            char c = 'A';
            for(int i = 0; i < this.nbColonne; i++){
                res += i+1 + "  ";
            }
            res += '\n';
            for(int i = 0; i < contenu.size(); i++){
                res += c;
                c++;
                for(int j = 0; j < contenu.get(i).size(); j++){
                    try {
                        if (this.getCellule(i, j) instanceof BatimentVide){
                            res += " " + contenu.get(i).get(j).getSymbol();
                        }else{
                            res += contenu.get(i).get(j).getSymbol();
                        }
                    } catch (NotBoundException e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                    }
                }
                res += "\n" ;
            }
        }
        return res;

 
    }

    public void afficher(){
        this.visible = true;
    }

    public void cacher(){
        this.visible = false;
    }
}