import java.util.Scanner;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;





public class PlaceExperiment{
    public static void main(String[] args) {
    System.out.println("N   Array      BST     BST      BST");
    String[][] arr = query();




    }

    public static PlaceNameArray asIsArray(int nums){

    PlaceNameArray records = new PlaceNameArray();
  
    try{
    BufferedReader reader = new BufferedReader(new FileReader("SAPlaceNames.csv"));
    for(int i=0;i<nums;i++){
    String[] arr = reader.readLine().split(",");
    PlaceNameEntry place = new PlaceNameEntry(arr[1], arr[2],arr[3], arr[4]);
    records.record(place);
    }
    reader.close();
    }catch(IOException e){
        e.printStackTrace();
    }
    return records;

    }

    
    

    public static PlaceNameBST asIsBST(int nums){
    PlaceNameBST records = new PlaceNameBST();
  
    try{
    BufferedReader reader = new BufferedReader(new FileReader("Optimally Ordered"));
    for(int i=0;i<nums;i++){
    String[] arr = reader.readLine().split(",");
    PlaceNameEntry place = new PlaceNameEntry(arr[1], arr[2],arr[3], arr[4]);
    records.insert(place);
    }
    reader.close();
    }catch(IOException e){
        e.printStackTrace();
    }
    return records;

    }

    public static PlaceNameBST sorted(int nums){
    PlaceNameBST records = new PlaceNameBST();

    try{
        BufferedReader reader = new BufferedReader(new FileReader("SAPlaceNames.csv"));
        for(int i=0;i<nums;i++){
            String[] arr = reader.readLine().split(",");
            PlaceNameEntry place = new PlaceNameEntry(arr[1],arr[2],arr[3],arr[4]);
            records.insert(place);
        }
        reader.close();
    }catch(IOException e){
        e.printStackTrace();
    }
    ArrayList<PlaceNameEntry> add = new ArrayList<>();
    ArrayList<PlaceNameEntry> get = new ArrayList<>();
    get = records.inOrder(add);
    
    PlaceNameBST sortedrecord = new PlaceNameBST();

    for(int s=0;s<get.size();s++){
        sortedrecord.insert(get.get(s));
    }


    return sortedrecord;
    }
    
    
     
    

    

    

    public static PlaceNameBST optimallyOrd(int nums){
    PlaceNameBST records = new PlaceNameBST();
  
    try{
    BufferedReader reader = new BufferedReader(new FileReader("SAPlaceNames.csv"));
    for(int i=0;i<nums;i++){
    String[] arr = reader.readLine().split(",");
    PlaceNameEntry place = new PlaceNameEntry(arr[1], arr[2],arr[3], arr[4]);
    records.insert(place);
    }
    reader.close();
    }catch(IOException e){
        e.printStackTrace();
    }
    return records;

    }
    
    public static int AvarageBST(PlaceNameBST records){
    int count =0;
    try{
    BufferedReader reader = new BufferedReader(new FileReader("SAPlaceNamesOptimal.txt"));
    String get = "";
    while((get = reader.readLine()) != null){
    records.search(get);
    count += records.count();
    }
    reader.close();

    } catch(IOException e){
        e.printStackTrace();

    }
    return count/50;
   }
    
    public static int AvarageArray(PlaceNameArray records){
    int count =0;
    try{
    BufferedReader reader = new BufferedReader(new FileReader("SAPlaceNamesOptimal.txt"));
    String get = "";
    while((get = reader.readLine()) != null){
    records.search(get);
    count += records.countSearch();
    }
    reader.closE();
    
    }catch(IOException e){
        e.printStackTrace();
    
    }

    return count/50;
    }
    
    public static String[][] query(){
    int[] N = {1000,2000,3000,4000,5000,6000,7000,8000,9000,10000};
    String[][] arr = new String[10][4];
    for(int i= 0;i<N.length;i++){
        arr[i][0]= String.valueOf(N);
        arr[i][1]=String.valueOf(AvarageArray(asIsArray(N[i])));
        arr[i][2]= String.valueOf(AvarageBST(asIsBST(N[i])));
        arr[i][3]= String.valueOf(AvarageBST(optimallyOrd(N[i])));
        arr[i][4] =String.valueOf(AvarageBST(sorted(N[i])));

        

    }

    }



}