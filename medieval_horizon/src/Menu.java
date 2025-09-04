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
                opts += this.options.get(i) + Toolbox.parseBatiment(this.options.get(i)) + "\n";
            }else{
                opts += this.options.get(i) + "\n";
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

    private boolean callSauvegarde(Joueur j) throws IOException, NotBoundException{
        if (this.ans.equalsIgnoreCase("sauvegarde") || this.ans.equalsIgnoreCase("s")){
            Sauvegarde.sauvegardePartie(map, j);
        }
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
    

    public boolean calls(Joueur j) throws IOException, NotBoundException, InterruptedException{
        boolean isSelected = false;
        boolean valideInput  = this.inputValidation();
        if(valideInput && !isSelected){
            isSelected = callConstruct(j);
            isSelected = callDestruct(j);
            isSelected = callSauvegarde(j);
            isSelected = callQuitter(j);
            if (this.ans.equalsIgnoreCase("passer")) return false;
                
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
}