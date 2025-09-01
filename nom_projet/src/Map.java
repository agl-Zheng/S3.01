package src ;
import java.rmi.NotBoundException;
import java.util.ArrayList;

import java.util.ArrayList;


public class Map {
    private int nbLigne;
    private int nbColonne;
    private ArrayList<ArrayList<String>> contenu; //TODO: Temporaire à remplacer par ArrayList<ArrayList<Batiment>>

    public Map(int nbLigne, int nbColonne){
        this.nbLigne = nbLigne;
        this.nbColonne = nbColonne;
        this.contenu = new ArrayList<ArrayList<String>>();
        // Initialisation des lignes
        for (int i = 0; i < nbLigne; i++) {
            this.contenu.add(new ArrayList<String>());
            for (int j = 0; j < nbColonne; j++) {
                this.contenu.get(i).add("");
            }
        }
    }
    public void setLongueur(int nb){
        this.nbLigne = nb;
    }

    public void setLargeur(int nb){
        this.nbColonne = nb;
    }

    public void setCellule(String contenu, int ligne, int colonne) throws NotBoundException{
        if(ligne > 0 && ligne < nbLigne && colonne > 0 && colonne < nbColonne){

        }else{
            throw new NotBoundException("Case hors du tableau");
        }
    }

    @Override
    public String toString(){
        String res = "";
        for(int i = 0; contenu.size() > i; i++){
            for(int j = 0; contenu.get(i).size() > j; j++){
                res+= "x";
            }
            res += "\n" ;
        }
        return res;
    }
}