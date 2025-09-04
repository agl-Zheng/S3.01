package medieval_horizon.src;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.rmi.NotBoundException;
import java.util.ArrayList;

public class Menu {
    private String label;
    private String msg;
    private ArrayList<String> options;
    private String ans;
    private Map map;

    

    public Menu(String label, String msg, String[] options, Map map){
        this.label = label;
        this.msg = msg;
        this.options = new ArrayList<>();
        for (int i = 0; i< options.length; i++){
            this.options.add(options[i]);
        }
        this.ans = "";
        this.map = map;
    }
    
    public Menu(String label, String msg, ArrayList<String> options, Map map){
        this.label = label;
        this.msg = msg;
        this.options = options;
        this.ans = "";
        this.map = map;
    }
    
    public String toString(){
        String opts = "["+ Toolbox.ANSI_RED + this.label.toUpperCase() + Toolbox.ANSI_RESET + "] \n";
        for (int i = 0; i < this.options.size(); i++){
            if(this.options.contains("maison")){
                opts += this.options.get(i).substring(0,1).toUpperCase() + " - " +this.options.get(i) + Toolbox.parseBatiment(this.options.get(i)) + "\n\n";
            }else{
                opts += this.options.get(i).substring(0,1).toUpperCase() + " - " + this.options.get(i) + "\n\n";
            }
        }
        return opts + "-> " + this.msg + " : ";
    }

    public boolean containsInitial(ArrayList<String> list, String initial){
        boolean rep = false;
        for (String s : list){
            if (s.substring(0, 1).toLowerCase().equals(initial.toLowerCase())) rep = true;
        }
        return rep;
    }
    
    public boolean inputValidation() throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        if ((this.ans = br.readLine()) != null && this.options != null && !this.ans.isEmpty()){
            if (this.options.contains(this.ans.substring(0, 1).toUpperCase() + this.ans.substring(1, this.ans.length()).toLowerCase()) 
            || this.options.contains(this.ans.toLowerCase()) || this.containsInitial(options, ans)) return true;
        }
        return false;
    }

    private boolean callConstruct(Joueur j) throws IOException, NotBoundException, InterruptedException{
        Construire c = new Construire(map);
        if (this.ans.equalsIgnoreCase("construire") || this.ans.equalsIgnoreCase("c")) c.build(j);
        return true;
    }
    
    private boolean callDestruct(Joueur j) throws IOException, NotBoundException, InterruptedException{
        Detruire d = new Detruire(map);
        if (this.ans.equalsIgnoreCase("detruire") || this.ans.equalsIgnoreCase("d")) d.destruct(j);
        return true;
    }

    private boolean callSauvegarde(Joueur j, int tour) throws IOException, NotBoundException{
        Sauvegarde.sauvegardePartie(map, j, tour);
        return true;
    }

        private boolean callQuitter(Joueur j) {
        if (this.ans.equalsIgnoreCase("quitter")) {
            System.out.println("Vous avez choisi de quitter le jeu, aurevoir ! .");
            System.exit(0);
            return false;
        }
        return true;
    }
    

    public boolean calls(Joueur j, int tour) throws IOException, NotBoundException, InterruptedException{
        boolean isSelected = false;
        boolean valideInput  = this.inputValidation();
        if(valideInput && !isSelected){
            isSelected = callConstruct(j);
            isSelected = callDestruct(j);
            isSelected = callSauvegarde(j,tour);
            isSelected = callRegle(j);
            isSelected = callQuitter(j);
            if (this.ans.equalsIgnoreCase("passer") || this.ans.equalsIgnoreCase("p")) return false;
                
            if(!isSelected){
                System.out.println("Vous n'avez pas choisi une option valide, veuillez recommencer");
            }
        }
        this.ans = "";
        return true;
    }
    

    public String getAns() {
        return ans;
    }

    private boolean callRegle(Joueur j) throws IOException {
        Toolbox.clearScreen();
        if (this.ans.equalsIgnoreCase("regle") || this.ans.equalsIgnoreCase("r")) {
            System.out.println(
                "Voici un petit rappel des règles !\n" +
                "Dans Medieval Horizon, vous devez créer votre village à partir de zéro.\n" +
                "Tapez l'option 'construire' dans le terminal pour lancer le menu de construction.\n" +
                "Après cela, écrivez le nom du bâtiment que vous voulez construire (ex: maison, ferme, puit, etc ).\n" +
                "Chaque bâtiment a un coût en ressources. Gagnez et gérez vos ressources pour faire évoluer votre village.\n" +
                "Pour avoir des ressources il faut créé le batiment adéquat (le puit rapporte de l'eau, la banque de l'argent, etc)\n"+
                "A la fin de chaque tour vous recever (ou perder les ressources) associé au batiment. \n"+
                "Attention ! Des evenement aléatoire peuvent arriver pour vous compliquer la vie ! \n"+
                "Commandes disponibles :\n" +
                "- construire : ouvrir le menu de construction\n" +
                "- detruire   : démolir un bâtiment\n" +
                "- passer     : passer au tour suivant\n" +
                "- sauvegarder: sauvegarder votre partie\n" +
                "- quitter    : quitter le jeu\n" +
                "Le jeu se termine si vous n'avez plus de ressources vitales (argent, eau, nourriture, etc).\n" +
                "Bonne chance et bon jeu !\n\n" +
                "Pour revenir en arrière appuyer sur entrée"
            );
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            String retour = br.readLine();
            if ("1".equals(retour)) {
                return false;
            }
        }
        return true;
    }
}