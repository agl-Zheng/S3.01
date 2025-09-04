package medieval_horizon.src;

import java.io.IOException;
import java.rmi.NotBoundException;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) throws IndexOutOfMapException, InterruptedException, IOException, NotBoundException {  
        Toolbox.clearScreen(); 
        Intro.lancerIntro();
        Joueur joueur ;
        Map map2;
        int i=0;
        int y=0;
        if(Intro.chargerSauvegarde && ChargePartie.sauvegardeExist()){
            i = ChargePartie.chargeTour();
            map2 = ChargePartie.chargeMap();
            joueur = ChargePartie.chargeJoueur();
        }else {
            if(Intro.chargerSauvegarde){
                Toolbox.aucuneSauvegardeMsg();
                Intro.lancerIntro();
            }
            joueur = new Joueur(Intro.nomUser);
            map2 = new Map(10, 10);
        }
        Menu menu;
        while (joueur.getArgentJ().getCount()>0 && joueur.getEauJ().getCount()>0 && joueur.getNourritureJ().getCount()>0) {
            Toolbox.clearScreen();
            i++;
            menu = new Menu("Menu principal", "Que voulez vous faire",new String[]{"Construire","Detruire","Passer","Regle","Sauvegarder","Quitter"}, map2);
            boolean tour=true;
            while(tour){
                Toolbox.clearScreen();
                System.out.println(map2);
                System.out.println("map de " +joueur.getName() + "\n---");
                System.out.println(joueur);
                System.out.println("tour "+i);
                System.out.println(menu);
                try{tour=menu.calls(joueur,i);}
                catch(IOException e){System.err.println(e.getStackTrace());}
                catch(NotBoundException nbe){System.err.println(nbe.getStackTrace());}
            }if(i>3){
                ArrayList<Integer> tab;
                try{tab = new ArrayList<>(Evenement.evenement(joueur));}
                catch(NullPointerException e){tab = new ArrayList<>();}
                String[] tabString= new String[7];
                if (!tab.isEmpty() && tab != null){
                    for(int z=0;z<tab.size();z++){
                        if(tab.get(z)>0)tabString[z]="+"+tab.get(z);
                        else tabString[z]=tab.get(z)+"";
                    } 
                }
                Toolbox.print("Voici vos gains et pertes : ");
                System.out.println("Argent : " + tabString[0]);
                System.out.println("Population : " + tabString[1]);
                System.out.println("Eau : " + tabString[2]);
                System.out.println("Nourriture : " + tabString[3]);
                System.out.println("Materiaux : " + tabString[4]);
            } else Toolbox.print("Aucun Évenement n'a eu lieu");
            Thread.sleep(2000);
            joueur.getArgentJ().updateCompteur();
            joueur.getEauJ().updateCompteur();
            joueur.getMatJ().updateCompteur();
            joueur.getNourritureJ().updateCompteur();
            joueur.getPopJ().updateCompteur();
            y++;
        }
        String res = "";
        for (Ressource r : joueur.getRessources()){
            if (r.count < 0) res = r.getClass() + "";
        }  
        Toolbox.print("-----------------------------------------------------------------------");
        Toolbox.print("Vous n'avez plus assez de : " + res);
        Toolbox.print("Fin de partie :) Merci d'avoir joué !!");
    }
}

