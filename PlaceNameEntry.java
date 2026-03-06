//vhulenda Matshona
//03/03/2026
//a	record	class	storing	all	fields	for	one	place	(placename,	municipality,	province,	population).

public class PlaceNameEntry implements Comparable<PlaceNameEntry> {
      
      private String placename = "";
      private String municipality="";
      private String province ="";
      private String population ="";
      
      public PlaceNameEntry(String placename,String municipality, String province ,String population){
      this.placename = placename;
      this.municipality = municipality;
      this.province = province;
      this.population = population;
      
      }
      
      public void setPlaceName(String name){
      this.placename = name;
      
      }
      
      public void setMunicipality(String municipality){
      this.municipality = municipality;
      }
      
      public void setProvince(String province){
      this.province = province;
      }
      
      public void setPopulation(String population){
      this.population = population;
      }

      public String getPlaceName(){
      return placename;
      
      }
      
      public String getMunicipality(String municipality){
      return municipality;
      }
      
      public String getProvince(){
      return province ;
      }
      
      public String getPopulation(){
      return population ;
      }

      public boolean equals(PlaceNameEntry place){
      if( place == null){
            return false;
      }

      else if(placename.equals(place.getPlaceName())){
      return true;
      }

      return false;
      }
      
      public String toString(){
      return placename+","+municipality+","+province+","+population;
      }
      
      
      public int compareTo(PlaceNameEntry place){
           if(placename.compareTo(place.getPlaceName()) == 0){
            return 0;
           }
           else if(placename.compareTo(place.getPlaceName()) <= 0){
           return -1;
           }else{
            return 1;
           }

      }
      
      
      
      
      
       
}      
       
       








