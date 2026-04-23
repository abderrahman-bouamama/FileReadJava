import java.io.*;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

/* l'objectif de cet exercice es tde crée un simple 
programme qui lit un fichier text nommé message.txt 
caractère par caractère 
on va utiliser dans cet exercice :
FileReader , boucle while , methode int read() ,try-with-resources */

public class LireFichier{
    public static void main(String[] args){
        File fichier = new File("message.txt");
   
        

       try(FileWriter fw = new FileWriter(fichier)){
        fw.write("Bonjour ceci est le texte dans mon fichier message ");
       }catch(IOException e){
        System.err.println("Erreur d'écriture dans le fichier" + e.getMessage()); 
       }

       try(FileReader fr = new FileReader(fichier)){
        int c;
        System.out.println("Debut de lecture \n");
        
        while((c = fr.read()) != -1){
            System.out.print((char)c);
        }
       }catch(IOException e){
        e.printStackTrace(); }}
            



         

    }
