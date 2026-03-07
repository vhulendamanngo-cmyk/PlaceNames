import java.util.ArrayList;

public class PlaceNameBST<T extends Comparable<T>>{
    PlaceNameNode<T> root ;
    int count =0;
    
    //create a inner class which is key and maps to other keys or has the link to other nodes
   public class PlaceNameNode<T>{
      public T data;
      public PlaceNameNode<T> left;
      public  PlaceNameNode<T> right;


   public PlaceNameNode( T dt, PlaceNameNode<T> l, PlaceNameNode<T> r ){
   data = dt;
   left = l;
   right = r;
   }


   

   public PlaceNameNode<T> getLeft(){
      return left;
   }
   
   public PlaceNameNode<T> getRight(){
      return right;
   }
   
   //A method which will insert nodes or the data into the BST
   }

   public void insert(T data){
      if(root == null){
         root = new PlaceNameNode(data,null,null);
      }
      else{
         insert(data, root);
      }
   }
   
   
   public void insert(T data,PlaceNameNode<T> node){
      if(data.compareTo(node.data) <= 0){
      
         if(node.left == null){
            PlaceNameNode<T>  node1 = new PlaceNameNode(data,null,null);
            if(!(presence(node1,root))){
               node.left = node1;
            }
         }
         else{
            insert(data,node.left);
         }

      }
      else{
         if(node.right == null){
            PlaceNameNode<T>  node1 = new PlaceNameNode(data,null,null);
            if(!(presence(node1,root))){
               node.right = node1;
            }
         }
         else{
            insert(data,node.right);
         }

      
      }

   }
    //check if the place name is in tree
   public boolean presence(PlaceNameNode<T> node,PlaceNameNode<T> root){
      if(root == null){
         return false;
      }

      else if(node.data.compareTo(root.data) == 0){
      return true;
      }

      else if(node.data.compareTo(root.data) < 0){
         return presence(node,root.left);
      }
      
      else{
         return presence(node,root.right);
      
      }
   }

   

   public String search(String placename){

      count = 0;
      if( root == null){
         System.out.println("yes1");
         return "was not found";
      }
      return search(placename,root);
   
   }
   
    //search for a node with this placename;
   public String search(String placename,PlaceNameNode<T> node){
      
      if(node == null){

         System.out.println("yes2");
         return placename+" was not found";
      }

      PlaceNameNode<T> makenode = new PlaceNameNode(new PlaceNameEntry(placename,"","",""), null,null);
      if(makenode.data.compareTo(node.data) == 0){
         count++;
         return node.data.toString();
      }
      else if(makenode.data.compareTo(node.data) < 0 ){
          
      count++;
         return search(placename,node.left);
         
         
      }
      else{
         count++;
         return search(placename,node.right);
         
         
      }

      
   
   }

   public int count(){
      return count;
   }

   //used ai
   public ArrayList<T> inOrder(ArrayList<T> list){
      return inOrder(root,list);
   }

   public ArrayList<T> inOrder(PlaceNameNode<T> node,ArrayList<T> list){
      if(node == null){
         return list;
      }
      inOrder(node.left,list);
      list.add(node.data);
      inOrder(node.right,list);

      return list;
   }

   }










