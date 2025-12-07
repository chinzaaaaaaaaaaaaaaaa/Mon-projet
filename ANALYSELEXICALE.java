package MONCOMPILATEUR;

import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

class lexeme {

    String type;
    String valeur;

    lexeme(String type, String valeur) {
        this.type = type;
        this.valeur = valeur;
    }

    @Override
    public String toString() {
        return valeur + " => " + type;
    }
}

public class ANALYSELEXICALE {

    public static int Numid(char car) {
        if (car == '$') {
            return 0;
        }
        if ((car >= 'a' && car <= 'z') || (car >= 'A' && car <= 'Z') || car == '_') {
            return 1;
        }
        if (car >= '0' && car <= '9') {
            return 2;
        }
        return 3;
    }

    public static int Numnbr(char car) {
        if (car >= '0' && car <= '9') {
            return 0;
        }
        if (car == '.') {
            return 1;
        }
        return 2;
    }

    public static boolean AutomateNombre(String mot) {
        int[][] matrice = {
            {1, -1, -1},
            {1, 2, -1},
            {3, -1, -1},
            {3, -1, -1}};
        int ec = 0, i = 0;
        mot = mot + "#";
        while (mot.charAt(i) != '#' && matrice[ec][Numnbr(mot.charAt(i))] != -1) {
            ec = matrice[ec][Numnbr(mot.charAt(i))];
            i++;
        }
        return (mot.charAt(i) == '#' && (ec == 1 || ec == 3));
    }

    public static boolean AutomateIdentificateur(String mot) {
        int[][] matrice = {
            {1, -1, -1, -1},
            {-1, 2, -1, -1},
            {-1, 2, 3, -1},
            {-1, 2, 3, -1}};
        int ec = 0, i = 0;
        mot = mot + "#";
        while (mot.charAt(i) != '#' && matrice[ec][Numid(mot.charAt(i))] != -1) {
            ec = matrice[ec][Numid(mot.charAt(i))];
            i++;
        }
        return (mot.charAt(i) == '#' && (ec == 2 || ec == 3));
    }

