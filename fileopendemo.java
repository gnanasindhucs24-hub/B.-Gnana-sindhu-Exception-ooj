import java.io.*;
import java.util.Scanner;
public class fileopendemo{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter file name");
        String filename=sc.nextLine();
        try {
            FileReader fr=new FileReader(filename);
             System.out.println("File opened succsessfully");
             fr.close();

            
        } catch (FileNotFoundException e) {
            System.out.println("file not exist");
        }
        catch(IOException e){
            System.out.println("Error while choosing file");

        }

        }
    }

