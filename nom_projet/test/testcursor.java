package nom_projet.test;

import java.rmi.NotBoundException;
import java.util.ArrayList;
import java.util.Scanner;

import nom_projet.src.Curseur;
import nom_projet.src.Map;

public class testcursor {
    public static void main(String[] args) throws NotBoundException{
        Map terrain = new Map(10, 10);
        Curseur temp = new Curseur(terrain);
        System.out.println(terrain);
        Scanner lecteur = new Scanner(System.in);
        while (true) {
            temp.moveCurseur(lecteur);
            System.out.println(terrain);
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    }
}
