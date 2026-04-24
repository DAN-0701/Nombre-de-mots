import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
public class Main {

    public static void main(String[] args) {
        File file=new File("text");
        int total=0;
        try{
            // essaie si fichier est trouve
            Scanner fileScanner = new Scanner(file);
            //boucle pour lire chaque ligne
            while(fileScanner.hasNextLine()){
                //lire la ligne la separe et donne le total
                String ligne=fileScanner.nextLine();
                String[] mots = ligne.split(" ");
                total += mots.length;
            }
            System.out.println("Nombre total de mots : " + total);
            //exception
        }catch (FileNotFoundException exception){
            System.out.println("Fichier introuvable !");
        }


    }

}
