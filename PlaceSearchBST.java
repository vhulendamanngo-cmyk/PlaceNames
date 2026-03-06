import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;



public class PlaceSearchBST{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a filename:");
        String infile = input.nextLine();
        
        System.out.println("The number records to load");
        int num = input.nextInt();
        input.nextLine();
        PlaceNameBST<PlaceNameEntry> records = new PlaceNameBST();
    
         
        
    
        try {
            BufferedReader reader = new BufferedReader(new FileReader(infile));
            
            for(int i=0;i<num;i++){
                String[] arr = reader.readLine().split(",");
                PlaceNameEntry place = new PlaceNameEntry(arr[1],arr[2],arr[3],arr[4]);
                records.insert(place);
            }

            


        reader.close(); 
        }catch(IOException e) {
            e.printStackTrace();
        }
        
        System.out.println("Enter the placename which your searching for:");
        String str =  input.nextLine();
         
       System.out.println(records.search(str));
       System.out.println(records.count());












    }
}