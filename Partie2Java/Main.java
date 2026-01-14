package examen.dao.pkg2025;

import java.util.List;
import java.util.Arrays;

public class GenerateurHashtags {

    public static String[] generer(String texte) {
        // texte en maj
        String maj = texte.toUpperCase();

        // spli
        String[] mots = maj.split(" ");

        // hashtags
        String[] hashtags = new String[mots.length];

        for (int i = 0; i < mots.length; i++) {
            // prend 3 prems
            String mot = mots[i];
            String hash = "#";

            // bug
            for (int j = 0; j < 3; j++) {
                if (j < mot.length()) {
                    hash += mot.charAt(j);
                }
            }
            hashtags[i] = hash;
        }




        return hashtags;
    }

    // test basique
    public static void main(String[] args) {
        String[] result = generer("bonjour monde 2025");
        for (String h : result) {
            System.out.println(h);
        }
    }
}
