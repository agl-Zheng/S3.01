package nom_projet.src ;

import java.rmi.NotBoundException;
import java.util.ArrayList;

public class Map {
    private int nbLigne;
    private int nbColonne;
    private ArrayList<ArrayList<Batiment>> contenu; //TODO: Temporaire à remplacer par ArrayList<ArrayList<Batiment>>

    public Map(int nbLigne, int nbColonne){
        this.nbLigne = nbLigne;
        this.nbColonne = nbColonne;
        this.contenu = new ArrayList<ArrayList<Batiment>>();
        // Initialisation des lignes
        for (int i = 0; i < nbLigne; i++) {
            this.contenu.add(new ArrayList<Batiment>());
            for (int j = 0; j < nbColonne; j++) {
                BatimentVide caseVide = new BatimentVide();
                caseVide.setSymbol('.');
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
        String res = "    ";
        char c = 'A';
        for(int i = 0; i < this.nbColonne; i++){
            res += c+"  ";
            c++;
        }
        res += '\n';
        for(int i = 0; i < contenu.size(); i++){
            res += i+1 + " ";
            if (i < 9) res += ' ';
            for(int j = 0; j < contenu.get(i).size(); j++){
                if(contenu.get(i).get(j).getSymbol() == ' '){
                    res += " . ";
                }else{
                    res += " " + contenu.get(i).get(j).getSymbol() + " ";
                }
            }
            res += "\n" ;
        }
        return res;
    }
}