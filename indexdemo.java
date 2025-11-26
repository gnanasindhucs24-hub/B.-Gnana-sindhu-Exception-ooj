import java.util.Scanner;
public class indexdemo{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String[] items={"r","g"};
        System.out.println("Available items");
        for(int i=0;i<items.length;i++){
             System.out.println(i+"->"+items[i]);


        }
         System.out.println("Enter index to find item");
         try {
             int index =sc.nextInt();
             System.out.println(items[index]);

         } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("index out of range");

         }
         catch(Exception e){
            System.out.println("invalid input");

         }
        }
    }