   public static boolean AutomateMotcle(String mot) {

  
    mot = mot + "#"; 

    int i = 0;
  

    

    if (mot.charAt(0) == 'i') {
        i++;
        if (mot.charAt(i) == 'f') {
            i++;
            if (mot.charAt(i) == '#') return true;
        }
    }

   

    i = 0;
    if (mot.charAt(0) == 'e') {
        i++;
        if (mot.charAt(i) == 'l') {
            i++;
            if (mot.charAt(i) == 's') {
                i++;
                if (mot.charAt(i) == 'e') {
                    i++;
                    if (mot.charAt(i) == '#') return true;
                }
            }
        }
    }

 

    i = 0;
    if (mot.charAt(0) == 'w') {
        i++;
        if (mot.charAt(i) == 'h') {
            i++;
            if (mot.charAt(i) == 'i') {
                i++;
                if (mot.charAt(i) == 'l') {
                    i++;
                    if (mot.charAt(i) == 'e') {
                        i++;
                        if (mot.charAt(i) == '#') return true;
                    }
                }
            }
        }
    }

   

    i = 0;
    if (mot.charAt(0) == 'd') {
        i++;
        if (mot.charAt(i) == 'o') {
            i++;
            if (mot.charAt(i) == '#') return true;
        }
    }

  

    i = 0;
    if (mot.charAt(0) == 'e') {
        i++;
        if (mot.charAt(i) == 'c') {
            i++;
            if (mot.charAt(i) == 'h') {
                i++;
                if (mot.charAt(i) == 'o') {
                    i++;
                    if (mot.charAt(i) == '#') return true;
                }
            }
        }
    }


    i = 0;
    if (mot.charAt(0) == 'f') {
        i++;
        if (mot.charAt(i) == 'o') {
            i++;
            if (mot.charAt(i) == 'r') {
                i++;
                if (mot.charAt(i) == '#') return true;
            }
        }
    }

  

    i = 0;
    if (mot.charAt(0) == 's') {
        i++;
        if (mot.charAt(i) == 'w') {
            i++;
            if (mot.charAt(i) == 'i') {
                i++;
                if (mot.charAt(i) == 't') {
                    i++;
                    if (mot.charAt(i) == 'c') {
                        i++;
                        if (mot.charAt(i) == 'h') {
                            i++;
                            if (mot.charAt(i) == '#') return true;
                        }
                    }
                }
            }
        }
    }



    i = 0;
    if (mot.charAt(0) == 'c') {
        i++;
        if (mot.charAt(i) == 'a') {
            i++;
            if (mot.charAt(i) == 's') {
                i++;
                if (mot.charAt(i) == 'e') {
                    i++;
                    if (mot.charAt(i) == '#') return true;
                }
            }
        }
    }

   

    i = 0;
    if (mot.charAt(0) == 'f') {
        i++;
        if (mot.charAt(i) == 'o') {
            i++;
            if (mot.charAt(i) == 'r') {
                i++;
                if (mot.charAt(i) == 'e') {
                    i++;
                    if (mot.charAt(i) == 'a') {
                        i++;
                        if (mot.charAt(i) == 'c') {
                            i++;
                            if (mot.charAt(i) == 'h') {
                                i++;
                                if (mot.charAt(i) == '#') return true;
                            }
                        }
                    }
                }
            }
        }
    }


    i = 0;
    if (mot.charAt(0) == 'c') {
        i++;
        if (mot.charAt(i) == 'l') {
            i++;
            if (mot.charAt(i) == 'a') {
                i++;
                if (mot.charAt(i) == 's') {
                    i++;
                    if (mot.charAt(i) == 's') {
                        i++;
                        if (mot.charAt(i) == '#') return true;
                    }
                }
            }
        }
    }



    i = 0;
    if (mot.charAt(0) == 'f') {
        i++;
        if (mot.charAt(i) == 'u') {
            i++;
            if (mot.charAt(i) == 'n') {
                i++;
                if (mot.charAt(i) == 'c') {
                    i++;
                    if (mot.charAt(i) == 't') {
                        i++;
                        if (mot.charAt(i) == 'i') {
                            i++;
                            if (mot.charAt(i) == 'o') {
                                i++;
                                if (mot.charAt(i) == 'n') {
                                    i++;
                                    if (mot.charAt(i) == '#') return true;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    return false;
}


   public static boolean estOperateur(String mot) {

    mot = mot + "#"; 
    int i = 0;

    
    if (mot.charAt(0) == '=') {
        i++;
        if (mot.charAt(i) == '=') {
            i++;
            if (mot.charAt(i) == '#') return true;
        }
        if (mot.charAt(i) == '#') return true;
    }

    i = 0;
    if (mot.charAt(0) == '!') {
        i++;
        if (mot.charAt(i) == '=') {
            i++;
            if (mot.charAt(i) == '#') return true;
        }
     
        if (mot.charAt(i) == '#') return true;
    }

    i = 0;
    if (mot.charAt(0) == '+') {
        i++;
        if (mot.charAt(i) == '+') {
            i++;
            if (mot.charAt(i) == '#') return true;
        }
        // +=
        if (mot.charAt(i) == '=') {
            i++;
            if (mot.charAt(i) == '#') return true;
        }
        // opérateur +
        if (mot.charAt(i) == '#') return true;
    }

 
    i = 0;
    if (mot.charAt(0) == '-') {
        i++;
        if (mot.charAt(i) == '-') {
            i++;
            if (mot.charAt(i) == '#') return true;
        }
    
        if (mot.charAt(i) == '=') {
            i++;
            if (mot.charAt(i) == '#') return true;
        }
     
        if (mot.charAt(i) == '#') return true;
    }


    i = 0;
    if (mot.charAt(0) == '&') {
        i++;
        if (mot.charAt(i) == '&') {
            i++;
            if (mot.charAt(i) == '#') return true;
        }
        // opérateur &
        if (mot.charAt(i) == '#') return true;
    }


    i = 0;
    if (mot.charAt(0) == '|') {
        i++;
        if (mot.charAt(i) == '|') {
            i++;
            if (mot.charAt(i) == '#') return true;
        }
    
        if (mot.charAt(i) == '#') return true;
    }

   
    i = 0;
    if (mot.charAt(0) == '<') {
        i++;
        if (mot.charAt(i) == '=') {
            i++;
            if (mot.charAt(i) == '#') return true;
        }

        if (mot.charAt(i) == '#') return true;
    }

  
    i = 0;
    if (mot.charAt(0) == '>') {
        i++;
        if (mot.charAt(i) == '=') {
            i++;
            if (mot.charAt(i) == '#') return true;
        }
  
        if (mot.charAt(i) == '#') return true;
    }

  
    i = 0;
    if (mot.charAt(0) == '*') {
        if (mot.charAt(1) == '#') return true;
    }

   
    i = 0;
    if (mot.charAt(0) == '/') {
        if (mot.charAt(1) == '#') return true;
    }

  
    i = 0;
    if (mot.charAt(0) == '%') {
        if (mot.charAt(1) == '#') return true;
    }

    return false;
}


    public static boolean AutomateChaineouCaractere(String c) {
        c = c + "#";
        int i = 0;
        int ec = 0;
        char q;

        if (c.charAt(0) == '"' || c.charAt(0) == '\'') {
            q = c.charAt(0);
        } else {
            return false;
        }

        int[][] M = {
            {0, 1, 2},
            {0, 0, -1},
            {2, 2, 2}
        };

        while (c.charAt(i) != '#' && ec != -1) {
            ec = M[ec][numcolString(c.charAt(i), q)];
            i++;
        }

        return ec == 2 && c.charAt(i - 1) == q;

    }

    public static int numcolString(char c, char q) {
        if (c == q) {
            return 2;
        } else if (c == '\\') {
            return 1;
        } else {
            return 0;
        }
    }

    public static boolean AutomateMOTPERSO(String mot) {

        mot = mot + "#";

        int i = 0;
        char c = mot.charAt(i);

        if (c == 'c') {
            i++;
            c = mot.charAt(i);

            if (c == 'h') {
                i++;
                c = mot.charAt(i);

                if (c == 'i') {
                    i++;
                    c = mot.charAt(i);

                    if (c == 'n') {
                        i++;
                        c = mot.charAt(i);

                        if (c == 'z') {
                            i++;
                            c = mot.charAt(i);

                            if (c == 'a') {
                                i++;
                                c = mot.charAt(i);

                                if (c == '#') {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }

        i = 0;
        c = mot.charAt(i);

        if (c == 'a') {
            i++;
            c = mot.charAt(i);

            if (c == 'b') {
                i++;
                c = mot.charAt(i);

                if (c == 'd') {
                    i++;
                    c = mot.charAt(i);

                    if (c == 'o') {
                        i++;
                        c = mot.charAt(i);

                        if (c == 'u') {
                            i++;
                            c = mot.charAt(i);

                            if (c == 'd') {
                                i++;
                                c = mot.charAt(i);

                                if (c == 'o') {
                                    i++;
                                    c = mot.charAt(i);

                                    if (c == 'u') {
                                        i++;
                                        c = mot.charAt(i);

                                        if (c == '#') {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        return false;
    }

    public static boolean separateur(char c) {

        if (c == ' ' || c == ';' || c == '=' || c == '+' || c == '-' || c == '*' || c == '/'
                || c == '(' || c == ')' || c == '{' || c == '}' || c == '!' || c == '<' || c == '>'
                || c == '&' || c == '|' || c == ',' || c == '"' || c == '\'' || c == '\n' || c == '\r'
                || c == '#') {
            return true;
        }

        return false;
    }

    public static ArrayList<lexeme> analyser(String fichier) {
        ArrayList<lexeme> tokens = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fichier))) {
            int car;
            String mot = "";

            while ((car = br.read()) != -1) {
                char c = (char) car;

                // Commentaires
                if (c == '/') {
                    br.mark(1);
                    int next = br.read();
                    if (next == '/') {
                        while ((car = br.read()) != -1 && car != '\n');
                        continue;
                    }
                    if (next == '*') {
                        int prev = 0, curr;
                        while ((curr = br.read()) != -1) {
                            if (prev == '*' && curr == '/') {
                                break;
                            }
                            prev = curr;
                        }
                        continue;
                    }
                    br.reset();
                }

                // Chaîne ou caractère
                if (c == '"' || c == '\'') {
                    if (!mot.isEmpty()) {
                        ajouterToken(tokens, mot);
                        mot = "";
                    }

                    String texte = "" + c;
                    char q = c;
                    int x;

                    while ((x = br.read()) != -1) {
                        char cc = (char) x;
                        texte += cc;
                        if (cc == q) {
                            break;
                        }
                        if (cc == '\n') {
                            break;
                        }
                    }

                    if (!AutomateChaineouCaractere(texte)) {
                        tokens.add(new lexeme("ERREUR", texte));
                        System.out.println("Erreur : " + (q == '"' ? "chaîne" : "caractère") + " non fermée ou mal formée");
                    } else {
                        if (q == '"') {
                            tokens.add(new lexeme("CHAINE", texte));
                        } else {
                            tokens.add(new lexeme("CARACTERE", texte));
                        }
                    }

                    continue;
                }

                // Mot
                if (!separateur(c)) {
                    mot += c;
                    continue;
                }
                if (!mot.isEmpty()) {
                    ajouterToken(tokens, mot);
                    mot = "";
                }

                // Opérateurs
                br.mark(1);
                int nextChar = br.read();
                String op = "" + c;
                if (nextChar != -1) {
                    String op2 = op + (char) nextChar;
                    if (estOperateur(op2)) {
                        tokens.add(new lexeme("OPERATEUR", op2));
                        continue;
                    } else {
                        br.reset();
                    }
                }
                if (estOperateur(op)) {
                    tokens.add(new lexeme("OPERATEUR", op));
                    continue;
                }

                // Séparateurs
                if (c != ' ' && c != '\n' && c != '\r') {
                    tokens.add(new lexeme("SEPARATEUR", "" + c));
                }
            }
            if (!mot.isEmpty()) {
                ajouterToken(tokens, mot);
            }
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        return tokens;
    }

    private static void ajouterToken(ArrayList<lexeme> tokens, String mot) {
        if (AutomateNombre(mot)) {
            tokens.add(new lexeme("NOMBRE", mot));
        } else if (AutomateMotcle(mot)) {
            tokens.add(new lexeme("MOT_CLE", mot));
        } else if (AutomateIdentificateur(mot)) {
            tokens.add(new lexeme("IDENTIFICATEUR", mot));
        } else if (AutomateMOTPERSO(mot)) {
            tokens.add(new lexeme("MOT_CLE_PERSONNALISE", mot));
        } else {
            tokens.add(new lexeme("ERREUR", mot));
            System.out.println("Erreur lexicale détectée : " + mot);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Entrez le nom du fichier à analyser ou exit pour quitter : ");
            String fichier = sc.nextLine();
            if (fichier.equalsIgnoreCase("exit")) {
                break;
            }

            ArrayList<lexeme> lexemes = analyser(fichier);

            System.out.println("\nTABLE DES TOKENS\n");
            for (lexeme t : lexemes) {
                System.out.println(t);
            }
        }

    }

}
