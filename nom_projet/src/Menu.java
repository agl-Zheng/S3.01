package nom_projet.src;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Menu {
    private String label;
    private String msg;
    private ArrayList<String> options;
    private String ans;
 

    

    public Menu(String label, String msg, String[] options){
        this.label = label;
        this.msg = msg;
        this.options = new ArrayList<>();
        for (int i = 0; i< options.length; i++){
            this.options.add(options[i]);
        }
        this.ans = "";
    }
    
    public String toString(){
        String opts = "["+ Couleurs.ANSI_RED + this.label.toUpperCase() + Couleurs.ANSI_RESET + "] \n";
        for (int i = 0; i < this.options.size(); i++){
            opts += this.options.get(i) + "\n";
        }
        return opts + "-> " + this.msg + " : ";

    }
    
    public boolean inputValidation() throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        this.ans = br.readLine();
        br.close();
        if (!this.options.contains(this.ans.substring(0, 1).toUpperCase() + this.ans.substring(1, this.ans.length()).toLowerCase())) return false;
        return true;
    }
}