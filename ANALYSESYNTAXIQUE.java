package MONCOMPILATEUR;
import java.util.ArrayList;
import java.util.Scanner;

public class ANALYSESYNTAXIQUE {

    static ArrayList<lexeme> lexemes;
    static int i = 0;
    static boolean erreur = false;

    static lexeme tc() {
        if (i < lexemes.size()) {
            return lexemes.get(i);
        }
        return new lexeme("FIN", "#");
    }

    static void avancer() {
        if (i < lexemes.size()) {
            i++;
        }
    }

    static void programme() {
        liste_decl();

        if (!erreur && i == lexemes.size() && tc().valeur.equals("#")) {
            System.out.println("Programme accepté");
        } else {
            System.out.println("Programme rejeté");
        }
    }

    static void liste_decl() {
        if ((tc().type.equals("MOT_CLE") && (tc().valeur.equals("class") || tc().valeur.equals("function")))) {
            decl();
            liste_decl();
        } else if (tc().type.equals("IDENTIFICATEUR")) {
            decl();
            liste_decl();
        }
  
    }

    static void decl() {
        if (tc().type.equals("MOT_CLE") && tc().valeur.equals("class")) {
            avancer();
            decl_classe();
        } else if (tc().type.equals("MOT_CLE") && tc().valeur.equals("function")) {
            avancer();
            decl_methode();
        } else if (tc().type.equals("IDENTIFICATEUR")) {
            avancer();
            decl_var();
        } else {
            System.out.println("Erreur syntaxique " );
            erreur = true;
            avancer(); 
        }
    }

    static void decl_classe() {
        if (tc().type.equals("IDENTIFICATEUR")) {
            avancer();
        } else {
            System.out.println("Erreur syntaxique : nom de classe attendu ");
            erreur = true;
        }

        if (tc().valeur.equals("{")) {
            avancer();
        } else {
            System.out.println("Erreur syntaxique : '{' attendu après le nom de classe");
            erreur = true;
        }

        liste_instr();

        if (tc().valeur.equals("}")) {
            avancer();
        } else {
            System.out.println("Erreur syntaxique : '}' attendu pour fermer la classe");
            erreur = true;
        }
    }

    static void decl_methode() {
        if (tc().type.equals("IDENTIFICATEUR")) {
            avancer();
        } else {
            System.out.println("Erreur syntaxique : nom de fonction attendu");
            erreur = true;
        }

        if (tc().valeur.equals("(")) {
            avancer();
        } else {
            System.out.println("Erreur syntaxique : '(' attendu après le nom de fonction");
            erreur = true;
        }

        list_param();

        if (tc().valeur.equals(")")) {
            avancer();
        } else {
            System.out.println("Erreur syntaxique : ')' attendu pour fermer la liste des paramètres");
            erreur = true;
        }

        if (tc().valeur.equals("{")) {
            avancer();
        } else {
            System.out.println("Erreur syntaxique : '{' attendu pour ouvrir le corps de la fonction");
            erreur = true;
        }

        liste_instr();

        if (tc().valeur.equals("}")) {
            avancer();
        } else {
            System.out.println("Erreur syntaxique : '}' attendu pour fermer la fonction ");
            erreur = true;
        }
    }

    static void list_param() {
        if (tc().type.equals("IDENTIFICATEUR")) {
            avancer();
            list_param_prime();
        }
    }

    static void list_param_prime() {
        if (tc().valeur.equals(",")) {
            avancer();
            if (tc().type.equals("IDENTIFICATEUR")) {
                avancer();
                list_param_prime();
            } else {
                System.out.println("Erreur syntaxique : identificateur attendu après ','");
                erreur = true;
            }
        }
    }

    static void decl_var() {
        if (tc().valeur.equals("=")) {
            avancer();
            expr();
        }

        if (tc().valeur.equals(";")) {
            avancer();
        } else {
            System.out.println("Erreur syntaxique : ';' attendu à la fin de la déclaration ");
            erreur = true;
           
        }
    }

