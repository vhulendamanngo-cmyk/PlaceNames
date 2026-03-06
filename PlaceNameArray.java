public class PlaceNameArray {
      private final PlaceNameEntry[] records = new PlaceNameEntry[14062];
      int i = 0;
      int countSearch = 0;
      
      public PlaceNameArray(){
      i =0;
      }

      public void record(PlaceNameEntry store){
            if(!(presence(store))){
            records[i] = store;
            i++;
      }

      }

      public boolean presence(PlaceNameEntry store){
      for(int i=0;i<records.length;i++){
      if(store.equals(records[i])){
      return true;
      }
      
      }
      return false;
      
      }
      
      public String search(String placename){
      countSearch = 0;
      for(int i=0;i<records.length;i++){
      if(placename.compareTo(records[i].getPlaceName()) == 0){
      return records[i].toString();
      }
      countSearch +=1;
      }
      return placename+" was not found.";
      
      }
      

     public int countSearch(){
      return countSearch;
     }
      
      

}