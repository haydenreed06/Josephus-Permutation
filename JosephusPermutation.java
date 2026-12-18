import java.util.*;

public class JosephusPermutation {
   public static List<Integer> permutate(int num, int m) {
     //num people and mth position
      ArrayList<Integer> list = new ArrayList<Integer>();
      ArrayList<Integer> ogList = new ArrayList<Integer>();
      
      int curr = m - 1;
      
      for(int i = 0; i < num ; i++){
         ogList.add(i + 1);
      }
      
      list.add(curr + 1);
      ogList.remove(curr);
      

      while(!ogList.isEmpty()) {
         
         curr = (curr + m - 1) % ogList.size();

         list.add(ogList.get(curr));
         
         ogList.remove(curr);
      }
      
      return list;
   }
 
}