    static void liste_instr() {
    while (tc().type.equals("IDENTIFICATEUR")
        || (tc().type.equals("MOT_CLE") && tc().valeur.equals("while"))
        || tc().type.equals("MOT_CLE_PERSONNALISE")
        || (tc().type.equals("MOT_CLE") && 
            (tc().valeur.equals("if") || tc().valeur.equals("else") ||
             tc().valeur.equals("switch") || tc().valeur.equals("case") ||
             tc().valeur.equals("for") || tc().valeur.equals("foreach")))) {

        instr();
    }
}

static void instr() {
    if (tc().type.equals("IDENTIFICATEUR")) {
        avancer();
        affectation();
        return;
    }

    if (tc().type.equals("MOT_CLE") && tc().valeur.equals("while")) {
        avancer();
        instr_while();
        return;
    }

   
    if (tc().type.equals("MOT_CLE") && 
        (tc().valeur.equals("if") || tc().valeur.equals("else") ||
         tc().valeur.equals("switch") || tc().valeur.equals("case") ||
         tc().valeur.equals("for") || tc().valeur.equals("foreach"))) {

       
        System.out.println("Ignoré");

        
        avancer();
        if (tc().valeur.equals("(")) { 
            int par = 1;
            avancer();
            while (par > 0 && !tc().valeur.equals("#")) {
                if (tc().valeur.equals("(")) par++;
                else if (tc().valeur.equals(")")) par--;
                avancer();
            }
        }

        if (tc().valeur.equals("{")) {
            int acc = 1;
            avancer();
            while (acc > 0 && !tc().valeur.equals("#")) {
                if (tc().valeur.equals("{")) acc++;
                else if (tc().valeur.equals("}")) acc--;
                avancer();
            }
        }
        return;
    }

    if (tc().type.equals("MOT_CLE_PERSONNALISE")) {
        avancer();
        return;
    }

    System.out.println("Erreur syntaxique : instruction inattendue ");
    erreur = true;
    avancer();
}


    static void affectation() {
        if (!tc().valeur.equals("=")) {
            System.out.println("Erreur syntaxique : = attendu pour l'affectation" );
            erreur = true;
            avancer();
            return;
        }

        avancer();
        expr();

        if (tc().valeur.equals(";")) {
            avancer();
        } else {
            System.out.println("Erreur syntaxique : ; attendu à la fin de l'affectation ");
            erreur = true;
           
        }
    }

    static void instr_while() {
        if (!tc().valeur.equals("(")) {
            System.out.println("Erreur syntaxique : ( attendu après 'while'");
            erreur = true;
        } else {
            avancer();
        }

        condition();

        if (!tc().valeur.equals(")")) {
            System.out.println("Erreur syntaxique : ')' attendu");
            erreur = true;
        } else {
            avancer();
        }

        if (!tc().valeur.equals("{")) {
            System.out.println("Erreur syntaxique : '{' attendu après 'while'");
            erreur = true;
        } else {
            avancer();
        }

        liste_instr();

        if (!tc().valeur.equals("}")) {
            System.out.println("Erreur syntaxique : '}' attendu pour fermer le while");
            erreur = true;
        } else {
            avancer();
        }
    }

   static void condition() {
    expr();  

    
    if (tc().valeur.equals("==") || tc().valeur.equals("!=") || 
        tc().valeur.equals("<")  || tc().valeur.equals("<=") ||
        tc().valeur.equals(">")  || tc().valeur.equals(">=")) {

        avancer();
        expr();  
    } else {
        System.out.println("Erreur syntaxique : opérateur de comparaison attendu");
        erreur = true;
    }
}


    static void expr() {
        terme();
        expr2();
    }

    static void expr2() {
        while (tc().valeur.equals("+") || tc().valeur.equals("-")) {
            avancer();
            terme();
        }
    }

    static void terme() {
        facteur();
        terme2();
    }

    static void terme2() {
        if (tc().valeur.equals("*") || tc().valeur.equals("/")) {
            avancer();
            facteur();
            terme2();
        }
    }

    static void facteur() {
        if (tc().type.equals("NOMBRE") || tc().type.equals("IDENTIFICATEUR")) {
            avancer();
        } else if (tc().valeur.equals("(")) {
            avancer();
            expr();
            if (tc().valeur.equals(")")) {
                avancer();
            } else {
                System.out.println("Erreur syntaxique : ')'");
                erreur = true;
            }
        } else {
            System.out.println("Erreur syntaxique ");
            erreur = true;
            avancer();
        }
    }

    public static void main(String[] args) {
        while(true){
            
       Scanner sc = new Scanner(System.in);
    System.out.print("Entrez le nom du fichier à analyser : ");
    String nomFichier = sc.nextLine();
    lexemes = ANALYSELEXICALE.analyser(nomFichier);

    i = 0;
    erreur = false;

    programme();
        
    }
}

}