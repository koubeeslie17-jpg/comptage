//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int wordsCount = 0;

        try {
            File file = new File("TestExercice3.txt"); // Pour ouvrir le fichier
            Scanner input = new Scanner(file); // Scanner pour lire le fichier

            // Pour lire chaque ligne
            while (input.hasNextLine()) {
                String line = input.nextLine();
                String[] words = line.split(" "); // pour séparer la chaine
                wordsCount += words.length;  // pour additionner les mots
            }
            input.close();  // pour fermer le scanner

            // pour afficher le nombre total de mot
            System.out.println("Le nombre total de mot est : " + wordsCount);
        } catch (FileNotFoundException e) {
            System.out.println("Le fichier n'a pas été trouvé ");
        }
    }
}