package MONCOMPILATEUR;

import java.util.ArrayList;
import java.io.File;
import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        
while(true){ 
        Scanner sc = new Scanner(System.in);
    System.out.print("Entrez le nom du fichier à analyser : ");
    String nomFichier = sc.nextLine();
    
        File fichier = new File(nomFichier);
        if (!fichier.exists()) {
            System.out.println("Erreur : le fichier " + nomFichier + " n'existe pas.");
            return; 
        }

        
        ArrayList<lexeme> lexemes = ANALYSELEXICALE.analyser(nomFichier);

       
        System.out.println("=== Liste des tokens ===");
        for (lexeme l : lexemes) {
            System.out.println(l.valeur + " => " + l.type);
        }

       
        ANALYSESYNTAXIQUE.lexemes = lexemes;
        ANALYSESYNTAXIQUE.i = 0;
        ANALYSESYNTAXIQUE.erreur = false;
        ANALYSESYNTAXIQUE.programme();

    }
        
    }
}