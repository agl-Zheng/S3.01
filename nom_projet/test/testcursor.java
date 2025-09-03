package nom_projet.test;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.rmi.NotBoundException;
import java.util.ArrayList;
import java.util.Scanner;
import nom_projet.src.*;

import nom_projet.src.Curseur;
import nom_projet.src.Map;

public class testcursor {
    public static void main(String[] args) throws NotBoundException, IOException{
        Map terrain = new Map(10, 10);
        terrain.setCellule(new Maison(), 1, 1);
        Curseur temp = new Curseur(terrain);
        System.out.println(terrain);
        BufferedReader lecteur = new BufferedReader(new InputStreamReader(System.in));
        boolean actif = true;
        ArrayList<Integer> cooConstru = new ArrayList<>();
        while (actif) {
            actif = temp.moveCurseur(lecteur);
            cooConstru = temp.getCooCurseur();
            System.out.println(terrain);
        }
        System.out.println(terrain);
        System.out.println(cooConstru.get(0));
        System.out.println(cooConstru.get(1));
    }
}
