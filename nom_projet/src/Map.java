package nom_projet.src ;
import java.util.ArrayList;

import java.util.ArrayList;

public class Map {
    private int nbLigne;
    private int nbColonne;
    private ArrayList<ArrayList<String>> contenu; //TODO: Temporaire à remplacer par ArrayList<ArrayList<Batiment>>

    Map(int nbLigne, int nbColonne){
        this.nbLigne = nbLigne;
        this.nbColonne = nbColonne;
    }
    public void setLongueur(int nb){
        this.nbLigne = nb;
    }

    public void setLargeur(int nb){
        this.nbColonne = nb;
    }

    public void setCellule(String contenu, int ligne, int colonne){
        if(ligne > 0 && ligne < nbLigne && colonne > 0 && colonne < nbColonne){

        }else{
            throw new NotBoundException("Case hors du tableau");
        }
    }

    @Override
    public String toString(){
        String res = "";
        for(ArrayList<String> ligne : this.contenu){
            for(String cellule: ligne){
                res+= "x";
            }
            res += "\n" ;
        }
        return res;
    }
}