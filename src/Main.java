import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
public class Main {

    public static void main(String[] args) {
        File file=new File("text");
        int total=0;
        try{
            Scanner fileScanner = new Scanner(file);
            while(fileScanner.hasNextLine()){
                String ligne=fileScanner.nextLine();
                String[] mots = ligne.split(" ");
                total += mots.length;
            }
            System.out.println("Nombre total de mots : " + total);
        }catch (FileNotFoundException exception){
            System.out.println("Fichier introuvable !");
        }


    }

}
